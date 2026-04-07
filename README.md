# StockFlow - Inventory Management System (Case Study)

This repository contains my solution for the StockFlow B2B inventory management case study.

The system is designed to help businesses manage products across multiple warehouses and track stock levels efficiently.

--------------------------------------------------

TECH STACK

- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Lombok

--------------------------------------------------

FEATURES IMPLEMENTED

Part 1: Code Review
- Identified issues in given API
- Explained production impact
- Suggested improved design

Part 2: Database Design
- Designed schema for:
  - companies
  - warehouses
  - products
  - inventory
  - suppliers
  - sales tracking
- Defined relationships and constraints

Part 3: API Implementation

GET /api/companies/{companyId}/alerts/low-stock

This API returns:
- low stock products
- warehouse details
- stock levels
- threshold values
- supplier information
- estimated days until stockout

--------------------------------------------------

SETUP INSTRUCTIONS

1. Create Database

CREATE DATABASE stockflow_db;

--------------------------------------------------

2. Configure Application

Open:
src/main/resources/application.properties

Update:

spring.datasource.url=jdbc:mysql://localhost:3306/stockflow_db
spring.datasource.username=root
spring.datasource.password=<your_mysql_password>

spring.jpa.hibernate.ddl-auto=update

--------------------------------------------------

3. Run Application

Right Click Project → Run As → Spring Boot App

--------------------------------------------------

4. Test API

GET http://localhost:8080/api/companies/1/alerts/low-stock

--------------------------------------------------

SAMPLE RESPONSE

{
  "alerts": [
    {
      "productId": 1,
      "productName": "Widget A",
      "sku": "WID-001",
      "warehouseId": 1,
      "warehouseName": "Main Warehouse",
      "currentStock": 5,
      "threshold": 20,
      "daysUntilStockout": 5,
      "supplier": {
        "id": 1,
        "name": "Supplier Corp",
        "contactEmail": "orders@supplier.com"
      }
    }
  ],
  "totalAlerts": 1
}

--------------------------------------------------

NOTES

- Tables are automatically created using JPA (Hibernate)
- schema.sql is included to show database design
- Project is kept simple for easy understanding
- Focus is on business logic and structure

--------------------------------------------------

CONCLUSION

This project demonstrates:
- backend development skills
- database design understanding
- REST API implementation
- handling incomplete requirements

The solution is simple, clean, and aligned with business requirements.