# Part 2: Database Design

## Objective
The database should support the following requirements:

- companies can have multiple warehouses
- products can be stored in multiple warehouses
- inventory level changes should be tracked
- suppliers provide products
- some products may be bundles
- low-stock alerts need sales activity information

---

## Main Tables

### 1. `companies`
Stores company details.

Example fields:
- id
- name
- created_at

### 2. `warehouses`
Stores warehouse details for each company.

Example fields:
- id
- company_id
- name
- address

Relationship:
- one company can have many warehouses

### 3. `product_types`
Stores product categories and low-stock thresholds.

Example fields:
- id
- company_id
- name
- low_stock_threshold

This is needed because the case study says low-stock threshold varies by product type.

### 4. `products`
Stores main product information.

Example fields:
- id
- company_id
- product_type_id
- name
- sku
- price
- is_bundle
- is_active

Important:
- SKU should be unique

### 5. `inventory`
Stores warehouse-wise quantity of products.

Example fields:
- id
- product_id
- warehouse_id
- quantity
- reserved_quantity
- updated_at

Important:
- one product can exist in many warehouses
- unique constraint should be added on `(product_id, warehouse_id)`

### 6. `inventory_movements`
Stores inventory change history.

Example fields:
- id
- inventory_id
- movement_type
- quantity_change
- reference_type
- reference_id
- created_at

This is needed because the requirements say inventory level changes must be tracked.

### 7. `suppliers`
Stores supplier details.

Example fields:
- id
- company_id
- name
- contact_email
- contact_phone

### 8. `supplier_products`
Links products and suppliers.

Example fields:
- id
- supplier_id
- product_id
- supplier_sku
- lead_time_days
- minimum_order_quantity
- is_primary

This is needed because one product can have multiple suppliers and one supplier can provide many products.

### 9. `bundle_components`
Stores products inside a bundle product.

Example fields:
- id
- bundle_product_id
- component_product_id
- component_quantity

This supports the rule that some products are bundles.

### 10. `sales_orders`
Stores sales order header.

Example fields:
- id
- company_id
- warehouse_id
- ordered_at

### 11. `sales_order_items`
Stores product-wise sales details.

Example fields:
- id
- sales_order_id
- product_id
- quantity
- unit_price

This is needed because the low-stock alert API should only alert for products with recent sales activity.

---

## Important Relationships

- one company -> many warehouses
- one company -> many products
- one product -> many warehouses through inventory
- one inventory row -> many inventory movements
- one supplier -> many products
- one product -> many suppliers
- one bundle product -> many component products
- one sales order -> many sales items

---

## Constraints and Indexes

### Constraints
- SKU should be unique
- inventory should have unique `(product_id, warehouse_id)`
- quantity should not be negative
- reserved quantity should not be negative
- bundle component quantity should be greater than zero

### Indexes
Indexes should be added on:
- company_id
- warehouse_id
- product_id
- sku
- ordered_at

These indexes improve performance for reporting and low-stock queries.

---

## Questions for Product Team

Since some requirements are incomplete, I would ask:

1. Is SKU unique globally or only inside one company?
2. What counts as recent sales activity: 7, 30, or 90 days?
3. Should low-stock alerts be warehouse-wise or company-total?
4. Can stock become negative?
5. Can one product have multiple suppliers?
6. Should bundles have their own inventory or be calculated from component stock?
7. Do we need reserved stock?
8. Do we need soft delete for products and warehouses?

---

## Design Decisions

### Why is inventory separate from product?
Because quantity depends on both:
- product
- warehouse

So stock should not be stored directly inside the product table.

### Why inventory movements?
Current stock alone is not enough.  
Businesses also need stock history for auditing and tracking changes.

### Why supplier_products?
Supplier and product have a many-to-many relationship.

### Why sales tables?
Sales tables are needed because low-stock alerts only apply to products with recent sales activity.

---

## Conclusion
This schema is simple, scalable, and supports the main business requirements of the StockFlow platform.
It also supports the low-stock alert API required in Part 3.