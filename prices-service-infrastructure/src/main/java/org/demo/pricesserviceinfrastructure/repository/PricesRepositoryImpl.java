package org.demo.pricesserviceinfrastructure.repository;

import lombok.RequiredArgsConstructor;
import org.demo.pricesservicedomain.entity.ProductPrice;
import org.demo.pricesservicedomain.repository.PricesRepository;
import org.demo.pricesserviceinfrastructure.entity.Price;
import org.demo.pricesserviceinfrastructure.jpa.PricesEntityRepository;
import org.demo.pricesserviceinfrastructure.mapper.PriceEntityMapper;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Optional;

@RequiredArgsConstructor
@Component
public class PricesRepositoryImpl implements PricesRepository {

	private final PricesEntityRepository pricesEntityRepository;

	private final PriceEntityMapper priceEntityMapper;

	@Override
	public Optional<ProductPrice> findPrice(Long productId, Long brandId, LocalDateTime applicationDate) {
		final Price price = this.pricesEntityRepository.findByBrandIdAndProductIdAndApplicationDateTime(brandId,
				productId, applicationDate);

		return Optional.ofNullable(this.priceEntityMapper.toDomainEntity(price));
	}
}
