package ca.vetClinic.infra.repository.impl;

import ca.vetClinic.domain.exception.NotFoundException;
import ca.vetClinic.domain.model.Booking;
import ca.vetClinic.domain.repository.BookingRepository;
import ca.vetClinic.infra.entity.BookingEntity;
import ca.vetClinic.infra.mapper.BookingMapper;
import ca.vetClinic.infra.repository.jpa.BookingJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class BookingRepositoryImpl implements BookingRepository {
	private final BookingMapper mapper;
	private final BookingJpaRepository jpaRepository;
	@Override
	public void save(Booking booking) {
		BookingEntity entity = mapper.toEntity(booking);
		jpaRepository.save(entity);
		booking.setId(entity.getId());
	}

	@Override
	public Booking findById(UUID id) {
		return jpaRepository.findById(id).map(mapper::toDomain).orElseThrow(() -> new NotFoundException("id"));
	}

	@Override
	public Booking findByTimeSlotId(UUID timeSlotId) {
		return jpaRepository.findByTimeSlotId(timeSlotId).map(mapper::toDomain)
				.orElseThrow(() -> new NotFoundException("UUID timeSlotId"));
	}
}
