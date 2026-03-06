# API: Delivery Order Assignment History

## URL
`GET /api/delivery/orders/history`

## Description
Get assignment history of the logged-in delivery user.

This API is used for delivery panel history management (accepted/completed/cancelled assignments).

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `delivery`

## Query Parameters
- `assignmentStatus` (string, optional): `shipping`, `completed`, `cancelled`
- `orderStatus` (string, optional): `pending`, `shipping`, `completed`, `cancelled`
- `page` (int, optional, default: 1)
- `limit` (int, optional, default: 20, max: 100)

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Delivery order history retrieved successfully",
  "data": {
    "records": [
      {
        "order": {
          "id": 101,
          "status": "completed",
          "total": 42.97,
          "shippingAddress": "123 Main Street",
          "shippingPhone": "0123456789",
          "shippingName": "John Doe",
          "notes": "Call before delivery",
          "createdAt": "2026-03-06T10:00:00-05:00",
          "updatedAt": "2026-03-06T10:30:00-05:00"
        },
        "assignment": {
          "id": 55,
          "orderId": 101,
          "status": "completed",
          "note": "Order completed by delivery user",
          "assignedAt": "2026-03-06T10:10:00-05:00",
          "releasedAt": "2026-03-06T10:30:00-05:00"
        }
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
#### 400 Bad Request
```json
{ "status": 400, "message": "Invalid assignmentStatus. Must be shipping, completed, or cancelled" }
```

#### 401 Unauthorized
```json
{ "status": 401, "message": "Authentication required" }
```

#### 403 Forbidden
```json
{ "status": 403, "message": "Delivery privileges required" }
```
