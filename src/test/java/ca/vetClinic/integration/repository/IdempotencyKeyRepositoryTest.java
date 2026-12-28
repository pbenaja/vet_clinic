package ca.vetClinic.integration.repository;

import ca.vetClinic.base.AbstractContainerBase;
import ca.vetClinic.domain.model.IdempotencyKey;
import ca.vetClinic.domain.repository.IdempotencyKeyRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.jdbc.Sql;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Sql(scripts = "/sql/CleanUp.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
class IdempotencyKeyRepositoryTest extends AbstractContainerBase {

	private UUID key;
	private Instant expiresAt;
	private IdempotencyKey idempotencyKey;
	@Autowired
	private JdbcTemplate jdbcTemplate;
	@Autowired
	private IdempotencyKeyRepository repository;
	@BeforeEach
	void setUp() {
		this.key = UUID.randomUUID();
		this.expiresAt = Instant.now().plus(Duration.ofHours(1));
		this.idempotencyKey = new IdempotencyKey(key, expiresAt);
	}
	@Test
	void whenRegisterKey_thenSave() {
		repository.save(this.idempotencyKey);
		Integer count = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM idempotency_keys WHERE id=UUID_TO_BIN(?)",
				Integer.class, this.key.toString());
		assertEquals(1, count);

	}
}