package ca.vetClinic.infra.mapper;

import ca.vetClinic.domain.model.Booking;
import ca.vetClinic.infra.entity.BookingEntity;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
public interface BookingMapper {
	Booking toDomain(BookingEntity entity);
	BookingEntity toEntity(Booking domain);
}
