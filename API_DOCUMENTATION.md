# Sales Tax Calculator REST API

## Overview
This REST API provides endpoints for calculating sales tax on items and shopping baskets according to the following rules:
- Basic sales tax: 10% on all goods except books, food, and medical products (exempt)
- Import duty: Additional 5% on all imported goods
- Tax amounts are rounded up to the nearest 0.05

## Base URL
\`\`\`
http://localhost:8080/api/sales-tax
\`\`\`

## Endpoints

### 1. Calculate Tax for Shopping Basket
**POST** `/baskets/calculate`

Calculate total tax and cost for a shopping basket containing multiple items.

#### Request Body
\`\`\`json
{
  "items": [
    {
      "name": "book",
      "shelfPrice": 12.49,
      "exempt": true,
      "imported": false,
      "quantity": 1
    },
    {
      "name": "music CD",
      "shelfPrice": 14.99,
      "exempt": false,
      "imported": false,
      "quantity": 1
    }
  ]
}
\`\`\`

#### Response
\`\`\`json
{
  "items": [
    {
      "name": "book",
      "priceIncludingTax": 12.49,
      "quantity": 1
    },
    {
      "name": "music CD",
      "priceIncludingTax": 16.49,
      "quantity": 1
    }
  ],
  "totalTax": 1.50,
  "totalCost": 28.98
}
\`\`\`

### 2. Calculate Tax for Single Item
**POST** `/items/calculate`

Calculate tax for a single item.

#### Request Body
\`\`\`json
{
  "name": "music CD",
  "shelfPrice": 14.99,
  "exempt": false,
  "imported": false,
  "quantity": 1
}
\`\`\`

#### Response
\`\`\`json
{
  "name": "music CD",
  "shelfPrice": 14.99,
  "taxAmount": 1.50,
  "priceIncludingTax": 16.49,
  "quantity": 1
}
\`\`\`

### 3. Get Example Calculations
**GET** `/examples`

Returns the three example calculations from the original problem.

#### Response
\`\`\`json
[
  {
    "items": [...],
    "totalTax": 1.50,
    "totalCost": 29.83
  },
  {
    "items": [...],
    "totalTax": 7.65,
    "totalCost": 65.15
  },
  {
    "items": [...],
    "totalTax": 6.70,
    "totalCost": 74.68
  }
]
\`\`\`

### 4. Health Check
**GET** `/health`

Returns API health status.

#### Response
\`\`\`
Sales Tax Calculator API is running
\`\`\`

## Error Responses

### Validation Error (400)
\`\`\`json
{
  "message": "Validation failed",
  "status": 400,
  "timestamp": "2024-01-15T10:30:00",
  "errors": [
    "name: Item name is required",
    "shelfPrice: Shelf price must be positive"
  ]
}
\`\`\`

### Server Error (500)
\`\`\`json
{
  "message": "An unexpected error occurred",
  "status": 500,
  "timestamp": "2024-01-15T10:30:00",
  "errors": ["Error details"]
}
\`\`\`

## Item Properties

| Property | Type | Required | Description |
|----------|------|----------|-------------|
| name | string | Yes | Item name |
| shelfPrice | decimal | Yes | Item price before tax (must be positive) |
| exempt | boolean | No | Whether item is exempt from basic sales tax (default: false) |
| imported | boolean | No | Whether item is imported (default: false) |
| quantity | integer | No | Item quantity (default: 1, must be positive) |

## Tax Rules

1. **Basic Sales Tax**: 10% applied to all items except those marked as exempt
2. **Import Duty**: 5% applied to all imported items (no exemptions)
3. **Rounding**: Tax amounts are rounded up to the nearest 0.05
4. **Exempt Items**: Books, food, and medical products are exempt from basic sales tax

## Example Usage

### cURL Examples

\`\`\`bash
# Calculate basket tax
curl -X POST http://localhost:8080/api/sales-tax/baskets/calculate \
  -H "Content-Type: application/json" \
  -d '{
    "items": [
      {"name": "book", "shelfPrice": 12.49, "exempt": true, "imported": false},
      {"name": "music CD", "shelfPrice": 14.99, "exempt": false, "imported": false}
    ]
  }'

# Calculate single item tax
curl -X POST http://localhost:8080/api/sales-tax/items/calculate \
  -H "Content-Type: application/json" \
  -d '{"name": "imported perfume", "shelfPrice": 47.50, "exempt": false, "imported": true}'

# Get examples
curl http://localhost:8080/api/sales-tax/examples

# Health check
curl http://localhost:8080/api/sales-tax/health
