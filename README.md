# Expense Tracker 💰

A full-stack Expense Tracker application built using **React.js, Spring Boot, Spring Security, and MySQL**. It helps users manage their daily income and expenses through a secure platform with expense management, category filtering, dashboard analytics, and financial summaries.

The application uses JWT-based authentication and role-based authorization to protect user data and secure backend APIs.

---

## 🚀 Features

### 🔐 Authentication & Security
- User Registration and Login
- JWT-based authentication
- Spring Security integration
- BCrypt password hashing
- Role-based access control (USER and ADMIN)
- Protected REST APIs
- User-specific expense access

### 💸 Expense Management
- Add new expenses
- Update existing expenses
- Delete expenses
- View all expenses
- Filter expenses by category
- Secure user-specific expense operations

### 📊 Dashboard & Analytics
- Total Income
- Total Expenses
- Available Balance
- Monthly Expense Reports
- Total Expense Entries
- Pie Chart Analytics using Chart.js

### 👨‍💼 Admin Features
- Role-based admin access
- Protected admin endpoints

### 🎨 User Interface
- Responsive dashboard layout
- Separate Dashboard and Expense views
- Clean and modern styling
- Interactive charts and expense summaries

---

## 🛠️ Tech Stack

| Category | Technologies |
|---|---|
| Frontend | React.js, JavaScript, HTML, CSS |
| HTTP Client | Axios |
| Charts | Chart.js, React ChartJS 2 |
| Backend | Java 17, Spring Boot |
| Security | Spring Security, JWT, BCrypt |
| Database | MySQL |
| API Development & Testing | REST APIs, Postman |
| Automated Testing | JUnit, Mockito, Spring Boot Test |
| Build Tool | Maven |
| Version Control | Git, GitHub |

---

## 🧪 Backend Testing

The backend includes automated unit and integration tests covering core application functionality and security.

**Test coverage includes:**
- Expense service tests
- Expense controller tests
- JWT service tests
- Security integration tests
- Application context tests

**Total: 29 automated tests**

To execute the backend test suite:

```bash
mvn clean test
```

---

## 📂 Project Structure

```text
Expense-Tracker-App/
│
├── Expense tracker backend/
│   └── expense.tracker/
│       ├── src/
│       │   ├── main/
│       │   │   ├── java/com/ammu/expensetracker/
│       │   │   │   ├── config/
│       │   │   │   ├── controller/
│       │   │   │   ├── dto/
│       │   │   │   ├── entity/
│       │   │   │   ├── repository/
│       │   │   │   ├── security/
│       │   │   │   └── service/
│       │   │   └── resources/
│       │   └── test/
│       ├── Dockerfile
│       └── pom.xml
│
├── expense-tracker-frontend/
│   └── src/
│
├── screenshots/
│
└── README.md
```

---

## ⚙️ Installation & Setup

### 1. Clone the Repository

```bash
git clone https://github.com/AmruthavarshiniAvvari/Expense-Tracker-App.git
```

### 2. Database Setup

- Install MySQL.
- Create a database named `expense_tracker`.

```sql
CREATE DATABASE expense_tracker;
```

### 3. Backend Setup

Open the backend project in IntelliJ IDEA.

Navigate to:

```text
Expense tracker backend/expense.tracker
```

Configure the following environment variables before running the application:

| Variable | Description |
|---|---|
| DB_URL | MySQL database connection URL |
| DB_USERNAME | MySQL username |
| DB_PASSWORD | MySQL password |
| JWT_SECRET | Secure secret key for JWT signing |

Example database URL:

```text
jdbc:mysql://localhost:3306/expense_tracker
```

The application reads database credentials and the JWT secret from environment variables rather than hardcoding them in the application configuration.

Run the Spring Boot application.

Backend runs at:

```text
http://localhost:8080
```

### 4. Frontend Setup

Open the frontend folder in VS Code.

```bash
cd expense-tracker-frontend
```

Install dependencies:

```bash
npm install
```

Start the frontend:

```bash
npm start
```

Frontend runs at:

```text
http://localhost:3000
```

---

## 📸 Application Screenshots

### Login Page

![Login](screenshots/Login.png)

### Dashboard

![Dashboard](screenshots/Dashboard.png)

### Expense Management

![Expenses](screenshots/Expenses.png)

### Admin Dashboard

![Admin Dashboard](screenshots/Admindashboard.png)

### Homepage

![Homepage](screenshots/Home.png)

---

## 👩‍💻 Author

**Amrutha Varshini Avvari**

Java Full Stack Developer | React.js | Spring Boot | MySQL

---

## ⭐ Project Status

**Completed and functional**

This project demonstrates full-stack application development, REST API design, authentication and authorization, database integration, and automated backend testing.
