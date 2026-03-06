# API: Delivery Order Detail

## URL
`GET /api/delivery/orders/detail`

## Description
Get order detail for delivery panel, including products, current assignment, and delivery history.

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `delivery`

## Query Parameters
- `id` (int, required): order ID

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Deliver order detail retrieved successfully",
  "data": {
    "order": {
      "id": 101,
      "status": "shipping",
      "products": [],
      "currentDelivery": {
        "id": 55,
        "orderId": 101,
        "status": "shipping",
        "note": "Order received by delivery user",
        "assignedAt": "2026-03-06T10:10:00-05:00",
        "releasedAt": null
      }
    },
    "deliveryHistory": [
      {
        "id": 55,
        "orderId": 101,
        "status": "shipping",
        "note": "Order received by delivery user",
        "assignedAt": "2026-03-06T10:10:00-05:00",
        "releasedAt": null
      }
    ]
  }
}
```

### Error Responses
#### 400 Bad Request
```json
{ "status": 400, "message": "id is required and must be greater than 0" }
```

#### 404 Not Found
```json
{ "status": 404, "message": "Order not found" }
```
