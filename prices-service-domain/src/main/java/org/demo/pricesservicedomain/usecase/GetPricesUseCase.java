package org.demo.pricesservicedomain.usecase;

import org.demo.pricesservicedomain.entity.ProductPrice;

import java.time.LocalDateTime;

public interface GetPricesUseCase {

	ProductPrice getPrice(Long productId, Long brandId, LocalDateTime applicationDate);
}
