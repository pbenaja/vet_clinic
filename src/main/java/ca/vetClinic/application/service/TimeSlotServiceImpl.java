package ca.vetClinic.application.service;

import ca.vetClinic.domain.model.TimeSlot;
import ca.vetClinic.domain.model.WorkingHours;
import ca.vetClinic.domain.repository.CareOfferingRepository;
import ca.vetClinic.domain.repository.TimeSlotRepository;
import ca.vetClinic.domain.repository.WorkingHoursRepository;
import ca.vetClinic.domain.service.TimeSlotService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.*;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TimeSlotServiceImpl implements TimeSlotService {

	private final TimeSlotRepository timeSlotRepository;
	private final WorkingHoursRepository workingHoursRepository;
	private final CareOfferingRepository careOfferingRepository;
	private final Clock clock;

	@Override
	@Transactional
	public List<TimeSlot> generateAvailableSlots(UUID veterinarianId, UUID careOfferingId, LocalDate date) {
		int minutes = careOfferingRepository.findById(careOfferingId).getDuration();
		if (minutes <= 0) {
			throw new IllegalStateException("Invalid duration: " + minutes);
		}

		workingHoursRepository.findAll().stream().filter(hours -> hours.getDayOfWeek() == date.getDayOfWeek())
				.findFirst().ifPresent(hours -> createMissingSlots(veterinarianId, date, hours, minutes));

		return timeSlotRepository.findByVeterinarianIdAndDate(veterinarianId, date).stream()
				.filter(TimeSlot::isAvailable).filter(slot -> isFuture(date, slot.getStartTime()))
				.filter(slot -> slot.getStartTime().plusMinutes(minutes).equals(slot.getEndTime())).toList();
	}

	@Override
	@Transactional(readOnly = true)
	public boolean isSlotAvailable(UUID veterinarianId, LocalDate date, LocalTime startTime, LocalTime endTime) {
		return isFuture(date, startTime) && timeSlotRepository.findByVeterinarianIdAndDate(veterinarianId, date)
				.stream().anyMatch(slot -> slot.isAvailable() && slot.getStartTime().equals(startTime)
						&& slot.getEndTime().equals(endTime));
	}

	@Override
	@Transactional(readOnly = true)
	public boolean hasOverlap(UUID veterinarianId, LocalDate date, LocalTime startTime, LocalTime endTime) {
		return timeSlotRepository.findByVeterinarianIdAndDate(veterinarianId, date).stream()
				.anyMatch(slot -> slot.getStartTime().isBefore(endTime) && slot.getEndTime().isAfter(startTime));
	}

	@Override
	@Transactional
	public void releaseSlot(UUID timeSlotId) {
		TimeSlot slot = timeSlotRepository.findById(timeSlotId);
		slot.setAvailable(true);
		timeSlotRepository.save(slot);
	}

	private void createMissingSlots(UUID veterinarianId, LocalDate date, WorkingHours hours, int minutes) {
		List<TimeSlot> existing = timeSlotRepository.findByVeterinarianIdAndDate(veterinarianId, date);
		LocalTime start = hours.getOpeningTime();

		while (Duration.between(start, hours.getClosingTime()).toMinutes() >= minutes) {
			LocalTime slotStart = start;
			LocalTime slotEnd = start.plusMinutes(minutes);

			boolean overlaps = existing.stream()
					.anyMatch(slot -> slot.getStartTime().isBefore(slotEnd) && slot.getEndTime().isAfter(slotStart));

			if (isFuture(date, slotStart) && !overlaps) {
				timeSlotRepository.save(new TimeSlot(null, veterinarianId, slotStart, slotEnd, date));
			}
			start = slotEnd;
		}
	}

	private boolean isFuture(LocalDate date, LocalTime time) {
		return LocalDateTime.of(date, time).isAfter(LocalDateTime.now(clock));
	}
}