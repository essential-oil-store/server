# API: Remove from Cart

## URL
`POST /api/cart/remove`

## Description
Remove an item from the user's shopping cart. Requires authentication.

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
  "cartItemId": 1
}
```

### Request Fields
- `cartItemId` (integer, required): ID of the cart item to remove

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Item removed from cart successfully",
  "data": null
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
  "message": "Failed to remove cart item"
}
```

## Example

### cURL
```bash
curl -X POST "http://localhost:8080/api/cart/remove" \
  -H "Authorization: Bearer {accessToken}" \
  -H "Content-Type: application/json" \
  -d '{
    "cartItemId": 1
  }'
```

### JavaScript
```javascript
fetch('http://localhost:8080/api/cart/remove', {
  method: 'POST',
  headers: {
    'Authorization': 'Bearer ' + accessToken,
    'Content-Type': 'application/json'
  },
  body: JSON.stringify({
    cartItemId: 1
  })
})
  .then(response => response.json())
  .then(data => console.log(data));
```
