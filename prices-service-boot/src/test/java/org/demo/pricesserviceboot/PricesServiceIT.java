package org.demo.pricesserviceboot;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.demo.rest.dto.PriceRequestDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import java.time.OffsetDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
class PricesServiceIT {

	@Autowired
	private MockMvc mockMvc;

	private ObjectMapper objectMapper;

	@BeforeEach
	void setUp() {
		this.objectMapper = new ObjectMapper().registerModule(new JavaTimeModule())
				.disable(com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
	}

	@Test
	void test1_requestAt10am14th() throws Exception {
		final PriceRequestDTO request = new PriceRequestDTO(OffsetDateTime.parse("2020-06-14T10:00:00Z"), 35455L, 1L);

		this.mockMvc
				.perform(post("/prices/search").contentType(MediaType.APPLICATION_JSON)
						.content(this.objectMapper.writeValueAsString(request)))
				.andExpect(status().is2xxSuccessful()).andExpect(jsonPath("$.priceList").value(1))
				.andExpect(jsonPath("$.price").value(35.50))
				.andExpect(jsonPath("$.startDate").value("2020-06-14T00:00:00Z"))
				.andExpect(jsonPath("$.endDate").value("2020-12-31T23:59:59Z"));
	}

	@Test
	void test2_requestAt16pm14th() throws Exception {
		final PriceRequestDTO request = new PriceRequestDTO(OffsetDateTime.parse("2020-06-14T16:00:00Z"), 35455L, 1L);

		this.mockMvc
				.perform(post("/prices/search").contentType(MediaType.APPLICATION_JSON)
						.content(this.objectMapper.writeValueAsString(request)))
				.andExpect(status().is2xxSuccessful()).andExpect(jsonPath("$.priceList").value(2))
				.andExpect(jsonPath("$.price").value(25.45))
				.andExpect(jsonPath("$.startDate").value("2020-06-14T15:00:00Z"))
				.andExpect(jsonPath("$.endDate").value("2020-06-14T18:30:00Z"));
	}

	@Test
	void test3_requestAt21pm14th() throws Exception {
		final PriceRequestDTO request = new PriceRequestDTO(OffsetDateTime.parse("2020-06-14T21:00:00Z"), 35455L, 1L);

		this.mockMvc
				.perform(post("/prices/search").contentType(MediaType.APPLICATION_JSON)
						.content(this.objectMapper.writeValueAsString(request)))
				.andExpect(status().is2xxSuccessful()).andExpect(jsonPath("$.priceList").value(1))
				.andExpect(jsonPath("$.price").value(35.50))
				.andExpect(jsonPath("$.startDate").value("2020-06-14T00:00:00Z"))
				.andExpect(jsonPath("$.endDate").value("2020-12-31T23:59:59Z"));
	}

	@Test
	void test4_requestAt10am15th() throws Exception {
		final PriceRequestDTO request = new PriceRequestDTO(OffsetDateTime.parse("2020-06-15T10:00:00Z"), 35455L, 1L);

		this.mockMvc
				.perform(post("/prices/search").contentType(MediaType.APPLICATION_JSON)
						.content(this.objectMapper.writeValueAsString(request)))
				.andExpect(status().is2xxSuccessful()).andExpect(jsonPath("$.priceList").value(3))
				.andExpect(jsonPath("$.price").value(30.50))
				.andExpect(jsonPath("$.startDate").value("2020-06-15T00:00:00Z"))
				.andExpect(jsonPath("$.endDate").value("2020-06-15T11:00:00Z"));
	}

	@Test
	void test5_requestAt21pm16th() throws Exception {
		final PriceRequestDTO request = new PriceRequestDTO(OffsetDateTime.parse("2020-06-16T21:00:00Z"), 35455L, 1L);

		this.mockMvc
				.perform(post("/prices/search").contentType(MediaType.APPLICATION_JSON)
						.content(this.objectMapper.writeValueAsString(request)))
				.andExpect(status().is2xxSuccessful()).andExpect(jsonPath("$.priceList").value(4))
				.andExpect(jsonPath("$.price").value(38.95))
				.andExpect(jsonPath("$.startDate").value("2020-06-15T16:00:00Z"))
				.andExpect(jsonPath("$.endDate").value("2020-12-31T23:59:59Z"));
	}

}
