package com.demo.orders;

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
@Transactional (readOnly = true) 
public class OrderService {

    private final OrderRepository orderRepository;
    private final MenuItemRepository menuItemRepository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository, MenuItemRepository menuItemRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.menuItemRepository = menuItemRepository;
        this.userRepository = userRepository;
    }

    public List<OrderDto> findall() {
        return orderRepository.findAllByOrderByOrderIdAsc().stream().map(OrderDto::from).toList();
    }

    public OrderDto findById(Long id) {
        return orderRepository.findById(id)
                .map(OrderDto::from)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));
    }

    private Order findOrder(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));
    }

    @Transactional
    public OrderDto update(Long id, OrderRequest request) {
        Order order = findOrder(id);
        applyRequest(order, request);
        return OrderDto.from(orderRepository.save(order));
    }

    @Transactional
    public OrderDto create(OrderRequest request) {
        Order order = new Order();
        applyRequest(order, request);
        return OrderDto.from(orderRepository.save(order));
    }

    private void applyRequest(Order order, OrderRequest request) {
        UserProfile user = userRepository.findById(request.userId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "User not found"));
        order.setUser(user);
        order.setOrderStatus(request.status());
        java.util.List<OrderItem> items = new java.util.ArrayList<>();
        request.items().forEach(line -> {
            MenuItem menuItem = menuItemRepository.findById(line.menuItemId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                            "Menu item not found: " + line.menuItemId()));
            if (!menuItem.isAvailable()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Menu item is unavailable: " + line.menuItemId());
            }
            items.add(new OrderItem(menuItem, line.quantity(), menuItem.getPrice()));
        });
        order.setItems(items);
    }

    @Transactional
    public void delete(Long id) {
        orderRepository.delete(findOrder(id));
    }

}
