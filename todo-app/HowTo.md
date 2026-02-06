# Todo Application - How To Guide

This comprehensive guide will walk you through all the features and functionalities of the Todo Application with detailed examples and step-by-step instructions.

## 📑 Table of Contents

1. [Initial Setup](#initial-setup)
2. [User Management](#user-management)
3. [Todo List Operations](#todo-list-operations)
4. [Todo Item Operations](#todo-item-operations)
5. [Advanced Features](#advanced-features)
6. [WebSocket Integration](#websocket-integration)

---

## 🎬 Initial Setup

### Prerequisites Check

Before starting, ensure you have:
- Java 21 installed: `java -version`
- Maven installed: `mvn -version`
- Redis running: `redis-cli ping` (should return "PONG")
- H2DB running (if using in-memory database) otherwise ensure PostgreSQL is set up and configured in `application.yaml`

### Starting the Application

**Windows (Code editor):**
```cmd
Configure in your code editor and run the SpringBoot application
```

### Verify Application is Running

```cmd
curl http://localhost:8080/actuator/health
```

Expected response:
```json
{"status":"UP"}
```

---

## 👤 User Management

### 1. Default Users

**Endpoint:** `POST /api/user/create`


User Create and login are not yet developed so you can use default users.
Default user (userId):
- SLFL (10002)
- VIKAS (10001)

**Usage:** Save the token for future authenticated requests (in a real implementation).

---

## 📋 Todo List Operations

### 1. Create a Todo List

**Endpoint:** `POST /todo/api/list/create`

**Example 1: Todo List**
```json
{"listName":"Work Task","userName":"johndoe123"}
```


**Example 2: Personal Shopping List**
```cmd
curl -X POST http://localhost:8080/todo/api/list/create ^
  -H "Content-Type: application/json" ^
  -d "{\"listName\":\"Shopping List\",\"userName\":\"johndoe123\"}"
```

**Example 3: Project Planning List**
```cmd
curl -X POST http://localhost:8080/todo/api/list/create ^
  -H "Content-Type: application/json" ^
  -d "{\"listName\":\"Project Planning\",\"userName\":\"janedoe456\"}"
```

### 2. Get All Todo Lists for a User

**Endpoint:** `GET /todo/api/list/get-all`

```

### 3. Share a Todo List with Another User

**Endpoint:** `POST /todo/api/list/share/{listId}`

If you are the owner of the List.
You can share the list with another user by specifying their username and the permission level.

```

## ✅ Todo Item Operations

### 1. Create Todo Items

**Endpoint:** `POST /todo/api/item/create`

By using Create API, you can create TODO item.

### 2. Get All Items in a List

**Endpoint:** `POST /todo/api/item/get-todo-item`

### 3. Update a Todo Item

**Endpoint:** `PUT /todo/api/update/{listId}/item/{itemId}`


### 4. Delete a Todo Item

**Endpoint:** `DELETE /todo/api/delete/{listId}/item/{itemId}`


## 🔍 Advanced Features

### 1. Filter Items by Status

**Endpoint:** `POST /todo/api/item/filter-item`

### 2. Sort Items


**Available Sort Fields:**
- `priority` - Sort by priority level (1-5)
- `dueDate` - Sort by due date
- `createdAt` - Sort by creation timestamp

---

## 🔌 WebSocket Integration

### Connect to WebSocket

I have created html page on localhost:8080, there you can connect with websocket by clicking "Connect"
button.


---

## 🛠 Real time Collaboration with WebSocket
### Share List and Collaborate

When you share a list with another user, they can connect to the WebSocket and receive real-time updates.

### On same server collaboration

Both users should open the HTML page on localhost:8080 in their browsers.
When one user makes changes (add/update/delete items), the other user will see the updates in real-time.

### On different server collaboration
Both users should open the HTML page on their respective localhost:8080 in their browsers.
When one user makes changes (add/update/delete items), the other user will see the updates in real-time.


## 🎓 Additional Resources

### Testing Tools
- **Postman**: Import OpenAPI spec for visual testing
- **Swagger UI**: Interactive API documentation

### Sample Data Files

Postman collection is attached with sample data files and API lists.

**Version:** 1.0.0-SNAPSHOT