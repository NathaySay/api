package com.demo.menu;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.demo.restaurant.Restaurant;
import com.demo.restaurant.RestaurantRepository;

@Service
@Transactional(readOnly = true)
public class MenuItemService {

	private final MenuItemRepository repository;
	private final RestaurantRepository restaurantRepository;

	public MenuItemService(MenuItemRepository repository, RestaurantRepository restaurantRepository) {
		this.repository = repository;
		this.restaurantRepository = restaurantRepository;
	}

	public List<MenuItemDto> findAll() {
		return repository.findAllByOrderByNameAsc().stream().map(MenuItemDto::from).toList();
	}
	
	public MenuItemDto findById(Long id) {
		return repository.findById(id)
				.map(MenuItemDto::from)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Menu item not found"));
	}

	private MenuItem findMenuItem(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Menu item not found"));
	}

	@Transactional
	public MenuItemDto create(MenuItemRequest request) {
		MenuItem item = request.toEntity();
		item.setRestaurant(findRestaurant(request.restaurantId()));
		return MenuItemDto.from(repository.save(item));
	}

	@Transactional
	public MenuItemDto update(Long id, MenuItemRequest request) {
		MenuItem item = findMenuItem(id);
		request.update(item);
		item.setRestaurant(findRestaurant(request.restaurantId()));
		return MenuItemDto.from(repository.save(item));
	}

	private Restaurant findRestaurant(Long id) {
		return restaurantRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Restaurant not found"));
	}

	@Transactional
	public void delete(Long id) {
		repository.delete(findMenuItem(id));
	}
}
