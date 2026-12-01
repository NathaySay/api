package com.demo.menu;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/menu-items")
public class MenuItemController {

	private final MenuItemService service;

	public MenuItemController(MenuItemService service) {
		this.service = service;
	}

	@GetMapping
	public List<MenuItemDto> findAll() {
		return service.findAll();
	}

	@GetMapping("/{id}")
	public MenuItemDto findById(@PathVariable Long id) {
		return service.findById(id);
	}

	@PostMapping
	public ResponseEntity<MenuItemDto> create(@Valid @RequestBody MenuItemRequest request) {
		MenuItemDto item = service.create(request);
		URI location = ServletUriComponentsBuilder.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(item.id())
				.toUri();
		return ResponseEntity.created(location).body(item);
	}

	@PutMapping("/{id}")
	public MenuItemDto update(@PathVariable Long id, @Valid @RequestBody MenuItemRequest request) {
		return service.update(id, request);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
