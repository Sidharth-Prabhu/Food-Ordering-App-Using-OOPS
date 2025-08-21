package com.miniproject.foodorders;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.List;

public class SeedData {
    public static void insertDemoData() {
        MongoDatabase db = MongoUtil.getDatabase();
        MongoCollection<Document> users = db.getCollection("users");
        MongoCollection<Document> menu = db.getCollection("menu");

        if (users.countDocuments() == 0) {
            users.insertMany(List.of(
                    new Document("email", "customer@demo.com").append("password", "cust123").append("role", "CUSTOMER"),
                    new Document("email", "owner@demo.com").append("password", "owner123").append("role", "OWNER"),
                    new Document("email", "rider@demo.com").append("password", "rider123").append("role", "DELIVERY")
            ));
        }

        if (menu.countDocuments() == 0) {
            menu.insertMany(List.of(
                    new Document("name", "Pizza").append("price", 8.99).append("inStock", true),
                    new Document("name", "Burger").append("price", 5.49).append("inStock", true),
                    new Document("name", "Pasta").append("price", 7.99).append("inStock", true)
            ));
        }
    }
}
