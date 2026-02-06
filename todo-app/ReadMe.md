# Todo Application

A full-featured Todo List Management application built with Spring Boot, featuring real-time updates via WebSocket, Redis caching, and comprehensive REST APIs.

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Technology Stack](#technology-stack)
- [Architecture](#architecture)
- [Getting Started](#getting-started)
- [API Documentation](#api-documentation)
- [Database Schema](#database-schema)
- [Configuration](#configuration)
- [Architecture](#architecture)

## 🎯 Overview

This Todo Application provides a robust platform for managing personal and shared todo lists. Users can create multiple todo lists, add items with priorities and due dates, share lists with other users with different permission levels, and receive real-time updates through WebSocket connections.

## ✨ Features

### User Management
- **Under development**:
-
### Todo List Management
- **Create Todo Lists**
- **Share Lists**
- **View All Lists**
- **Permission Control**

### Todo Item Management
- **Create/Update/Delete/Filter/Sort Items**

### Real-time Features
- **WebSocket Support**: Real-time updates for collaborative lists
- **Redis Integration**: Fast caching and pub/sub messaging
- **Live Notifications**: Instant updates when list items change

## 🏗 Architecture
Separate Architecture image doc is attached in image folder.

![Todo_Architecture.jpg](img/Todo_Architecture.jpg)

### Application Structure

```
Config
Controller
dto
entity
enums
exception
repository
service
```

### Design Patterns
- **MVC Pattern**: Separation of concerns with Controller-Service-Repository layers
- **DTO Pattern**: Data transfer objects for API communication
- **Repository Pattern**: Data access abstraction
- **Dependency Injection**: Spring's IoC container
- **Builder Pattern**: For constructing complex objects (Lombok @Builder)

## 🚀 Getting Started

### Prerequisites
- Java 21 or higher
- Maven 3.6+
- Redis Server (for caching and messaging features)
- Git

### Installation

1. **Clone the repository**


2. **Install Redis** (if not already installed)


3. **Start Redis Server**


4. **Build the project**

5. **Run the application**

The application will start on `http://localhost:8080`

### Quick Start

1. **Follow HowTo.md for details**

## 📚 API Documentation

The complete API documentation is available in OpenAPI 3.0 format. See the `openapi.yaml` file in the root directory.

### API Endpoints Overview

#### User Management
- `POST /api/user/create` - Register a new user
- `POST /api/user/login` - User login

#### Todo List Management
- `POST /todo/api/list/create` - Create a new todo list
- `GET /todo/api/list/get-all` - Get all todo lists for a user
- `POST /todo/api/list/{listId}` - Share a todo list

#### Todo Item Management
- `POST /todo/api/item/create` - Create a new todo item
- `PUT /todo/api/update/{listId}/item/{itemId}` - Update a todo item
- `DELETE /todo/api/delete/{listId}/item/{itemId}` - Delete a todo item
- `POST /todo/api/item/get-todo-item` - Get all items in a list
- `POST /todo/api/item/filter-item` - Filter items by status
- `GET /todo/api/item/sort-item/{listId}/{fieldName}` - Sort items by field

#### WebSocket
- `/ws` - WebSocket endpoint for real-time updates
- `/app/subscribe` - Subscribe to topic updates

### API Tools
- **Swagger UI**: Import `openapi.yaml` into [Swagger Editor](https://editor.swagger.io/)
- **Postman**: Import the OpenAPI spec into Postman
- **curl**: Command-line testing (see examples in HowTo.md)

## 🗄 Database Schema

### Main Entities

#### Users
- `id` (Primary Key)
- `userName` (Unique)
- `password` (Encrypted)
- `email` (Valid email format)
- `createdAt`

#### TodoList
- `listId` (Primary Key)
- `listName`
- `userId` (Foreign Key → Users)
- `createdAt`

#### TodoItems
- `itemId` (Primary Key)
- `listId` (Foreign Key → TodoList)
- `content`
- `priority` 
- `status` (PENDING, IN_PROGRESS, COMPLETED)
- `dueDate`
- `createdBy`
- `createdAt`
- `updatedBy`
- `updatedAt`

#### UserListPermission
- `id` (Primary Key)
- `userId` (Foreign Key → Users)
- `listId` (Foreign Key → TodoList)
- `permission` (OWNER, READ, WRITE)

## ⚙ Configuration

### Application Properties

The application is configured via `application.yaml`:

## 📝 Status Codes

| Status Code | Description |
|-------------|-------------|
| 200 | Success |
| 400 | Bad Request - Invalid input data |
| 404 | Not Found - Resource doesn't exist |
| 500 | Internal Server Error |

**Version**: 1.0.0-SNAPSHOT

## ⚙ AppPage

### Landing page to connect to Websocket and save Todo items

![index_page.jpg](img/index_page.jpg)

### Items are visible by all users as soon as it's saved

![Item_Save.jpg](img/Item_Save.jpg)