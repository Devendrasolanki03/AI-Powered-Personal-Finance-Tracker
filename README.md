# 📊 AI-Powered Personal Finance Tracker

## 📌 Project Overview
The **AI-Powered Personal Finance Tracker** is a full-stack web application designed to help users manage their personal finances efficiently.  
It allows users to track income and expenses, analyze spending patterns, plan budgets, and receive **AI-powered financial insights and recommendations using ChatGPT**.

This project follows **industry-standard layered architecture** with **secure JWT authentication** and **AI integration using Spring AI**.

---

## 🎯 Main Goal of the Project
The main goal of this project is to help users:

- Track income and expenses  
- Analyze spending behavior  
- Plan weekly, monthly, and yearly budgets  
- Get AI-based financial advice and budget recommendations  
- Improve saving habits through intelligent insights  

Instead of just showing raw financial data, the system converts data into **actionable financial intelligence**.

---

## 🧠 Why This Project is Important
Many people track expenses manually but fail to understand spending patterns.  
This project bridges that gap by:

- Providing automated financial analysis  
- Generating AI-driven savings recommendations  
- Helping users build financial discipline and smart financial habits  

---

## 🏗️ System Architecture

React Frontend

|

REST API (JSON)
|

Spring Boot Backend
|

Spring AI (ChatGPT API)
|

MySQL Database


---

## 🛠️ Technologies Used

### 🔹 Backend
- Java 17  
- Spring Boot 3  
- Spring Security (JWT Authentication)  
- Spring Data JPA & Hibernate  
- Spring AI (ChatGPT Integration)  
- Maven  

### 🔹 Database
- MySQL  

### 🔹 Frontend
- React.js  
- Axios  
- Chart.js / Recharts  
- Tailwind CSS / Material UI  

### 🔹 Tools & Utilities
- Postman  
- Git & GitHub  
- IntelliJ / Eclipse / STS  
- OpenAI API  

---

## 🚀 Features


---

## 🔄 Application Flow

### 🔐 Authentication Flow
1. User logs in (JWT / Google OAuth)  
2. JWT token generated  
3. Token sent in `Authorization: Bearer <token>`  
4. JwtFilter validates token  
5. Role-based access enforced  

---

### 💸 Expense Flow


### 💰 Income & Expense Management
- Add, update, delete income  
- Add, update, delete expenses  
- Category-wise expense tracking  
- User-specific financial data isolation  

---

### 📊 Reports & Analytics
- Weekly, Monthly, and Yearly income/expense reports  
- Category-wise spending analysis  
- Total savings calculation  
- Graphical dashboards in React (Charts & Analytics)  

---

### 🤖 AI-Powered Financial Insights
Using ChatGPT, the system provides:

- Personalized savings tips  
- AI-generated monthly budget plans  
- Spending behavior analysis  
- Financial habit improvement suggestions  

---

## 🗄️ Database Design

### 👤 Users
sers(user_id, name, email, password, role)


### 💰 Income


income(income_id, user_id, amount, source, income_date)


### 💸 Expense


expense(expense_id, user_id, category_id, amount, description, expense_date)


### 📊 Budget


budget(budget_id, user_id, category, monthly_limit)


### 🤖 AI Insights


ai_insights(insight_id, user_id, insight_text, generated_on)


---

## 🔄 Project Flow

### 🔐 Authentication Flow
1. User logs in  
2. JWT token generated  
3. Token sent in Authorization header  
4. JwtFilter validates token  
5. Role-based access granted  

---

### 💰 Expense Flow


Client → Controller → Service → Repository → MySQL


---

### 🤖 AI Advice Flow


Client → AI Controller → AI Service → ChatGPT API → Response


---

## 📂 Package Structure



com.example.finance

│

├── controller

├── service

├── repository

├── entity

├── dto

├── security

├── ai

├── exception

├── config

└── FinanceApplication.java


---

## 🔑 API Endpoints

### 🔐 Auth APIs


POST /api/auth/register

POST /api/auth/login


---

### 👤 User APIs (Admin Only)


GET /api/users

GET /api/users/{id}

PUT /api/users/{id}

DELETE /api/users/{id}


---

### 💰 Income APIs


POST /api/incomes/{userId}

GET /api/incomes/user/{userId}

PUT /api/incomes/{id}

DELETE /api/incomes/{id}


---

### 💸 Expense APIs


POST /api/expenses/{userId}

GET /api/expenses/user/{userId}

PUT /api/expenses/{id}

DELETE /api/expenses/{id}


---

### 📊 Report APIs (Weekly / Monthly / Yearly)


GET /api/expense-report/weekly

GET /api/expense-report/monthly

GET /api/expense-report/yearly

GET /api/expense-report/category-summary


---

### 🤖 AI APIs


GET /api/ai/chatgpt-advice/{userId}

POST /api/ai/budget/generate


---

## ⚙️ How to Run the Project

### ✅ Backend
1. Clone the repository 
 
2. Create MySQL database:
sql
CREATE DATABASE finance_db;


Add OpenAI API key in application.properties

Run Spring Boot Application

✅ Frontend
npm install
npm start

🧪 Sample Login Request
POST /api/auth/login

{
  "email": "user@gmail.com",
  "password": "12345"
}

💡 AI Prompt Example

Based on my expenses, suggest ways to reduce spending and generate a monthly budget plan.

🧠 Interview Value of This Project

✔ Real-world financial problem solving

✔ Full-stack integration (React + Spring Boot)

✔ AI recommendation system using ChatGPT

✔ Secure JWT authentication

✔ Database design & analytics

✔ Clean layered architecture

📌 Future Enhancements

Expense prediction using Machine Learning

Bank API integration

Mobile App version

Notifications & alerts

Export reports as PDF

👨‍💻 Author

Devendra Solanki

Java Backend / Full Stack Developer