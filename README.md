# EcommerceAPI

This is a simple  implementation of an Online Shopping Service that allows users to browse products, add items to a cart, place orders, make payments, and track order status.

---

## 🚀 Getting Started

### 1. Generate Project with Spring Initializr
1. Go to [Spring Initializr](https://start.spring.io/).
2. Fill in the details:
   - Project: Maven
   - Language: Java
   - Spring Boot Version: (latest stable, e.g., 3.x.x)
   - Group: onlineshoppingsystem
   - Artifact: 
   - Name: onlineshoppingsystem
   - Packaging: Jar
   - Java: 17 (or your installed version)
3. Add dependencies:
   - Spring Web
   - - Lombok
4. Click Generate, and extract the downloaded project.

---

### 2. Open in IntelliJ IDEA
1. Open IntelliJ IDEA.
2. Import the project by selecting the extracted folder.
3. Wait until Maven builds the project and dependencies are downloaded.

---

### 3. Run the Application
1. Locate the main class:  
   src/main/java/onlineshoppingsystem.java
2. Right-click and select Run 'OnlineshoppingsystemApplication'.
3. The application will start on http://localhost:8080 by default.

---

## 🛠️ Tech Stack
- Java 17+
- Spring Boot
- Maven
- REST API

Got it ✅
I’ll create a **README-style API documentation** for your **Online Shopping Service** controller with all endpoints, brief descriptions, and example requests.

---

# 🛒 Online Shopping Service APIs

This is a **Spring Boot REST API** that simulates an **Online Shopping System**.

It supports **products, customers, carts, orders, and payments** with different strategies.

---

## 🚀 Base URL

```
http://localhost:8080/shopping
```

---

## 📝 API Endpoints

### 📦 Product APIs

#### 1️⃣ Add Product

**POST** `/products`

**Request Body (JSON):**

```json
{
  "id": "P-101",
  "name": "iPhone 15",
  "price": 1200.00
}
```

**Query Params:**

* `stock` → number of units available

**Example:**

```
http://localhost:8080/shopping/products?stock=10
```

📌 **Description:** Adds a product with given stock to the system.

<img width="1366" height="768" alt="Screenshot (379)" src="https://github.com/user-attachments/assets/bca03658-de0c-468e-8ca7-b2c72c4a8056" />

---

#### 2️⃣ Search Products

**GET** `/products/search`

**Query Params:**

* `name` → product name or keyword

**Example:**

```
http://localhost:8080/shopping/products/search?name=iPhone
```

📌 **Description:** Searches for products matching a name/keyword.
<img width="1366" height="768" alt="Screenshot (378)" src="https://github.com/user-attachments/assets/1c470aad-2762-421f-96cd-fed9f0d84ac0" />

---

### 👤 Customer APIs

#### 3️⃣ Register Customer

**POST** `/customers`

**Query Params:**

* `name` → customer’s name
* `email` → customer’s email
* `password` → account password

**Request Body (JSON for Address):**

```json
{
  "street": "221B Baker Street",
  "city": "London",
  "zipCode": "NW1 6XE",
  "country": "UK"
}
```

**Example:**

```
http://localhost:8080/shopping/customers?name=John&email=john@example.com&password=12345
```

📌 **Description:** Registers a new customer with shipping address.
<img width="1366" height="768" alt="Screenshot (380)" src="https://github.com/user-attachments/assets/ded4887a-ae7d-4c99-a431-68d4444a7114" />

---

### 🛒 Cart APIs

#### 4️⃣ Add to Cart

**POST** `/cart/{customerId}/add`

**Path Variable:**

* `customerId` → ID of customer

**Query Params:**

* `productId` → product ID
* `quantity` → number of units
* `giftWrap` → `true`/`false` (default = false)

**Example:**

```
http://localhost:8080/shopping/cart/C-001/add?productId=P-101&quantity=2&giftWrap=true
```

📌 **Description:** Adds a product to customer’s cart with optional gift wrapping.
<img width="1366" height="768" alt="Screenshot (382)" src="https://github.com/user-attachments/assets/dfdb642f-5155-468d-bf0e-3cf974e27d9d" />

---

#### 5️⃣ View Cart

**GET** `/cart/{customerId}`

**Path Variable:**

* `customerId` → ID of customer

**Example:**

```
http://localhost:8080/shopping/cart/C-001
```

📌 **Description:** Retrieves all items in a customer’s shopping cart.
<img width="1366" height="768" alt="Screenshot (381)" src="https://github.com/user-attachments/assets/573b08f9-c1c6-4453-91b2-7f4946ed112a" />

---

### 📦 Order APIs

#### 6️⃣ Place Order with Credit Card

**POST** `/orders/{customerId}/credit`

**Path Variable:**

* `customerId` → ID of customer

**Query Params:**

* `cardNumber` → credit card number

**Example:**

```
http://localhost:8080/shopping/orders/C-001/credit?cardNumber=4111111111111111
```

📌 **Description:** Places an order and processes payment via **Credit Card**.

---

#### 7️⃣ Place Order with UPI

**POST** `/orders/{customerId}/upi`

**Path Variable:**

* `customerId` → ID of customer

**Query Params:**

* `upiId` → UPI payment ID

**Example:**

```
http://localhost:8080/shopping/orders/C-001/upi?upiId=john@upi
```

📌 **Description:** Places an order and processes payment via **UPI**.

---

### 📦 Order State Management

#### 8️⃣ Ship Order

**POST** `/orders/{orderId}/ship`

**Path Variable:**

* `orderId` → ID of order

**Example:**

```
http://localhost:8080/shopping/orders/O-1001/ship
```

📌 **Description:** Marks an order as **Shipped**.

---

#### 9️⃣ Deliver Order

**POST** `/orders/{orderId}/deliver`

**Path Variable:**

* `orderId` → ID of order

**Example:**

```
http://localhost:8080/shopping/orders/O-1001/deliver
```

📌 **Description:** Marks an order as **Delivered**.

---

#### 🔟 Cancel Order

**POST** `/orders/{orderId}/cancel`

**Path Variable:**

* `orderId` → ID of order

**Example:**

```
http://localhost:8080/shopping/orders/O-1001/cancel
```

📌 **Description:** Cancels an order (if possible).

---


---
