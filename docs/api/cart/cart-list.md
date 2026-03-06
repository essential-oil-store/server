# API: Cart List

## URL
`GET /api/cart`

## Description
Get list of items in the user's shopping cart. Requires authentication.

## Request

### Method
`GET`

### Headers
```
Authorization: Bearer {accessToken}
```

### Query Parameters
No parameters required.

### Response Fields
- `items` (array): List of cart items
- `count` (integer): Total number of items in cart
- `total` (decimal): Total price of all items in cart (sum of price × quantity for each item)

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Cart retrieved successfully",
  "data": {
    "items": [
      {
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
        "quantity": 2
      }
    ],
    "count": 1,
    "total": 31.98
  }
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
  "message": "Failed to retrieve cart"
}
```

## Example

### cURL
```bash
curl -X GET "http://localhost:8080/api/cart" \
  -H "Authorization: Bearer {accessToken}"
```

### JavaScript
```javascript
fetch('http://localhost:8080/api/cart', {
  method: 'GET',
  headers: {
    'Authorization': 'Bearer ' + accessToken
  }
})
  .then(response => response.json())
  .then(data => console.log(data));
```
