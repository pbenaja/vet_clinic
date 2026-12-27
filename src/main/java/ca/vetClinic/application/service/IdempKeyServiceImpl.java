package ca.vetClinic.application.service;

import ca.vetClinic.domain.model.IdempotencyKey;
import ca.vetClinic.domain.repository.IdempotencyKeyRepository;
import ca.vetClinic.domain.service.IdempKeyService;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class IdempKeyServiceImpl implements IdempKeyService {
	private IdempotencyKeyRepository repository;
	@Override
	public void registerKey(UUID key, Instant expiresAt) {
		IdempotencyKey idem = new IdempotencyKey(key, expiresAt);
		repository.save(idem);
	}
}
