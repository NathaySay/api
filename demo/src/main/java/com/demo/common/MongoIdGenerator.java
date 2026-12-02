package com.demo.common;

import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.mapping.event.AbstractMongoEventListener;
import org.springframework.data.mongodb.core.mapping.event.BeforeConvertEvent;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Component;

import com.demo.address.Address;
import com.demo.auth.AuthAccount;
import com.demo.cart.Cart;
import com.demo.delivery.Delivery;
import com.demo.menu.MenuItem;
import com.demo.orders.Order;
import com.demo.orders.OrderItem;
import com.demo.payment.Payment;
import com.demo.restaurant.Restaurant;
import com.demo.user.UserProfile;

@Component
public class MongoIdGenerator extends AbstractMongoEventListener<Object> {
    private final MongoTemplate mongoTemplate;

    public MongoIdGenerator(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @Override
    public void onBeforeConvert(BeforeConvertEvent<Object> event) {
        Object source = event.getSource();

        if (source instanceof UserProfile entity && entity.getId() == null) {
            entity.setId(nextId("users"));
        } else if (source instanceof Address entity && entity.getId() == null) {
            entity.setId(nextId("addresses"));
        } else if (source instanceof AuthAccount entity && entity.getId() == null) {
            entity.setId(nextId("auth_accounts"));
        } else if (source instanceof Cart entity && entity.getId() == null) {
            entity.setId(nextId("carts"));
        } else if (source instanceof Delivery entity && entity.getDeliveryId() == null) {
            entity.setDeliveryId(nextId("deliveries"));
        } else if (source instanceof MenuItem entity && entity.getId() == null) {
            entity.setId(nextId("menu_items"));
        } else if (source instanceof Order entity && entity.getOrderId() == null) {
            entity.setOrderId(nextId("orders"));
        } else if (source instanceof OrderItem entity && entity.getId() == null) {
            entity.setId(nextId("order_items"));
        } else if (source instanceof Payment entity && entity.getPaymentId() == null) {
            entity.setPaymentId(nextId("payments"));
        } else if (source instanceof Restaurant entity && entity.getRestaurantId() == null) {
            entity.setRestaurantId(nextId("restaurants"));
        }
    }

    private Long nextId(String sequenceName) {
        Query query = Query.query(Criteria.where("_id").is(sequenceName));
        Update update = new Update().inc("sequence", 1);
        FindAndModifyOptions options = FindAndModifyOptions.options().returnNew(true).upsert(true);
        SequenceCounter counter = mongoTemplate.findAndModify(query, update, options, SequenceCounter.class);
        return counter == null ? 1L : counter.sequence();
    }

    private record SequenceCounter(Long sequence) {
    }
}
