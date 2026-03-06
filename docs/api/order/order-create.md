# API: Create Order

## URL
`POST /api/orders/create`

## Description
Create a new order from the user's shopping cart. The cart will be cleared after successful order creation. Requires authentication.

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
  "shippingAddress": "123 Main Street, City, Country",
  "shippingPhone": "0123456789",
  "shippingName": "John Doe",
  "notes": "Please deliver in the morning"
}
```

### Request Fields
- `shippingAddress` (string, required): Shipping address
- `shippingPhone` (string, required): Shipping phone number
- `shippingName` (string, required): Recipient name
- `notes` (string, optional): Additional notes for the order

## Response

### Success Response (201 Created)
```json
{
  "status": 201,
  "message": "Order created successfully",
  "data": {
    "order": {
      "id": 1,
      "status": "pending",
      "total": 42.97,
      "shippingAddress": "123 Main Street, City, Country",
      "shippingPhone": "0123456789",
      "shippingName": "John Doe",
      "notes": "Please deliver in the morning",
      "createdAt": "2024-01-15T10:30:00Z",
      "updatedAt": "2024-01-15T10:30:00Z"
    }
  }
}
```

### Error Responses

#### 400 Bad Request - Validation Error
```json
{
  "status": 400,
  "message": "Shipping address is required"
}
```

#### 400 Bad Request - Business Error
```json
{
  "status": 400,
  "message": "Cart is empty"
}
```

```json
{
  "status": 400,
  "message": "Insufficient stock for product Lavender Essential Oil - 10ml"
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

### cURL
```bash
curl -X POST "http://localhost:8080/api/orders/create" \
  -H "Authorization: Bearer {accessToken}" \
  -H "Content-Type: application/json" \
  -d '{
    "shippingAddress": "123 Main Street, City, Country",
    "shippingPhone": "0123456789",
    "shippingName": "John Doe",
    "notes": "Please deliver in the morning"
  }'
```

### JavaScript
```javascript
fetch('http://localhost:8080/api/orders/create', {
  method: 'POST',
  headers: {
    'Authorization': 'Bearer ' + accessToken,
    'Content-Type': 'application/json'
  },
  body: JSON.stringify({
    shippingAddress: '123 Main Street, City, Country',
    shippingPhone: '0123456789',
    shippingName: 'John Doe',
    notes: 'Please deliver in the morning'
  })
})
  .then(response => response.json())
  .then(data => console.log(data));
```
