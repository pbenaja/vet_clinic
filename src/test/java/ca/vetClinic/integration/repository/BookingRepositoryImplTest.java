package ca.vetClinic.integration.repository;

import ca.vetClinic.base.AbstractContainerBase;
import ca.vetClinic.domain.repository.BookingRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Sql(scripts = "/sql/CleanUp.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
class BookingRepositoryImplTest extends AbstractContainerBase {

	private final String EMAIL = "jacob@gmail.com";
	private final String OTHER_EMAIL = "other@email.com";
	private final String PASSWORD = "qwerty";
	private final String FIRST_NAME = "Jacob";
	private final String LAST_NAME = "Tremblay";
	private final String PHONE_NUMBER = "418-555-1234";
	private final String UPDATED_FIRST_NAME = "Jean";
	private final int EXPECTED_TWO = 2;
	@Autowired
	private BookingRepository repository;
	@BeforeEach
	void setUp() {

	}

	@Test
	void save() {
	}

	@Test
	void findById() {
	}

	@Test
	void findByTimeSlotId() {
	}
}