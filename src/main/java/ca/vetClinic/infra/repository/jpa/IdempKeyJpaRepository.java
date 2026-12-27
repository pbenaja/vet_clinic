package ca.vetClinic.infra.repository.jpa;

import ca.vetClinic.infra.entity.IdempotencyKeyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface IdempKeyJpaRepository extends JpaRepository<IdempotencyKeyEntity, UUID> {
}
