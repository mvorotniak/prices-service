package org.demo.pricesservicedomain.entity;

import java.time.LocalDateTime;

public record ProductPrice(Long id, Long productId, Long brandId, LocalDateTime startDate, LocalDateTime endDate,
		Double price, String currency) {
}
