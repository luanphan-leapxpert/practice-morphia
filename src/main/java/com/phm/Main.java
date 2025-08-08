package com.phm;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import com.phm.entities.User;
import com.phm.service.OrderService;
import dev.morphia.Datastore;
import dev.morphia.Morphia;

public class Main {

    public static void main(String[] args) {
        // Connection string to MongoDB
        String connectionString = "mongodb://root:23121998@localhost:27017";

        // Create a MongoClient
        MongoClient mongoClient = MongoClients.create(connectionString);

        // Create a Datastore instance
        Datastore datastore = Morphia.createDatastore(mongoClient, "test");

        long cnt = datastore.getCollection(User.class).countDocuments();;

        System.out.println("Datastore count successfully!: " + cnt);

//        // Map entity classes and ensure indexes
        datastore.getMapper().mapPackage("com.phm.entities");
        datastore.ensureIndexes();

//        DataSeeder.seedData(datastore);

        OrderService orderService = new OrderService(datastore);
        orderService.findOrderByIdWithItems("order1");


        // Close the connection when done
        mongoClient.close();
    }

}
