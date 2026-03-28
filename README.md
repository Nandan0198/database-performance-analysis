# 📊 Database Performance Analysis: Sharded vs Single Database

## 🚀 Project Overview

This project demonstrates a comparative analysis between a **single relational database** and a **sharded database architecture** using hash-based sharding. It highlights how data distribution across multiple database instances improves scalability, performance, and fault tolerance.

---

## 🎯 Objectives

* Understand database **sharding and replication concepts**
* Implement **hash-based sharding**
* Perform **read/write operations across shards**
* Analyze **performance improvements**
* Demonstrate **consistency and fault tolerance behavior**

---

## 🏗️ Architecture

```
                +------------------+
                |     Application  |
                +------------------+
                         |
                  Hash Function
                         |
        -----------------------------------
        |                |               |
   Shard 1          Shard 2         Shard 3
 (PostgreSQL)     (PostgreSQL)    (PostgreSQL)
```

---

## 🛠️ Technologies Used

* **Java (JDK 11+)**
* **PostgreSQL**
* **JDBC**
* **Maven**

---

## 📂 Project Structure

```
database-performance-analysis/
├── src/main/java/com/experiment/
│   └── Main.java
├── pom.xml
└── README.md
```

---

## ⚙️ Setup Instructions

### 1️⃣ Install PostgreSQL

* Install PostgreSQL from official website
* Start PostgreSQL service

---

### 2️⃣ Create Databases

```sql
CREATE DATABASE single_db;

CREATE DATABASE shard1_master;
CREATE DATABASE shard2_master;
CREATE DATABASE shard3_master;
```

---

### 3️⃣ Create Tables

```sql
CREATE TABLE users (
    user_id VARCHAR(50) PRIMARY KEY,
    username VARCHAR(100),
    email VARCHAR(255)
);
```

👉 Create the same table in all shards

---

### 4️⃣ Configure Database Connection

Update your Java code:

```java
jdbc:postgresql://localhost:5432/shard1_master
```

Replace credentials:

```
username: postgres
password: your_password
```

---

### 5️⃣ Add Dependency (pom.xml)

```xml
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <version>42.7.3</version>
</dependency>
```

---

## 🔑 Key Features

### ✅ Hash-Based Sharding

* Uses:

```
hash(userId) % 3
```

* Ensures even data distribution

---

### ✅ Write Operation

* Inserts user into appropriate shard

---

### ✅ Read Operation

* Fetches data from correct shard

---

### ✅ Scalability

* Load distributed across multiple databases

---

## ▶️ How to Run

1. Open project in IntelliJ / VS Code
2. Run:

```
Main.java
```

---

## 📊 Sample Output

```
Connected to all shards!
Inserted in shard: 2
Fetched User:
ID: user_12345
Name: Nandan
Email: nandan@gmail.com
```

---

## 📈 Observations

* Data is distributed across shards
* Write performance improves significantly
* Reads are faster when shard is known
* Cross-shard queries are slower

---

## ⚠️ Limitations

* Increased complexity in query handling
* Cross-shard operations are expensive
* Requires shard management

---

## ✅ Conclusion

Sharding improves **scalability and performance** by distributing data across multiple databases. However, it introduces complexity in query execution and consistency management.

## 👨‍💻 Author

**Nandan Kumar**
B.Tech IT Student

---

## ⭐ Future Improvements

* Add replication (master-slave)
* Implement load balancing
* Add performance benchmarking graphs
* Use connection pooling (HikariCP)

---
