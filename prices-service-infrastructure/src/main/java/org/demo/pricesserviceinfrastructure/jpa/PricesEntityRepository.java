package org.demo.pricesserviceinfrastructure.jpa;

import org.demo.pricesserviceinfrastructure.entity.Price;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface PricesEntityRepository extends CrudRepository<Price, Long> {

	@Query("""
			SELECT p FROM Price p
			WHERE p.brandId = :brandId
			  AND p.productId = :productId
			  AND :dateTime BETWEEN p.startDate AND p.endDate
			ORDER BY p.priority DESC
			LIMIT 1
			""")
	Price findByBrandIdAndProductIdAndApplicationDateTime(Long brandId, Long productId, LocalDateTime dateTime);

}
