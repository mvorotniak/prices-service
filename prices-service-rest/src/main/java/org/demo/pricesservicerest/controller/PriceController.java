package org.demo.pricesservicerest.controller;

import lombok.RequiredArgsConstructor;
import org.demo.pricesservicedomain.entity.ProductPrice;
import org.demo.pricesservicedomain.usecase.GetPricesUseCase;
import org.demo.pricesservicerest.mapper.PriceResponseDTOMapper;
import org.demo.rest.api.PricesApi;
import org.demo.rest.dto.PriceRequestDTO;
import org.demo.rest.dto.PriceResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
public class PriceController implements PricesApi {

	private final GetPricesUseCase getPricesUseCase;

	private final PriceResponseDTOMapper priceResponseDTOMapper;

	@Override
	public ResponseEntity<PriceResponseDTO> getPrice(PriceRequestDTO priceRequestDTODTO) {
		final ProductPrice productPrice = this.getPricesUseCase.getPrice(priceRequestDTODTO.getProductId(),
				priceRequestDTODTO.getBrandId(), priceRequestDTODTO.getDate().toLocalDateTime());

		return ResponseEntity.ok(this.priceResponseDTOMapper.toPriceResponseDTO(productPrice));
	}
}
