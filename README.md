# 🍔 Food Ordering System (Java + MongoDB)

A console-based **Food Ordering System** built in **Java** using **OOP principles** and **MongoDB** as the backend database.  
It supports **Customers, Restaurant Owners, and Delivery Partners** with role-based menus.

---

## 🚀 Features

### 👤 Customers
- Login with username & password  
- View restaurant menu  
- Place orders  
- Track order status (PLACED → PREPARING → READY_FOR_DELIVERY → OUT_FOR_DELIVERY → DELIVERED)

### 🏪 Restaurant Owners
- Add new menu items  
- Toggle stock availability (mark items out of stock/in stock)  
- Advance order status (PLACED → PREPARING → READY_FOR_DELIVERY)  
- View all orders  

### 🚴 Delivery Partners
- View all **READY_FOR_DELIVERY** orders  
- Accept orders (mark as `OUT_FOR_DELIVERY`)  
- Mark orders as `DELIVERED`  

---

## 🛠️ Tech Stack

- **Java 17+**
- **Maven** (for dependency management & build)
- **MongoDB** (NoSQL database)
- **OOP principles** (Encapsulation, Abstraction, Separation of Concerns)

---

## 📂 Project Structure

food-ordering-system/
│── pom.xml
└── src/main/java/com/miniproject/foodorders/
├── Main.java # Entry point + Menus
├── MongoUtil.java # MongoDB connection helper
├── AuthService.java # Handles login/authentication
├── MenuService.java # Manages menu items
├── OrderService.java # Manages orders and status updates
├── OrderStatus.java # Enum for order lifecycle
├── Role.java # Enum for roles (CUSTOMER, OWNER, PARTNER)
└── SeedData.java # Seeds demo users & menu items


---

## ⚙️ Setup & Installation

### 1. Clone the Repository
```bash
git clone https://github.com/<your-username>/food-ordering-system.git
cd food-ordering-system
```

2. Ensure Requirements

Install Java 17+

Install Maven

Install & start MongoDB

mongod

3. Build the Project
mvn clean compile

4. Seed Demo Data

Run once to insert demo users & menu:

mvn exec:java -Dexec.mainClass="com.miniproject.foodorders.SeedData"

5. Run the Application
mvn exec:java -Dexec.mainClass="com.miniproject.foodorders.Main"

👥 Demo Accounts
Role	Email	Password
Customer	customer@demo.com	cust123
Restaurant Owner	owner@demo.com	owner123
Delivery Partner	rider@demo.com	rider123
🌀 Order Lifecycle

Customer places order → PLACED

Owner marks preparing → PREPARING

Owner marks ready → READY_FOR_DELIVERY

Delivery Partner accepts → OUT_FOR_DELIVERY

Delivery Partner delivers → DELIVERED

🧑‍💻 Contributing

Feel free to fork the repo and submit PRs.
If you find bugs or have feature requests, open an Issue
.

📜 License

MIT License © 2025 Sidharth P L
