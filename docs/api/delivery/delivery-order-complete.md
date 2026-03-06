# API: Delivery Complete Order

## URL
`POST /api/delivery/orders/complete`

## Description
Complete a shipping order assigned to the logged-in delivery user.

When successful:
- Close active assignment as `completed`
- Synchronize `orders.status = completed` in application service transaction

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
  "message": "Order completed successfully",
  "data": {
    "order": {
      "id": 101,
      "status": "completed"
    }
  }
}
```

### Error Responses
#### 400 Bad Request
```json
{ "status": 400, "message": "Only shipping orders can be completed" }
```

#### 400 Bad Request
```json
{ "status": 400, "message": "You are not assigned to this order" }
```
