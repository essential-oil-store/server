# API: Delivery Cancel Shipping

## URL
`POST /api/delivery/orders/cancel`

## Description
Cancel current shipping assignment and return order to pending.

When successful:
- Close active assignment as `cancelled`
- Synchronize `orders.status = pending` in application service transaction
- Another delivery user can receive the order again

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `delivery`

## Request Body
```json
{
  "orderId": 101,
  "note": "Vehicle issue"
}
```

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Order cancelled to pending successfully",
  "data": {
    "order": {
      "id": 101,
      "status": "pending"
    }
  }
}
```

### Error Responses
#### 400 Bad Request
```json
{ "status": 400, "message": "Only shipping orders can be cancelled back to pending" }
```

#### 400 Bad Request
```json
{ "status": 400, "message": "You are not assigned to this order" }
```
