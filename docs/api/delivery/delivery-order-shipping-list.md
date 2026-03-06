# API: Delivery Shipping Order List

## URL
`GET /api/delivery/orders/shipping`

## Description
List orders currently in `shipping` and assigned to the logged-in delivery user.

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `delivery`

## Query Parameters
- `page` (int, optional, default: 1)
- `limit` (int, optional, default: 20, max: 100)

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Shipping orders retrieved successfully",
  "data": {
    "orders": [
      {
        "id": 101,
        "status": "shipping",
        "currentDelivery": {
          "id": 55,
          "orderId": 101,
          "deliveryUser": {
            "id": 10,
            "email": "delivery@essentialoils.vn",
            "fullName": "Default Delivery",
            "avatar": "http://localhost:8080/EssentialOilStore/assets/avatars/default-avatar.png",
            "role": "delivery",
            "status": "active"
          },
          "status": "shipping",
          "note": "Order received by delivery user",
          "assignedAt": "2026-03-06T10:10:00-05:00",
          "releasedAt": null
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
#### 401 Unauthorized
```json
{ "status": 401, "message": "Authentication required" }
```

#### 403 Forbidden
```json
{ "status": 403, "message": "Delivery privileges required" }
```
