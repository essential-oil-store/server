# API: Admin Create Order

## URL
`POST /api/admin/orders/create`

## Description
Create an order manually from admin panel.
`total` is calculated automatically on backend from `items` (sum of `product.price * quantity`).

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `admin`

## Request Body
```json
{
  "userId": 2,
  "status": "pending",
  "shippingAddress": "123 Main Street",
  "shippingPhone": "0123456789",
  "shippingName": "John Doe",
  "notes": "Manual order from admin",
  "items": [
    { "productId": 1, "quantity": 2 },
    { "productId": 3, "quantity": 1 }
  ]
}
```

## Response

### Success Response (201 Created)
```json
{
  "status": 201,
  "message": "Admin order created successfully",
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
      "notes": "Manual order from admin",
      "createdAt": "2026-02-13T08:00:00Z",
      "updatedAt": "2026-02-13T08:00:00Z",
      "products": []
    }
  }
}
```
