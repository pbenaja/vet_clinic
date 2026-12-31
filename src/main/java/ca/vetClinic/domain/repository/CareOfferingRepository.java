package ca.vetClinic.domain.repository;

import ca.vetClinic.domain.enumerator.CareService;
import ca.vetClinic.domain.model.CareOffering;

import java.util.List;
import java.util.UUID;

public interface CareOfferingRepository {
	List<CareOffering> findAll();

	List<CareOffering> findByService(CareService service);

	CareOffering findById(UUID id);
}
