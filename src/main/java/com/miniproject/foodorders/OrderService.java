package com.miniproject.foodorders;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Updates;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

public class OrderService {
    private final MongoCollection<Document> orders;

    public OrderService() {
        this.orders = MongoUtil.getDatabase().getCollection("orders");
    }

    public List<Document> getOrdersByUser(ObjectId userId) {
        return orders.find(eq("customerId", userId)).into(new ArrayList<>());
    }

    public void createOrder(Document user, List<Document> items) {
        Document order = new Document("customerId", user.getObjectId("_id"))
                .append("items", items)
                .append("status", OrderStatus.PLACED.name());
        orders.insertOne(order);
    }

    public void advanceOrderStatus(ObjectId orderId) {
        Document order = orders.find(eq("_id", orderId)).first();
        if (order != null) {
            String current = order.getString("status");
            String next = switch (OrderStatus.valueOf(current)) {
                case PLACED -> OrderStatus.PREPARING.name();
                case PREPARING -> OrderStatus.READY_FOR_DELIVERY.name();
                case READY_FOR_DELIVERY, OUT_FOR_DELIVERY, DELIVERED -> current; // no auto advance
            };
            orders.updateOne(eq("_id", orderId), Updates.set("status", next));
        }
    }

    // Delivery partner accepts order
    public void acceptOrder(ObjectId orderId) {
        orders.updateOne(eq("_id", orderId), Updates.set("status", OrderStatus.OUT_FOR_DELIVERY.name()));
    }

    // Delivery partner completes delivery
    public void completeDelivery(ObjectId orderId) {
        orders.updateOne(eq("_id", orderId), Updates.set("status", OrderStatus.DELIVERED.name()));
    }

    public List<Document> getAllOrders() {
        return orders.find().into(new ArrayList<>());
    }

    public List<Document> getOrdersByStatus(OrderStatus status) {
        return orders.find(eq("status", status.name())).into(new ArrayList<>());
    }
}
