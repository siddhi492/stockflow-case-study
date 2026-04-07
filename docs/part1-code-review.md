# Part 1: Code Review and Debugging

## Given Code
The case study provided an API endpoint that creates a new product and then creates an inventory record for that product.

## Problems Identified

### 1. Product is incorrectly tied to one warehouse
The code stores `warehouse_id` directly inside the product.

This is a design issue because the requirements say that products can exist in **multiple warehouses**.  
A product should be stored in the `products` table, and the relationship between product and warehouse should be stored in the `inventory` table.

### 2. Two separate commits are used
The code commits the product first and then commits inventory in a second step.

This is risky because if the second commit fails, the product gets saved but inventory does not.  
That creates incomplete and inconsistent data in production.

### 3. No input validation
The code directly reads request values without checking whether:
- name is empty
- SKU is missing
- price is invalid
- initial quantity is negative
- warehouse_id is missing

This can lead to crashes or bad data being saved.

### 4. SKU uniqueness is not checked
The business rule says that SKU must be unique across the platform.

The given code does not check whether the SKU already exists before saving.  
This can create duplicate SKUs and cause confusion in stock management.

### 5. Price handling is unsafe
Price should use a decimal type because money values should not use floating-point logic.

In Java, `BigDecimal` is the safer choice for storing prices.

### 6. Warehouse existence is not checked
The code assumes that the given warehouse exists.

If the warehouse ID is wrong, the API may fail or store invalid data.

### 7. Duplicate inventory rows are possible
If the same product and warehouse combination is inserted more than once, duplicate inventory rows may be created.

The system should enforce a unique constraint on `(product_id, warehouse_id)`.

### 8. No proper error handling
The API always returns a success response after saving.

In a real application, proper HTTP errors should be returned for invalid input, duplicate SKU, or missing warehouse.

---

## Production Impact

These issues can cause:
- incorrect support for multiple warehouses
- partial data save
- duplicate SKUs
- invalid stock data
- unreliable API behavior
- difficult maintenance later

---

## Better Design

A better design is:

- keep `warehouse_id` out of the product table
- store warehouse-wise stock in the inventory table
- use a single transaction for product and inventory creation
- validate request data
- enforce unique SKU
- check warehouse existence before saving

---

## Corrected Approach in Spring Boot

In my Spring Boot solution, I would:

1. Validate request input
2. Check whether SKU already exists
3. Check whether warehouse exists
4. Save product and inventory inside one transaction
5. Keep warehouse relationship in inventory table only

---

## Reasoning

This approach is safer, matches the business requirements, and is easier to scale in the future.

It also correctly supports the rule that one product can be stored in many warehouses.