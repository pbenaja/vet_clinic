package ca.vetClinic.infra.mapper;

import ca.vetClinic.domain.model.IdempotencyKey;
import ca.vetClinic.infra.entity.IdempotencyKeyEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IdempKeyMapper {
	IdempotencyKey toDomain(IdempotencyKeyEntity idempotencyKeyEntity);
	IdempotencyKeyEntity toEntity(IdempotencyKey idempotencyKey);
}
