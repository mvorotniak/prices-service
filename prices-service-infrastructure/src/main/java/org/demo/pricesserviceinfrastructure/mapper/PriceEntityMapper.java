package org.demo.pricesserviceinfrastructure.mapper;

import org.demo.pricesservicedomain.entity.ProductPrice;
import org.demo.pricesserviceinfrastructure.entity.Price;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PriceEntityMapper {

	@Mapping(target = "id", source = "priceList")
	ProductPrice toDomainEntity(Price priceEntity);
}
