package ca.vetClinic.domain.service;

import ca.vetClinic.domain.enumerator.CareService;
import ca.vetClinic.domain.model.CareOffering;

import java.util.List;
import java.util.UUID;

public interface CareOfferingService {

	List<CareOffering> findCareOfferings(CareService service);

	CareOffering findById(UUID id);

}
