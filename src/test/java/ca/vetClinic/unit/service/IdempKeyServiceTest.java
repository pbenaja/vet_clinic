package ca.vetClinic.unit.service;

import ca.vetClinic.application.service.IdempKeyServiceImpl;
import ca.vetClinic.domain.model.IdempotencyKey;
import ca.vetClinic.domain.repository.IdempotencyKeyRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class IdempKeyServiceTest {

	private UUID key;
	private Instant expiresAt;
	private IdempKeyServiceImpl service;
	@Mock
	private IdempotencyKeyRepository repository;
	@Captor
	private ArgumentCaptor<IdempotencyKey> captror;

	@BeforeEach
	void setUp() {
		this.key = UUID.randomUUID();
		this.expiresAt = Instant.now().plus(Duration.ofHours(1));
		this.service = new IdempKeyServiceImpl(repository);
	}

	@Test
	void whenRegisterKeyWithValidInformation_thenRegister() {
		service.registerKey(this.key, this.expiresAt);
		verify(repository, times(1)).save(captror.capture());
	}

}