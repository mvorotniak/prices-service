package org.demo.pricesservicerest.mapper;

import org.demo.pricesservicedomain.entity.ProductPrice;
import org.demo.rest.dto.PriceResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

@Mapper(componentModel = "spring")
public interface PriceResponseDTOMapper {

	@Mapping(source = "id", target = "priceList")
	PriceResponseDTO toPriceResponseDTO(ProductPrice productPrice);

	default OffsetDateTime map(LocalDateTime value) {
		return value != null ? value.atOffset(ZoneOffset.UTC) : null;
	}
}
