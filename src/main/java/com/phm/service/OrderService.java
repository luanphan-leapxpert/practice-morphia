package com.phm.service;

import com.phm.entities.Order;
import com.phm.entities.OrderItem;
import dev.morphia.Datastore;
import dev.morphia.query.Query;
import dev.morphia.query.filters.Filter;
import dev.morphia.query.filters.Filters;

import java.util.List;

public class OrderService {

    private final Datastore datastore;

    public OrderService(Datastore datastore) {
        this.datastore = datastore;
    }

    public Order findOrderByIdWithItems(String orderId) {
        // Find the order by ID

        Order order = datastore.find(Order.class)
                .filter(Filters.eq("_id", orderId))
                .first();

        if (order != null) {
            // Find associated order items by order reference
            List<OrderItem> orderItems = datastore.find(OrderItem.class).filter(Filters.eq("order", order))
                    .iterator()
                    .toList();
            System.out.println("Order Items: " + orderItems);
        }

        return order;
    }

}
