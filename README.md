# 🛒 E-Commerce Website

A full-stack e-commerce web application built with **Spring Boot** (Backend) and **React** (Frontend).

---

## 📋 Table of Contents

- [Features](#-features)
- [Technology Stack](#-technology-stack)
- [Prerequisites](#-prerequisites)
- [Project Structure](#-project-structure)
- [Installation & Setup](#-installation--setup)
- [Running the Application](#-running-the-application)
- [API Documentation](#-api-documentation)
- [License](#-license)

---

## ✨ Features

### For Customers:
- 🔐 User Registration & Login
- 🛍️ Browse Products by Categories
- 🔍 Search Products
- 🛒 Add to Cart
- 💳 Checkout & Order Management
- 📦 View Order History
- 👤 User Profile Management

### For Admins:
- 📊 Admin Dashboard
- ➕ Add/Edit/Delete Products
- 📦 Manage Orders
- 👥 Manage Users
- 📈 View Sales Analytics

---

## 🛠 Technology Stack

### Backend:
- **Java 8+**
- **Spring Boot** - REST API Framework
- **Spring Security** - Authentication & Authorization
- **Spring Data JPA** - Database Operations
- **MySQL** - Database
- **Maven** - Dependency Management

### Frontend:
- **React.js** - UI Framework
- **React Router** - Navigation
- **Axios** - HTTP Client
- **Bootstrap/Material-UI** - Styling
- **Node.js & npm** - Package Management

---

## 📦 Prerequisites

Before you begin, ensure you have the following installed:

- ☕ **Java Development Kit (JDK) 8 or higher**
  - [Download JDK](https://www.oracle.com/java/technologies/downloads/)
  
- 🗄️ **MySQL Server 5.7+**
  - [Download MySQL](https://dev.mysql.com/downloads/)
  
- 📦 **Node.js (v14+) and npm**
  - [Download Node.js](https://nodejs.org/)
  
- 🔧 **Maven** (Usually bundled with IDEs)
  
- 💻 **IDE** (IntelliJ IDEA, Eclipse, or VS Code)

---

## 📁 Project Structure

```
Ecommerce-Website/
├── backend/                    # Spring Boot Backend
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/ecommerce/
│   │   │   │       ├── controller/    # REST Controllers
│   │   │   │       ├── model/         # Entity Classes
│   │   │   │       ├── repository/    # JPA Repositories
│   │   │   │       ├── service/       # Business Logic
│   │   │   │       └── config/        # Configuration Files
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   └── pom.xml                # Maven Dependencies
│
├── frontend/                   # React Frontend
│   ├── public/
│   ├── src/
│   │   ├── components/        # React Components
│   │   ├── pages/             # Page Components
│   │   ├── services/          # API Services
│   │   ├── utils/             # Utility Functions
│   │   ├── App.js
│   │   └── index.js
│   ├── package.json
│   └── README.md
│
└── README.md                   # This File
```

---

## 🚀 Installation & Setup

### Step 1: Clone the Repository

```bash
git clone https://github.com/bejoy-jbt/Ecomerce-Website-using-springboot-react.git
cd Ecomerce-Website-using-springboot-react
```

### Step 2: Setup Database

1. **Create MySQL Database:**

```sql
CREATE DATABASE ecommerce_db;
```

2. **Configure Database Connection:**

Navigate to `backend/src/main/resources/application.properties` and update:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL5Dialect
```

### Step 3: Setup Backend (Spring Boot)

1. **Navigate to backend directory:**

```bash
cd backend
```

2. **Install dependencies and build:**

```bash
mvn clean install
```

### Step 4: Setup Frontend (React)

1. **Navigate to frontend directory:**

```bash
cd ../frontend
```

2. **Install npm packages:**

```bash
npm install
```

3. **Configure API Base URL:**

Create a `.env` file in the frontend directory:

```env
REACT_APP_API_URL=http://localhost:8080/api
```

---

## ▶️ Running the Application

### Start Backend Server:

```bash
# From backend directory
cd backend
mvn spring-boot:run
```

The backend will start on: **http://localhost:8080**

### Start Frontend Development Server:

```bash
# From frontend directory
cd frontend
npm start
```

The frontend will start on: **http://localhost:5173**

---

## 📚 API Documentation

### Base URL
```
http://localhost:8080/api
```

### Main Endpoints:

#### Authentication
- `POST /auth/register` - Register new user
- `POST /auth/login` - User login

#### Products
- `GET /products` - Get all products
- `GET /products/{id}` - Get product by ID
- `POST /products` - Add new product (Admin)
- `PUT /products/{id}` - Update product (Admin)
- `DELETE /products/{id}` - Delete product (Admin)

#### Cart
- `GET /cart` - Get user cart
- `POST /cart/add` - Add item to cart
- `DELETE /cart/{id}` - Remove item from cart

#### Orders
- `GET /orders` - Get user orders
- `POST /orders` - Place new order
- `GET /orders/{id}` - Get order details

---





## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 👤 Author

**Bejoy JBT**

- GitHub: [@bejoy-jbt](https://github.com/bejoy-jbt)

---

## 🙏 Acknowledgments

- Spring Boot Documentation
- React Documentation
- MySQL Documentation
- All contributors who help improve this project

---

## 📞 Support

If you have any questions or need help, please:
- Open an issue on GitHub
- Contact: [bejoyjbt7@gmail.com]

---

**⭐ If you find this project helpful, please give it a star!**
