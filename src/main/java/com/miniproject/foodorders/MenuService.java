package com.miniproject.foodorders;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MenuService {
    private final MongoCollection<Document> menu;

    public MenuService() {
        MongoDatabase db = MongoUtil.getDatabase();
        menu = db.getCollection("menu");
    }

    public void addMenuItem(String name, double price, boolean inStock) {
        menu.insertOne(new Document("name", name)
                .append("price", price)
                .append("inStock", inStock));
    }

    public List<Document> getAllMenuItems() {
        return menu.find().into(new ArrayList<>());
    }

    public Optional<Document> getMenuItemById(String id) {
        return Optional.ofNullable(menu.find(new Document("_id", new ObjectId(id))).first());
    }

    public void toggleStock(String id) {
        Document item = menu.find(new Document("_id", new ObjectId(id))).first();
        if (item != null) {
            boolean current = item.getBoolean("inStock", true);
            menu.updateOne(new Document("_id", item.getObjectId("_id")),
                    new Document("$set", new Document("inStock", !current)));
        }
    }
}
