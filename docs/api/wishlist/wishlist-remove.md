# API: Remove from Wishlist

## URL
`POST /api/wishlist/remove`

## Description
Remove an item from the user's wishlist. Requires authentication.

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
  "productId": 1
}
```

### Request Fields
- `productId` (integer, required): ID of the product to remove from wishlist

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Item removed from wishlist successfully",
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
  "message": "Wishlist item not found"
}
```

```json
{
  "status": 400,
  "message": "Wishlist item does not belong to user"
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
  "message": "Failed to remove item from wishlist"
}
```

## Example

### cURL
```bash
curl -X POST "http://localhost:8080/api/wishlist/remove" \
  -H "Authorization: Bearer {accessToken}" \
  -H "Content-Type: application/json" \
  -d '{
    "productId": 1
  }'
```

### JavaScript
```javascript
fetch('http://localhost:8080/api/wishlist/remove', {
  method: 'POST',
  headers: {
    'Authorization': 'Bearer ' + accessToken,
    'Content-Type': 'application/json'
  },
  body: JSON.stringify({
    productId: 1
  })
})
  .then(response => response.json())
  .then(data => console.log(data));
```
