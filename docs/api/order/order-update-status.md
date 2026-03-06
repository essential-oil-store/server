# API: Update Order Status

## URL
`POST /api/orders/update-status`

## Description
Update the status of an order. Users can:
- Cancel a pending order (changes status to "cancelled")
- Mark a shipping order as completed (changes status to "completed")

Requires authentication and the order must belong to the authenticated user.

## Request

### Method
`POST`

### Headers
```
Authorization: Bearer {accessToken}
Content-Type: application/json
```

### Request Body
```json
{
  "orderId": 1,
  "action": "cancel"
}
```

or

```json
{
  "orderId": 1,
  "action": "deliver"
}
```

### Request Fields
- `orderId` (integer, required): ID of the order to update
- `action` (string, required): Action to perform. Must be either:
  - `"cancel"`: Cancel a pending order (changes status to "cancelled")
  - `"deliver"`: Mark a shipping order as completed (changes status to "completed")

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Order status updated successfully",
  "data": {
    "order": {
      "id": 1,
      "status": "cancelled",
      "total": 42.97,
      "shippingAddress": "123 Main Street, City, Country",
      "shippingPhone": "0123456789",
      "shippingName": "John Doe",
      "notes": "Please deliver in the morning",
      "createdAt": "2024-01-15T10:30:00Z",
      "updatedAt": "2024-01-15T11:00:00Z"
    }
  }
}
```

### Error Responses

#### 400 Bad Request - Validation Error
```json
{
  "status": 400,
  "message": "Order ID is required and must be greater than 0"
}
```

```json
{
  "status": 400,
  "message": "Action must be either 'cancel' or 'deliver'"
}
```

#### 400 Bad Request - Business Error
```json
{
  "status": 400,
  "message": "Order not found"
}
```

```json
{
  "status": 400,
  "message": "Only pending orders can be cancelled"
}
```

```json
{
  "status": 400,
  "message": "Only shipping orders can be marked as completed"
}
```

#### 401 Unauthorized - Authentication Required
```json
{
  "status": 401,
  "message": "Authentication required"
}
```

#### 500 Internal Server Error
```json
{
  "status": 500,
  "message": "An unexpected error occurred"
}
```

## Example

### Cancel a Pending Order (cURL)
```bash
curl -X POST "http://localhost:8080/api/orders/update-status" \
  -H "Authorization: Bearer {accessToken}" \
  -H "Content-Type: application/json" \
  -d '{
    "orderId": 1,
    "action": "cancel"
  }'
```

### Mark Order as Delivered (cURL)
```bash
curl -X POST "http://localhost:8080/api/orders/update-status" \
  -H "Authorization: Bearer {accessToken}" \
  -H "Content-Type: application/json" \
  -d '{
    "orderId": 1,
    "action": "deliver"
  }'
```

### JavaScript - Cancel Order
```javascript
fetch('http://localhost:8080/api/orders/update-status', {
  method: 'POST',
  headers: {
    'Authorization': 'Bearer ' + accessToken,
    'Content-Type': 'application/json'
  },
  body: JSON.stringify({
    orderId: 1,
    action: 'cancel'
  })
})
  .then(response => response.json())
  .then(data => console.log(data));
```

### JavaScript - Mark as Delivered
```javascript
fetch('http://localhost:8080/api/orders/update-status', {
  method: 'POST',
  headers: {
    'Authorization': 'Bearer ' + accessToken,
    'Content-Type': 'application/json'
  },
  body: JSON.stringify({
    orderId: 1,
    action: 'deliver'
  })
})
  .then(response => response.json())
  .then(data => console.log(data));
```

## Business Rules

1. **Cancel Action**:
   - Only orders with status "pending" can be cancelled
   - Cancelling an order changes its status to "cancelled"
   - Users can only cancel their own orders

2. **Deliver Action**:
   - Only orders with status "shipping" can be marked as completed
   - Marking as completed changes the status to "completed"
   - Users can only mark their own orders as completed

3. **Order Ownership**:
   - Users can only update orders that belong to them
   - Attempting to update another user's order will result in "Order not found" error
