# 🚀 Smart Food Delivery Order Manager

A Java-based Order Management System that efficiently handles food delivery orders using Queue and Priority Queue data structures.  
Urgent orders are processed first, while normal orders follow FIFO (First In First Out) logic.

---

## 📌 Project Overview

Smart Food Delivery Order Manager is designed to simulate how real-world restaurants manage food orders.  

The system applies Data Structures and Object-Oriented Programming concepts to solve the problem of handling multiple orders efficiently.

This project demonstrates practical implementation of:

- Queue (FIFO)
- Priority Queue (Heap-based processing)
- OOP Concepts in Java

---

## 🎯 Problem Statement

In restaurants or food delivery systems:

- Multiple orders arrive at the same time  
- Urgent orders must be handled first  
- Manual tracking can cause confusion  

This system automates order processing using proper data structures.

---

## 🛠️ Features

- Add new food orders  
- Assign priority (Urgent / Normal)  
- Process orders based on priority  
- FIFO handling for normal orders  
- Clean output using overridden `toString()` method  
- Optional Java Swing UI  
- Optional CSV file storage  

---

## 🏗️ Project Structure

```
SmartFoodDelivery/
│
├── Order.java          → Represents a food order
├── OrderManager.java   → Handles queue & priority logic
├── Main.java           → Entry point of application
└── UI (Optional)       → Swing based interface
```

---

## 🧠 Data Structures Used

### 1️⃣ Queue
- Implements FIFO (First In First Out)
- Ensures fair processing of normal orders

### 2️⃣ PriorityQueue
- Uses Heap internally
- Processes urgent orders first
- Time Complexity: O(log n)

---

## ⏱️ Time Complexity

| Operation | Queue | PriorityQueue |
|-----------|--------|---------------|
| Add       | O(1)   | O(log n) |
| Remove    | O(1)   | O(log n) |
| Peek      | O(1)   | O(1) |

---

## 💻 Technologies Used

- Java
- OOP Concepts
- Queue & PriorityQueue
- Java Swing (UI)
- File Handling (CSV)

---

## 🌍 Real-World Inspiration

Food delivery platforms like:

- Zomato  
- Swiggy  

use similar priority-based order handling mechanisms internally.

---

## 🚀 Future Improvements

- Add database integration (MySQL)
- Convert to web application using Spring Boot
- Add login & authentication
- Add admin dashboard
- Deploy on cloud

---

## 👨‍💻 Author

Your Name  
B.Tech Computer Science  

---

## ⭐ Why This Project?

This project demonstrates real-world application of Data Structures and helps in understanding how priority-based systems work in industry.

If you like this project, consider giving it a ⭐
