package com.demo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.demo.menu.MenuItemRepository;

@SpringBootTest
@AutoConfigureMockMvc
class DemoApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private MenuItemRepository repository;

	@BeforeEach
	void clearMenu() {
		repository.deleteAll();
	}

	@Test
	void menuItemCanBeCreatedUpdatedListedAndDeleted() throws Exception {
		MvcResult created = mockMvc.perform(post("/api/menu-items")
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
						{"name":"Margherita Pizza","description":"Tomato, mozzarella, and basil",
						"category":"Pizza","price":12.50,"available":true,"restaurantId":1}
						"""))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.name").value("Margherita Pizza"))
				.andExpect(jsonPath("$.price").value(12.5))
				.andReturn();
		String location = created.getResponse().getHeader("Location");
		assertThat(location).isNotNull();
		String itemPath = location.substring(location.indexOf("/api/menu-items"));

		mockMvc.perform(put(itemPath)
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
						{"name":"Margherita Pizza","description":"Add extra basil",
						"category":"Pizza","price":13.00,"available":false,"restaurantId":1}
						"""))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.available").value(false))
				.andExpect(jsonPath("$.price").value(13.0));

		mockMvc.perform(get("/api/menu-items"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].name").value("Margherita Pizza"));

		mockMvc.perform(delete(itemPath)).andExpect(status().isNoContent());
		mockMvc.perform(get(itemPath)).andExpect(status().isNotFound());
	}

	@Test
	void invalidMenuItemIsRejected() throws Exception {
		mockMvc.perform(post("/api/menu-items")
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
						{"name":" ","description":null,"category":"Pizza",
						"price":-1.00,"available":true}
						"""))
				.andExpect(status().isBadRequest());
	}
}
