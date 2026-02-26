# 📱 Phone Shop Management System – Backend API

## 📌 Project Description

**Phone Shop** is a backend RESTful API built with **Spring Boot 3**, designed to manage a mobile phone retail shop.

The system handles:

* 📦 Product & Inventory Management
* 🏷️ Brand & Model Management
* 🎨 Color Management
* 🛒 Sales & Cancellation
* 📊 Financial Reports
* 🔐 JWT Authentication & Authorization
* 📂 Excel Import for Products
* 📑 Swagger API Documentation

---

# 🏗️ Tech Stack

| Technology               | Description           |
| ------------------------ | --------------------- |
| ☕ Java 21                | Programming Language  |
| 🌱 Spring Boot 3.5.9     | Backend Framework     |
| 🗄️ PostgreSQL           | Database              |
| 🔄 Liquibase             | Database migration    |
| 🔐 Spring Security + JWT | Authentication        |
| 🧩 MapStruct             | DTO mapping           |
| 🧪 Lombok                | Boilerplate reduction |
| 📄 SpringDoc OpenAPI     | Swagger UI            |
| 📊 Apache POI            | Excel import support  |

---

# 🔐 Security Features

* JWT-based authentication
* Role-based access control
* Secured endpoints
* Stateless session management

JWT implementation using:

* `jjwt-api`
* `jjwt-impl`
* `jjwt-jackson`

---

# 📦 Completed Features

---

## 🏷️ 1. Brand Management

**Endpoints**

* `POST /brands` → Create brand
* `GET /brands` → Get all brands
* `GET /brands/{id}` → Get brand by ID
* `PUT /brands/{id}` → Update brand
* `GET /brands/{id}/models` → Get models under brand

✅ Brand-Model relationship implemented

---

## 📱 2. Model Management

* `POST /models`
* `GET /models`
* `GET /models/{id}`

✅ Linked with Brand
✅ Used in Product creation

---

## 🎨 3. Color Management

* `POST /colors`

✅ Used as product variation

---

## 📦 4. Product Management

* `POST /products` → Create product
* `POST /products/{productId}/setSalePrice` → Update sale price
* `POST /products/uploadProduct` → Upload product file
* `POST /products/importProduct` → Bulk import products

### Product includes:

* Brand
* Model
* Color
* Import price
* Sale price
* Quantity (Stock)

✅ Stock management implemented
✅ Excel import using Apache POI

---

## 🛒 5. Sale Management

* `POST /sales` → Create sale
* `PUT /sales/{saleId}/cancel` → Cancel sale

### Business Logic

✔ Reduce stock when sale created
✔ Restore stock when sale cancelled
✔ Profit calculation
✔ Sale status management

---

## 📊 6. Report Management

* `GET /reports/{startDate}/{endDate}`
* `GET /reports/v2/{startDate}/{endDate}`
* `GET /reports/expense/{startDate}/{endDate}`

### Report Features

✔ Total revenue
✔ Total cost
✔ Profit calculation
✔ Filter by date range
✔ Improved v2 report structure

---

# 🗂️ Project Structure

```
com.kinin.shop
 ├── config
 ├── controller
 ├── service
 ├── repository
 ├── entity
 ├── dto
 ├── mapper
 ├── security
 └── util
```

---

# 🗄️ Database Migration

Liquibase is used for:

* Creating tables
* Managing schema changes
* Version control of database

Liquibase config file:

```
src/main/resources/liquibase.properties
```

Run migration:

```bash
mvn liquibase:update
```

---

# 📄 API Documentation

Swagger UI available at:

```
http://localhost:8080/swagger-ui.html
```

Powered by:

* `springdoc-openapi-starter-webmvc-ui`

---

# ⚙️ How to Run

## 1️⃣ Clone Project

```bash
git clone <your-repository-url>
cd phoneshop
```

## 2️⃣ Configure Database

Update `application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/phoneshop
    username: postgres
    password: password
  jpa:
    hibernate:
      ddl-auto: none
```

## 3️⃣ Run Application

```bash
mvn clean install
mvn spring-boot:run
```

Application runs at:

```
http://localhost:8080
```

---

# 📈 Business Flow

## Inventory Flow

1. Create Brand
2. Create Model
3. Create Color
4. Create Product (Add stock)
5. Set Sale Price

---

## Sales Flow

1. Create Sale
2. System reduces stock
3. Revenue recorded
4. Profit calculated

If sale cancelled:

* Status updated
* Stock restored

---

# 📊 Profit Calculation Logic

```
Profit = (Sale Price - Import Price) × Quantity
```

---

# 🚀 Future Improvements

* Customer management module
* Invoice PDF generation
* Dashboard analytics
* Low stock alert
* Pagination & filtering
* Export report to Excel/PDF
* Docker deployment
* Unit & integration testing

---

# 👨‍💻 Author

Developed by **Kinin**
Spring Boot Phone Shop Backend API

---

If you want, I can also generate:

* 🔐 Full security documentation section
* 🐳 Dockerfile + docker-compose
* 📊 Complete ERD diagram
* 🧪 Testing README section
* 📦 Production deployment guide
