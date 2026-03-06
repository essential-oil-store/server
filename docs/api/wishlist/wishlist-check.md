# API: Check Wishlist Item

## URL
`GET /api/wishlist/check`

## Description
Check if a product exists in the user's wishlist. Requires authentication.

## Request

### Method
`GET`

### Headers
```
Authorization: Bearer {accessToken}
```

### Query Parameters
- `productId` (integer, required): Product ID to check

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Wishlist check completed successfully",
  "data": {
    "exists": true
  }
}
```

**Response Fields:**
- `exists` (boolean): `true` if product exists in wishlist, `false` otherwise

### Error Responses

#### 400 Bad Request - Invalid Product ID
```json
{
  "status": 400,
  "message": "Product ID is required and must be positive"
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
curl -X GET "http://localhost:8080/api/wishlist/check?productId=1" \
  -H "Authorization: Bearer {accessToken}"
```

### JavaScript
```javascript
fetch('http://localhost:8080/api/wishlist/check?productId=1', {
  method: 'GET',
  headers: {
    'Authorization': 'Bearer ' + accessToken
  }
})
  .then(response => response.json())
  .then(data => console.log(data));
```
