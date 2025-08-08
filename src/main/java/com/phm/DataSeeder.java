package com.phm;

import com.phm.entities.*;
import dev.morphia.Datastore;

import java.util.Arrays;
import java.util.Date;

public class DataSeeder {

    public static void seedData(Datastore datastore) {
        // Insert Users
        User customer = new User();
        customer.setId("customer1");
        customer.setRole("Customer");
        customer.setName("John Doe");
        customer.setAddress("123 HCM");

        Customer customer1 = new Customer();
        customer1.setUserId("customer1");
        customer1.setUser(customer);
        customer1.setLastBuyDate(new Date());

        User employee = new User();
        employee.setId("employee1");
        employee.setRole("Employee");
        employee.setName("Jane Smith");
        employee.setAddress("123 HCM");

        Employee employee1 = new Employee();
        employee1.setUserId("employee1");
        employee1.setUser(employee);
        employee1.setOnboardingDate(new Date());

        datastore.insert(customer);
        datastore.insert(customer1);
        datastore.insert(employee);
        datastore.insert(employee1);

        // Insert Products
        Product product1 = new Product();
        product1.setId("product1");
        product1.setName("Product A");
        product1.setPrice(10.99);

        Product product2 = new Product();
        product2.setId("product2");
        product2.setName("Product B");
        product2.setPrice(15.49);

        Product product3 = new Product();
        product3.setId("product3");
        product3.setName("Product C");
        product3.setPrice(7.99);

        datastore.insert(product1);
        datastore.insert(product2);
        datastore.insert(product3);

        Order order = new Order();
        order.setId("order1");
        order.setCustomer(customer1);
        order.setCreatedDate(new Date());
        order.setEmployee(employee1);
        order.setCustomer(customer1);


        // Insert Order
        OrderItem item1 = new OrderItem();
        item1.setId("item1");
        item1.setProduct(product1);
        item1.setPrice(10.99);
        item1.setOrder(order);

        OrderItem item2 = new OrderItem();
        item2.setId("item2");
        item2.setProduct(product2);
        item2.setPrice(15.49);
        item2.setOrder(order);

        datastore.insert(item1);
        datastore.insert(item2);

        datastore.insert(order);

        System.out.println("Data seeded successfully.");
    }
}