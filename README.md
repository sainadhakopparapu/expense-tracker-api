# Expense Tracker API

A RESTful API built with Spring Boot for tracking personal expenses, managing categories, and viewing monthly summaries.

## Tech Stack
- Java 17 | Spring Boot 3.2 | Spring Data JPA | H2 Database | Lombok | Maven

## Run the App
```bash
./mvnw spring-boot:run
```
App runs on **http://localhost:8081**  
H2 Console: **http://localhost:8081/h2-console**

## API Endpoints

### Categories
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/categories | Create a category |
| GET | /api/categories | Get all categories |
| GET | /api/categories/{id} | Get category by ID |
| PUT | /api/categories/{id} | Update category |
| DELETE | /api/categories/{id} | Delete category |

### Expenses
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/expenses?categoryId= | Add an expense |
| GET | /api/expenses | Get all expenses |
| GET | /api/expenses/{id} | Get expense by ID |
| GET | /api/expenses/category/{categoryId} | Filter by category |
| GET | /api/expenses/range?start=&end= | Filter by date range |
| GET | /api/expenses/monthly?year=&month= | Get monthly expenses |
| GET | /api/expenses/summary?year=&month= | Get monthly summary |
| PUT | /api/expenses/{id} | Update expense |
| DELETE | /api/expenses/{id} | Delete expense |

## Sample Requests

**Create a Category:**
```json
POST /api/categories
{
  "name": "Food",
  "description": "Groceries and dining",
  "color": "#FF5733"
}
```

**Add an Expense:**
```json
POST /api/expenses?categoryId=1
{
  "description": "Grocery shopping",
  "amount": 85.50,
  "expenseDate": "2025-01-15",
  "paymentMethod": "DEBIT_CARD",
  "notes": "Weekly groceries"
}
```

**Get Monthly Summary:**
```
GET /api/expenses/summary?year=2025&month=1
```
