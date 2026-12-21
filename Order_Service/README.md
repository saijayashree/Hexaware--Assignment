# Hexaware Java Track – Day 17, Set 1
## Order Service Persistence Layer (easy Java + MySQL JDBC)

This project covers all five tasks in Set 1:
1. `OrderDao`: create, findById, updateStatus, delete and list using `PreparedStatement` and try-with-resources.
2. `sp_place_order`: call a stored procedure with IN/OUT parameters. The procedure rolls back if stock is insufficient.
3. SQL injection: compare an unsafe `Statement` query with a safe `PreparedStatement` query.
4. Read `vw_order_summary` and map each row to a Java record.
5. Place 20 orders concurrently using `ExecutorService`. A separate connection is opened for each task. An optional Java 21 virtual-thread example is included.

## Requirements
- JDK 17 or later for the main project.
- MySQL 8.x.
- Maven.
- MySQL Workbench or another MySQL client.

> Virtual threads require JDK 21+. The optional example is in `optional-java21/VirtualThreadDemo.java`. The main project works with JDK 17.

## 1. Create the database
Open MySQL Workbench and run the complete script:
`sql/order_service.sql`

It creates the database, tables, sample products, stored procedure and view.

## 2. Configure the database login
Set these environment variables before running the Java program:

Windows PowerShell:
```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/order_service"
$env:DB_USER="root"
$env:DB_PASSWORD="your_mysql_password"
```

Linux/macOS:
```bash
export DB_URL="jdbc:mysql://localhost:3306/order_service"
export DB_USER="root"
export DB_PASSWORD="your_mysql_password"
```

If you prefer, edit `src/main/java/com/hexaware/day17/DBConnection.java` and enter your local username/password. Do not upload real passwords to GitHub.

## 3. Run the project
From this folder:
```bash
mvn compile
mvn exec:java
```

The program runs the DAO examples, stored procedure, injection demonstration, view reading and concurrent order example.

Run it again after checking stock. The stored procedure reduces product stock when an order succeeds. To reset the sample data, rerun the SQL script.

## File guide
- `OrderDao.java` – five CRUD/read methods.
- `OrderService.java` – calls the stored procedure.
- `SqlInjectionDemo.java` – unsafe and safe query examples.
- `OrderSummary.java` – record used for view rows.
- `OrderSummaryDao.java` – reads the SQL view.
- `ConcurrentOrderDemo.java` – 20 concurrent orders with one connection per task.
- `Main.java` – runs the demonstrations.
- `sql/order_service.sql` – schema, sample data, procedure and view.
- `optional-java21/VirtualThreadDemo.java` – optional virtual-thread example for JDK 21+.

## Important notes
- `PreparedStatement` treats user input as data, not SQL code.
- Each concurrent task gets its own JDBC connection. A JDBC connection should not be shared by multiple tasks at the same time.
- The stored procedure manages its own transaction. The Java caller checks the OUT status.
- The unsafe SQL injection method is intentionally vulnerable and is only for this local learning demonstration. Do not use it in a real application.
