# API: Update Cart Item

## URL
`POST /api/cart/update`

## Description
Update the quantity of a cart item. Requires authentication.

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
  "cartItemId": 1,
  "quantity": 3
}
```

### Request Fields
- `cartItemId` (integer, required): ID of the cart item to update
- `quantity` (integer, required): New quantity (must be > 0)

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Cart item updated successfully",
  "data": {
    "id": 1,
    "product": {
      "id": 1,
      "name": "Lavender Essential Oil - 10ml",
      "shortDescription": "Pure lavender essential oil, 10ml bottle",
      "description": "## Lavender Essential Oil - 10ml\\n\\nPure lavender essential oil, 10ml bottle. Perfect for diffusers and topical use (diluted).",
      "price": 15.99,
      "image": "https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Fwallpapercave.com%2Fwp%2Fwp5395973.jpg&f=1&nofb=1&ipt=d3ae7bdf9dce1f2ad9877b27001188a9dcdbead30c7a0a57d758dbee3bcb4513",
      "category": {
        "id": 4,
        "name": "Lavender",
        "description": "Lavender essential oil",
        "image": "https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Fwallpapercave.com%2Fwp%2Fwp5395973.jpg&f=1&nofb=1&ipt=d3ae7bdf9dce1f2ad9877b27001188a9dcdbead30c7a0a57d758dbee3bcb4513",
        "parentId": 1,
        "status": "active"
      },
      "status": "active",
      "stock": 100
    },
    "quantity": 3
  }
}
```

### Error Responses

#### 400 Bad Request - Validation Error
```json
{
  "status": 400,
  "message": "Invalid request data"
}
```

#### 400 Bad Request - Business Error
```json
{
  "status": 400,
  "message": "Cart item not found"
}
```

```json
{
  "status": 400,
  "message": "Cart item does not belong to user"
}
```

```json
{
  "status": 400,
  "message": "Insufficient stock available"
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
  "message": "Failed to update cart item"
}
```

## Example

### cURL
```bash
curl -X POST "http://localhost:8080/api/cart/update" \
  -H "Authorization: Bearer {accessToken}" \
  -H "Content-Type: application/json" \
  -d '{
    "cartItemId": 1,
    "quantity": 3
  }'
```

### JavaScript
```javascript
fetch('http://localhost:8080/api/cart/update', {
  method: 'POST',
  headers: {
    'Authorization': 'Bearer ' + accessToken,
    'Content-Type': 'application/json'
  },
  body: JSON.stringify({
    cartItemId: 1,
    quantity: 3
  })
})
  .then(response => response.json())
  .then(data => console.log(data));
```
