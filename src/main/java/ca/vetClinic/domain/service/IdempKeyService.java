package ca.vetClinic.domain.service;

import java.time.Instant;
import java.util.UUID;

public interface IdempKeyService {
	void registerKey(UUID key, Instant expiresAt);
}
