package ca.vetClinic.infra.repository.impl;

import ca.vetClinic.domain.model.IdempotencyKey;
import ca.vetClinic.domain.repository.IdempotencyKeyRepository;
import ca.vetClinic.infra.entity.IdempotencyKeyEntity;
import ca.vetClinic.infra.mapper.IdempKeyMapper;
import ca.vetClinic.infra.repository.jpa.IdempKeyJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.UUID;
@Repository
@RequiredArgsConstructor
public class IdempKeyRepositoryImpl implements IdempotencyKeyRepository {
	private final IdempKeyMapper mapper;
	private final IdempKeyJpaRepository repository;
	@Override
	public void save(IdempotencyKey idempotencyKey) {
		IdempotencyKeyEntity entity = mapper.toEntity(idempotencyKey);
		repository.save(entity);
		idempotencyKey.setId(entity.getId());
	}

}
