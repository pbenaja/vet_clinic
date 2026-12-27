package ca.vetClinic.infra.repository.impl;

import ca.vetClinic.domain.model.IdempotencyKey;
import ca.vetClinic.domain.repository.IdempotencyKeyRepository;
import ca.vetClinic.infra.entity.IdempotencyKeyEntity;
import ca.vetClinic.infra.mapper.IdempKeyMapper;
import ca.vetClinic.infra.repository.jpa.IdempKeyJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
@Repository
public class IdempKeyRepositoryImpl implements IdempotencyKeyRepository {
	private IdempKeyMapper mapper;
	private IdempKeyJpaRepository repository;
	@Override
	public void save(IdempotencyKey idempotencyKey) {
		IdempotencyKeyEntity entity = mapper.toEntity(idempotencyKey);
		repository.save(entity);
		idempotencyKey.setId(entity.getId());
	}

}
