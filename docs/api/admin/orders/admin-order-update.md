# API: Admin Update Order

## URL
`POST /api/admin/orders/update`

## Description
Update order information and replace entire order item list.
`total` is calculated automatically on backend from `items` (sum of `product.price * quantity`).

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `admin`

## Request Body
```json
{
  "orderId": 101,
  "status": "shipping",
  "shippingAddress": "456 New Address",
  "shippingPhone": "0987654321",
  "shippingName": "Jane Doe",
  "notes": "Updated by admin",
  "items": [
    { "productId": 1, "quantity": 1 },
    { "productId": 4, "quantity": 2 }
  ]
}
```

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Admin order updated successfully",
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
      "status": "shipping",
      "total": 45.00,
      "shippingAddress": "456 New Address",
      "shippingPhone": "0987654321",
      "shippingName": "Jane Doe",
      "notes": "Updated by admin",
      "createdAt": "2026-02-13T08:00:00Z",
      "updatedAt": "2026-02-13T09:00:00Z",
      "products": []
    }
  }
}
```
