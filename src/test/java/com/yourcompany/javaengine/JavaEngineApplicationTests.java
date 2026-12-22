package com.yourcompany.javaengine;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class JavaEngineApplicationTests {

	@Autowired
	private MockMvc mvc;

	@Test
	void evaluatesExpressions() throws Exception {
		mvc.perform(get("/calculator/evaluate").param("expression", "2+3*4"))
				.andExpect(status().isOk()).andExpect(content().string("14.0"));
	}

	@Test
	void convertsUnits() throws Exception {
		mvc.perform(post("/unit/convert").contentType(MediaType.APPLICATION_JSON)
				.content("{\"category\":\"length\",\"fromUnit\":\"km\",\"toUnit\":\"m\",\"value\":2}"))
				.andExpect(status().isOk()).andExpect(jsonPath("$.result").value(2000.0));
	}

	@Test
	void solvesOhmsLaw() throws Exception {
		mvc.perform(get("/electrical/calculate").param("v", "10").param("r", "5"))
				.andExpect(status().isOk()).andExpect(jsonPath("$.current").value(2.0));
	}

	@Test
	void rejectsStepsThatNeverFinish() throws Exception {
		mvc.perform(get("/plotter/2d").param("expression", "x^2").param("step", "0"))
				.andExpect(status().isBadRequest());
	}

	@Test
	void allowsOnlyConfiguredOrigins() throws Exception {
		mvc.perform(options("/unit/convert").header("Origin", "http://localhost:3000")
				.header("Access-Control-Request-Method", "POST")).andExpect(status().isOk());
		mvc.perform(options("/unit/convert").header("Origin", "https://evil.example")
				.header("Access-Control-Request-Method", "POST")).andExpect(status().isForbidden());
	}
}
