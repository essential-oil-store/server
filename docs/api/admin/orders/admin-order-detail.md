# API: Admin Order Detail

## URL
`GET /api/admin/orders/detail`

## Description
Get full detail of an order by ID (order info + user + products array).

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `admin`

## Query Parameters
- `id` (int, required): Order ID

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Admin order retrieved successfully",
  "data": {
    "order": {
      "id": 101,
      "user": {
        "id": 2,
        "email": "john@example.com",
        "fullName": "John Doe",
        "avatar": "",
        "role": "user",
        "status": "active"
      },
      "status": "pending",
      "total": 42.97,
      "shippingAddress": "123 Main Street",
      "shippingPhone": "0123456789",
      "shippingName": "John Doe",
      "notes": "Call before delivery",
      "createdAt": "2026-02-13T08:00:00Z",
      "updatedAt": "2026-02-13T08:00:00Z",
      "products": []
    }
  }
}
```

### Error Responses
#### 400 Bad Request
```json
{
  "status": 400,
  "message": "Order ID is required"
}
```

#### 404 Not Found
```json
{
  "status": 404,
  "message": "Order not found"
}
```
