# API: Delivery Pending Order List

## URL
`GET /api/delivery/orders/pending`

## Description
List orders with status `pending` that can be received by delivery users.

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `delivery`

## Query Parameters
- `orderBy` (string, optional): `id`, `created_at`, `updated_at`, `total`, `status` (default: `created_at`)
- `sortDirection` (string, optional): `ASC` or `DESC` (default: `DESC`)
- `page` (int, optional, default: 1)
- `limit` (int, optional, default: 20, max: 100)

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Pending orders retrieved successfully",
  "data": {
    "orders": [
      {
        "id": 101,
        "customer": {
          "id": 2,
          "email": "john@example.com",
          "fullName": "John Doe",
          "avatar": "http://localhost:8080/EssentialOilStore/assets/avatars/default-avatar.png",
          "role": "user",
          "status": "active"
        },
        "status": "pending",
        "total": 42.97,
        "shippingAddress": "123 Main Street",
        "shippingPhone": "0123456789",
        "shippingName": "John Doe",
        "notes": "Call before delivery",
        "createdAt": "2026-03-06T10:00:00-05:00",
        "updatedAt": "2026-03-06T10:00:00-05:00",
        "products": [],
        "currentDelivery": {}
      }
    ],
    "pagination": {
      "total": 1,
      "limit": 20,
      "offset": 0,
      "page": 1,
      "totalPages": 1
    }
  }
}
```

### Error Responses
#### 401 Unauthorized
```json
{ "status": 401, "message": "Authentication required" }
```

#### 403 Forbidden
```json
{ "status": 403, "message": "Delivery privileges required" }
```
