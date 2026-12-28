package ca.vetClinic.application.service;

import ca.vetClinic.domain.model.IdempotencyKey;
import ca.vetClinic.domain.repository.IdempotencyKeyRepository;
import ca.vetClinic.domain.service.IdempKeyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class IdempKeyServiceImpl implements IdempKeyService {
	private final IdempotencyKeyRepository repository;
	private void validateUUID(UUID uuid) {
		if (uuid == null) {
			throw new IllegalArgumentException("UUID is null");
		}
	}
	private void validateInstant(Instant instant) {
		if (instant == null)
			throw new IllegalArgumentException("instant is null");
	}

	@Override
	public void registerKey(UUID key, Instant expiresAt) {
		validateInstant(expiresAt);
		validateUUID(key);
		IdempotencyKey idem = new IdempotencyKey(key, expiresAt);
		repository.save(idem);
	}
}
