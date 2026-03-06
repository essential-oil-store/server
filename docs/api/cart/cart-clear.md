# API: Clear Cart

## URL
`POST /api/cart/clear`

## Description
Remove all items from the user's shopping cart. Requires authentication.

## Request

### Method
`POST`

### Headers
```
Authorization: Bearer {accessToken}
```

### Request Body
No body required.

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Cart cleared successfully",
  "data": null
}
```

### Error Responses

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
  "message": "Failed to clear cart"
}
```

## Example

### cURL
```bash
curl -X POST "http://localhost:8080/api/cart/clear" \
  -H "Authorization: Bearer {accessToken}"
```

### JavaScript
```javascript
fetch('http://localhost:8080/api/cart/clear', {
  method: 'POST',
  headers: {
    'Authorization': 'Bearer ' + accessToken
  }
})
  .then(response => response.json())
  .then(data => console.log(data));
```
