package com.demo.restaurant;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.demo.user.UserProfile;
import com.demo.user.UserRepository;

@Service
@Transactional(readOnly = true)
public class RestaurantService {

    private final RestaurantRepository repository;
    private final UserRepository userRepository;

    public RestaurantService(RestaurantRepository repository, UserRepository userRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
    }

    public List<RestaurantDto> findAll() {
        return repository.findAllByOrderByRestaurantNameAsc().stream().map(RestaurantDto::from).toList();
    }

    public RestaurantDto findById(Long id) {
        return repository.findById(id)
                .map(RestaurantDto::from)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Restaurant not Found"));
    }

    @Transactional
    public RestaurantDto create(RestaurantRequest request) {
        Restaurant restaurant = request.toEntity();
        restaurant.setOwner(findOwner(request.ownerId()));
        return RestaurantDto.from(repository.save(restaurant));
    }

    @Transactional
    public RestaurantDto update(Long id, RestaurantRequest request) {
        Restaurant restaurant = findRestaurant(id);
        request.update(restaurant);
        restaurant.setOwner(findOwner(request.ownerId()));
        return RestaurantDto.from(repository.save(restaurant));
    }

    private UserProfile findOwner(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Restaurant owner not found"));
    }

    private Restaurant findRestaurant(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Restaurant not Found"));
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(findRestaurant(id));
    }

}
