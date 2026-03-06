# API: Order List

## URL
`GET /api/orders`

## Description
Get list of all orders for the authenticated user. Orders are sorted by creation date (newest first). Requires authentication.

## Request

### Method
`GET`

### Headers
```
Authorization: Bearer {accessToken}
```

### Query Parameters
No parameters required.

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Orders retrieved successfully",
  "data": {
    "orders": [
      {
        "id": 1,
        "status": "confirmed",
        "total": 42.97,
        "shippingAddress": "123 Main Street, City, Country",
        "shippingPhone": "0123456789",
        "shippingName": "John Doe",
        "notes": "Please deliver in the morning",
        "createdAt": "2024-01-15T10:30:00Z",
        "updatedAt": "2024-01-15T10:30:00Z"
      },
      {
        "id": 2,
        "status": "shipped",
        "total": 29.99,
        "shippingAddress": "123 Main Street, City, Country",
        "shippingPhone": "0123456789",
        "shippingName": "John Doe",
        "notes": null,
        "createdAt": "2024-01-14T09:15:00Z",
        "updatedAt": "2024-01-14T09:20:00Z"
      }
    ]
  }
}
```

### Error Responses

#### 401 Unauthorized - Authentication Required
```json
{
  "status": 401,
  "message": "Authentication required"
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
```bash
curl -X GET "http://localhost:8080/api/orders" \
  -H "Authorization: Bearer {accessToken}"
```

### JavaScript
```javascript
fetch('http://localhost:8080/api/orders', {
  method: 'GET',
  headers: {
    'Authorization': 'Bearer ' + accessToken
  }
})
  .then(response => response.json())
  .then(data => console.log(data));
```
