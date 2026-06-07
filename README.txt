========================================================================
LAB 7: SPRING BOOT & JPA CRUD - FULL SUBMISSION
Course: Web Application Development
========================================================================

STUDENT INFORMATION
-------------------
Name:       Lê Tấn Thịnh
Student ID: ITCSIU22239
Class:      Lab_Group2

PROJECT OVERVIEW
-------------------
This project is a comprehensive Product Management System built using Spring Boot. 
It implements the MVC architecture with Spring Data JPA for database interactions 
and Thymeleaf for server-side rendering. 

This submission includes:
1. Part A: Basic CRUD operations.
2. Part B: Advanced Search, Validation, Sorting, and Statistics Dashboard.
3. Bonus: REST API endpoints, Image Upload, and Excel Export.

TECHNOLOGIES USED
-------------------
- Java JDK 17 / 21
- Spring Boot 3.3.x
- Spring Data JPA (Hibernate)
- Spring Web (MVC)
- Spring Validation (Jakarta)
- MySQL Connector
- Thymeleaf
- Apache POI (for Excel Export)
- Maven

COMPLETED FEATURES
-------------------

[PART A: IN-CLASS]
1. Project Setup: Configured Spring Initializr and MySQL connection.
2. Entity Layer: Created `Product` entity with JPA annotations and lifecycle callbacks.
3. Repository: Implemented `ProductRepository` extending JpaRepository.
4. Service/Controller: Built full CRUD logic (Create, Read, Update, Delete).
5. Basic Views: Thymeleaf templates for listing and editing products.

[PART B: HOMEWORK]
1. Advanced Search:
   - Filter by Name, Category, and Price Range (Min/Max) simultaneously.
2. Validation:
   - Server-side validation using `@NotBlank`, `@Min`, `@DecimalMin`.
   - Error messages displayed directly on the form fields.
3. Sorting:
   - Clickable table headers to sort by ID, Name, Price, etc. (Ascending/Descending).
4. Statistics Dashboard:
   - Dedicated page showing Total Inventory Count, Total Value, and Average Price.

[BONUS FEATURES]
1. Image Upload:
   - Ability to upload product images (JPG/PNG).
   - Images stored locally in `product-images/` and displayed in the table.
2. REST API:
   - Exposed JSON endpoints at `/api/products` for external access.
3. Excel Export:
   - Functionality to download the full product list as an `.xlsx` file.

PREREQUISITES & DATABASE SETUP
-------------------
1. Create Database:
   CREATE DATABASE product_management;

2. Configure Credentials:
   Open `src/main/resources/application.properties` and update:
   spring.datasource.username=[YOUR_DB_USERNAME]
   spring.datasource.password=[YOUR_DB_PASSWORD]

   *Note: The table `products` will be automatically created/updated by Hibernate.*

HOW TO RUN
-------------------
1. Open the project in VS Code.
2. Open the terminal.
3. Run the command:
   mvn spring-boot:run
4. Open your web browser to:
   http://localhost:8080/products

PROJECT STRUCTURE
-------------------
src/main/java/com/example/productmanagement/
  ├── MvcConfig.java                # Resource handler for displaying images
  ├── controller/
  │   ├── ProductController.java    # Main Web Controller
  │   ├── DashboardController.java  # Stats Dashboard
  │   ├── ExportController.java     # Excel Export
  │   └── ProductRestController.java # REST API (JSON)
  ├── entity/                       # Product.java
  ├── repository/                   # ProductRepository.java
  └── service/                      # ProductService.java & Impl

src/main/resources/
  ├── templates/
  │   ├── product-list.html         # Main Table View
  │   ├── product-form.html         # Create/Edit Form
  │   └── dashboard.html            # Statistics View
  └── application.properties

TESTING THE APPLICATION
-------------------
1. Basic CRUD:
   - Navigate to `/products`. Add, Edit, and Delete products.
   
2. Image Upload:
   - Create a new product and select a .jpg or .png file. Verify it appears in the list.

3. Advanced Search:
   - Use the form at the top of the list to filter by Category or Price Range.

4. Sorting:
   - Click the table headers (Name, Price) to toggle sorting order.

5. Validation:
   - Try creating a product with a negative price to see error messages.

6. Dashboard:
   - Click the "Dashboard" button to view inventory statistics.

7. Excel Export:
   - Click the "Excel" button to download the report.

8. REST API:
   - Visit `http://localhost:8080/api/products` to view the raw JSON data.

========================================================================