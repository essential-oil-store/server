# API: Admin Stats

## URL
`GET /api/admin/stats`

## Description
Get admin dashboard statistics in one endpoint:
- `total`: total metrics across all time
- `period`: metrics within the selected period

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `admin`

If the user is not admin, the API returns `403 Forbidden`.

## Request

### Method
`GET`

### Headers
- `Authorization: Bearer {accessToken}`

### Query Parameters
- `period` (string, optional): Time period for statistics. Valid values:
  - `day` - Today's statistics
  - `week` - Last 7 days
  - `month` - Last 30 days
  - `year` - Last 365 days
  - `all` - All time (default if not provided)

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Admin stats retrieved successfully",
  "data": {
    "selectedPeriod": "month",
    "total": {
      "users": 100,
      "products": 50,
      "orders": 120,
      "revenue": 12345.67
    },
    "period": {
      "users": 5,
      "products": 2,
      "orders": 20,
      "pendingOrders": 5,
      "shippingOrders": 3,
      "completedOrders": 10,
      "cancelledOrders": 2,
      "revenue": 1234.56
    }
  }
}
```

### Response Fields
- `selectedPeriod` (string): Period selected by query (`day/week/month/year/all`)
- `total.users` (int): Total users (all time)
- `total.products` (int): Total products (all time)
- `total.orders` (int): Total orders (all time)
- `total.revenue` (decimal): Total revenue from completed orders (all time)
- `period.users` (int): Users created in selected period
- `period.products` (int): Products created in selected period
- `period.orders` (int): Orders created in selected period
- `period.pendingOrders` (int): Pending orders in selected period
- `period.shippingOrders` (int): Shipping orders in selected period
- `period.completedOrders` (int): Completed orders in selected period
- `period.cancelledOrders` (int): Cancelled orders in selected period
- `period.revenue` (decimal): Revenue from completed orders in selected period

### Error Responses

#### 400 Bad Request - Invalid Period
```json
{
  "status": 400,
  "message": "Invalid period. Must be: day, week, month, year, or all"
}
```

#### 401 Unauthorized
```json
{
  "status": 401,
  "message": "Authentication required"
}
```

#### 403 Forbidden
```json
{
  "status": 403,
  "message": "Admin privileges required"
}
```

#### 500 Internal Server Error
```json
{
  "status": 500,
  "message": "An unexpected error occurred"
}
```

## Example

### cURL

**Example 1: Get today's stats**
```bash
curl -X GET "http://localhost:8080/api/admin/stats?period=day" \
  -H "Authorization: Bearer {accessToken}"
```

**Example 2: Get last week's stats**
```bash
curl -X GET "http://localhost:8080/api/admin/stats?period=week" \
  -H "Authorization: Bearer {accessToken}"
```

**Example 3: Get all time stats**
```bash
curl -X GET "http://localhost:8080/api/admin/stats?period=all" \
  -H "Authorization: Bearer {accessToken}"
```

**Example 4: Get stats without period (defaults to all)**
```bash
curl -X GET "http://localhost:8080/api/admin/stats" \
  -H "Authorization: Bearer {accessToken}"
```

### JavaScript

**Example: Get monthly stats**
```javascript
fetch('http://localhost:8080/api/admin/stats?period=month', {
  headers: {
    'Authorization': 'Bearer ' + accessToken
  }
})
  .then(response => response.json())
  .then(data => {
    const stats = data.data;
    console.log('New users this month:', stats.period.users);
    console.log('Revenue this month:', stats.period.revenue);
    console.log('Total revenue (all time):', stats.total.revenue);
  });
```
