package com.miniproject.foodorders;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class AuthService {
    private final MongoCollection<Document> users;

    public AuthService() {
        MongoDatabase db = MongoUtil.getDatabase();
        users = db.getCollection("users");
    }

    public Document login(String email, String password) {
        return users.find(new Document("email", email).append("password", password)).first();
    }
}
