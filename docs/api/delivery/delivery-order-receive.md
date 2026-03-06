# API: Delivery Receive Order

## URL
`POST /api/delivery/orders/receive`

## Description
Receive a pending order.

When successful:
- Create active delivery assignment (`order_deliveries.status = shipping`, `released_at = null`)
- Synchronize `orders.status = shipping` in application service transaction

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `delivery`

## Request Body
```json
{
  "orderId": 101
}
```

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Order received successfully",
  "data": {
    "order": {
      "id": 101,
      "status": "shipping"
    }
  }
}
```

### Error Responses
#### 400 Bad Request
```json
{ "status": 400, "message": "Only pending orders can be received" }
```

#### 400 Bad Request
```json
{ "status": 400, "message": "Order is already assigned to another delivery user" }
```
