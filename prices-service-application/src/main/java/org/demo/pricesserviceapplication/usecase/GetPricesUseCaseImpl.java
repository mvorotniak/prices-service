package org.demo.pricesserviceapplication.usecase;

import lombok.RequiredArgsConstructor;
import org.demo.pricesservicedomain.entity.ProductPrice;
import org.demo.pricesservicedomain.exception.ElementNotFoundException;
import org.demo.pricesservicedomain.repository.PricesRepository;
import org.demo.pricesservicedomain.usecase.GetPricesUseCase;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@RequiredArgsConstructor
@Service
public class GetPricesUseCaseImpl implements GetPricesUseCase {

	private final PricesRepository pricesRepository;

	@Override
	public ProductPrice getPrice(Long productId, Long brandId, LocalDateTime applicationDate) {
		return this.pricesRepository.findPrice(productId, brandId, applicationDate)
				.orElseThrow(() -> new ElementNotFoundException(
						String.format("Price with productId %d, brandId %d and applicationDate %s not found", productId,
								brandId, applicationDate)));
	}
}
