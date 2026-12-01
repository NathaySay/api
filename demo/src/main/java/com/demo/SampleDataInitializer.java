package com.demo;

import java.math.BigDecimal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.demo.address.Address;
import com.demo.address.AddressRepository;
import com.demo.address.AddressRequest;
import com.demo.cart.Cart;
import com.demo.cart.CartRepository;
import com.demo.menu.MenuItem;
import com.demo.menu.MenuItemRepository;
import com.demo.orders.Order;
import com.demo.orders.OrderItem;
import com.demo.orders.OrderRepository;
import com.demo.payment.Payment;
import com.demo.payment.PaymentRepository;
import com.demo.restaurant.Restaurant;
import com.demo.restaurant.RestaurantRepository;
import com.demo.user.UserProfile;
import com.demo.user.UserRepository;

@Component
public class SampleDataInitializer implements CommandLineRunner {
        private final UserRepository userRepository;
        private final AddressRepository addressRepository;
        private final RestaurantRepository restaurantRepository;
        private final MenuItemRepository menuItemRepository;
        private final CartRepository cartRepository;
        private final OrderRepository orderRepository;
        private final PaymentRepository paymentRepository;

        public SampleDataInitializer(UserRepository userRepository, AddressRepository addressRepository,
                        RestaurantRepository restaurantRepository, MenuItemRepository menuItemRepository,
                        CartRepository cartRepository, OrderRepository orderRepository,
                        PaymentRepository paymentRepository) {
                this.userRepository = userRepository;
                this.addressRepository = addressRepository;
                this.restaurantRepository = restaurantRepository;
                this.menuItemRepository = menuItemRepository;
                this.cartRepository = cartRepository;
                this.orderRepository = orderRepository;
                this.paymentRepository = paymentRepository;
        }

        @Override
        @Transactional
        public void run(String... args) {
                if (userRepository.count() > 0)
                        return;

                UserProfile user = userRepository.save(new UserProfile(
                                "Alex Morgan", 29, "Other", "alex.morgan@example.com", "12 Sukhumvit Road, Bangkok",
                                "0812345678"));

                Address address = new AddressRequest(user.getId(), "12 Sukhumvit Road", "Bangkok", "Bangkok",
                                "101100", "Home", true).toEntity();
                address.setUser(user);
                addressRepository.save(address);

                Restaurant restaurant = new Restaurant();
                restaurant.setRestaurantName("Bangkok Kitchen");
                restaurant.setOwner(user);
                restaurant.setOwnerName(user.getName());
                restaurant.setDescription("Thai comfort food made fresh to order.");
                restaurant.setCuisineType("Thai");
                restaurant.setContactNumber("021234567");
                restaurant.setAddress("88 Sukhumvit Road");
                restaurant.setCity("Bangkok");
                restaurant.setOpen(true);
                restaurant.setRating(new BigDecimal("4.7"));
                restaurant = restaurantRepository.save(restaurant);

                MenuItem menuItem = new MenuItem();
                menuItem.setName("Pad Thai");
                menuItem.setDescription("Stir-fried rice noodles with tamarind, egg, and peanuts.");
                menuItem.setCategory("Noodles");
                menuItem.setPrice(new BigDecimal("120.00"));
                menuItem.setAvailable(true);
                menuItem.setRestaurant(restaurant);
                menuItem = menuItemRepository.save(menuItem);

                cartRepository.save(new Cart(user, menuItem, 2));

                Order order = new Order();
                order.setUser(user);
                order.setOrderStatus(Order.OrderStatus.CONFIRMED);
                order.addItem(new OrderItem(menuItem, 2, menuItem.getPrice()));
                order = orderRepository.save(order);

                paymentRepository.save(new Payment(order, user, order.getTotalAmount(), Payment.PaymentMethod.CASH,
                                Payment.PaymentStatus.PENDING, "seed-transaction-001"));
        }
}
