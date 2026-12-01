package com.demo.cart;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.demo.menu.MenuItem;
import com.demo.menu.MenuItemRepository;
import com.demo.user.UserProfile;
import com.demo.user.UserRepository;

@Service
@Transactional(readOnly = true)
public class CartService {

    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final MenuItemRepository menuItemRepository;

    public CartService(CartRepository cartRepository, UserRepository userRepository, MenuItemRepository menuItemRepository) {
        this.cartRepository = cartRepository;
        this.userRepository = userRepository;
        this.menuItemRepository = menuItemRepository;
    }

    public List<CartDto> findall() {
        return cartRepository.findAllByOrderByIdAsc().stream().map(CartDto::from).toList();
    }

    public CartDto findById(Long id) {
        return CartDto.from(findCart(id));
    }

    private Cart findCart(Long id) {
        return cartRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cart not found"));
    }

    @Transactional
    public void delete(Long id) {
        cartRepository.delete(findCart(id));
    }

    @Transactional
    public CartDto create(CartRequest request) {
        Cart cart = request.toEntity();
        cart.setUser(findUser(request.userId()));
        cart.setMenuItem(findMenuItem(request.menuItemId()));
        return CartDto.from(cartRepository.save(cart));
    }

    @Transactional
    public CartDto update(Long id, CartRequest request) {
        Cart cart = findCart(id);
        request.update(cart);
        cart.setUser(findUser(request.userId()));
        cart.setMenuItem(findMenuItem(request.menuItemId()));
        return CartDto.from(cartRepository.save(cart));
    }

    private UserProfile findUser(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "User not found"));
    }

    private MenuItem findMenuItem(Long id) {
        return menuItemRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Menu item not found"));
    }

}
