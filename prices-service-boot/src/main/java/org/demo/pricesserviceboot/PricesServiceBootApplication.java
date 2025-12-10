package org.demo.pricesserviceboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {"org.demo.pricesserviceapplication", "org.demo.pricesserviceinfrastructure",
		"org.demo.pricesservicedomain", "org.demo.pricesservicerest"})
@EnableJpaRepositories(basePackages = "org.demo.pricesserviceinfrastructure.jpa")
@EntityScan(basePackages = "org.demo.pricesserviceinfrastructure.entity")
public class PricesServiceBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(PricesServiceBootApplication.class, args);
	}

}
