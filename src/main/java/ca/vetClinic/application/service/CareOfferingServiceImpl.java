package ca.vetClinic.application.service;

import ca.vetClinic.domain.enumerator.CareService;
import ca.vetClinic.domain.model.CareOffering;
import ca.vetClinic.domain.repository.CareOfferingRepository;
import ca.vetClinic.domain.service.CareOfferingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class CareOfferingServiceImpl implements CareOfferingService {
	private final CareOfferingRepository careOfferingRepository;
	@Override
	public List<CareOffering> findCareOfferings(CareService service) {
		List<CareOffering> careOfferings = (service != null)
				? careOfferingRepository.findByService(service)
				: careOfferingRepository.findAll();
		return careOfferings;
	}

	@Override
	public CareOffering findById(UUID id) {
		if (id == null)
			throw new IllegalArgumentException("the id is null");
		return careOfferingRepository.findById(id);
	}

}
