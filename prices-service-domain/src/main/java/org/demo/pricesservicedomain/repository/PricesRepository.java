package org.demo.pricesservicedomain.repository;

import org.demo.pricesservicedomain.entity.ProductPrice;

import java.time.LocalDateTime;
import java.util.Optional;

public interface PricesRepository {

	Optional<ProductPrice> findPrice(Long productId, Long brandId, LocalDateTime applicationDate);
}
