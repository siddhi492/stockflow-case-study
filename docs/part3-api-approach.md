# Part 3: Low Stock Alert API

## Endpoint
`GET /api/companies/{companyId}/alerts/low-stock`

## Objective
The goal of this endpoint is to return low-stock alerts for a company.

Each alert should include:
- product details
- warehouse details
- current stock
- threshold
- estimated days until stockout
- supplier information

---

## Assumptions

Because the requirements are incomplete, I made the following assumptions:

1. recent sales activity means sales in the last 30 days
2. low-stock threshold comes from `product_types.low_stock_threshold`
3. alerts are created warehouse-wise
4. primary supplier is used for reorder information
5. if average daily sales is zero, `daysUntilStockout` is null

---

## Logic Used

The API works in the following steps:

1. Check whether the company exists
2. Fetch active inventory records for all warehouses of that company
3. For each inventory row, get:
   - product
   - warehouse
   - product type threshold
4. Compare current stock with threshold
5. If stock is below threshold, check recent sales in last 30 days
6. If recent sales exist, calculate:
   - average daily sales
   - days until stockout
7. Fetch primary supplier information
8. Build alert response
9. Return all alerts and total alert count

---

## Edge Cases Considered

- company not found
- no low-stock products
- no recent sales for a product
- missing product type
- no primary supplier available

In these situations, the API either skips the record or returns an empty alert list.

---

## Reasoning

I used a simple service-based approach because it is easy to read, explain, and maintain.

For a real production system, performance can be improved by using:
- projection-based queries
- fewer database calls
- aggregation in SQL

But for this case study, I focused on:
- correctness
- readability
- matching the business rules

---

## Example Output

```json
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