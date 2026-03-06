# Order Detail API

## URL
`GET /api/orders/detail`

## Description
Retrieves detailed information about a specific order, including all order items with product details.

## Authentication
Required - Bearer token in Authorization header

## Query Parameters
- `id` (integer, required): Order ID

## Success Response
**Status Code:** `200 OK`

```json
{
  "status": 200,
  "message": "Order retrieved successfully",
  "data": {
    "order": {
      "id": 1,
      "status": "confirmed",
      "total": 45.98,
      "shippingAddress": "123 Main Street, City, Country",
      "shippingPhone": "0123456789",
      "shippingName": "John Doe",
      "notes": "Please deliver in the morning",
      "createdAt": "2024-01-15T10:30:00Z",
      "updatedAt": "2024-01-15T10:30:00Z"
    },
    "items": [
      {
        "id": 1,
        "product": {
          "id": 1,
          "name": "Lavender Essential Oil - 10ml",
          "description": "Pure lavender essential oil, 10ml bottle",
          "price": 15.99,
          "image": "https://example.com/image.jpg",
          "category": {
            "id": 4,
            "name": "Lavender",
            "description": "Lavender essential oil",
            "image": "https://example.com/category.jpg",
            "parentId": 1,
            "status": "active"
          },
          "status": "active",
          "stock": 100
        },
        "quantity": 2,
        "price": 15.99,
        "createdAt": "2024-01-15T10:30:00Z",
        "updatedAt": "2024-01-15T10:30:00Z"
      },
      {
        "id": 2,
        "product": {
          "id": 3,
          "name": "Eucalyptus Essential Oil - 10ml",
          "description": "Pure eucalyptus essential oil, 10ml bottle",
          "price": 12.99,
          "image": "https://example.com/image.jpg",
          "category": {
            "id": 5,
            "name": "Eucalyptus",
            "description": "Eucalyptus essential oil",
            "image": "https://example.com/category.jpg",
            "parentId": 1,
            "status": "active"
          },
          "status": "active",
          "stock": 80
        },
        "quantity": 1,
        "price": 12.99,
        "createdAt": "2024-01-15T10:30:00Z",
        "updatedAt": "2024-01-15T10:30:00Z"
      }
    ]
  }
}
```

## Error Responses

### 400 Bad Request - Validation Error
```json
{
  "status": 400,
  "message": "Order ID is required",
  "data": null
}
```

### 404 Not Found - Business Error
```json
{
  "status": 404,
  "message": "Order not found",
  "data": null
}
```

```json
{
  "status": 404,
  "message": "Order does not belong to user",
  "data": null
}
```

### 401 Unauthorized
```json
{
  "status": 401,
  "message": "Authentication required",
  "data": null
}
```

### 500 Internal Server Error
```json
{
  "status": 500,
  "message": "An unexpected error occurred",
  "data": null
}
```

## Examples

### cURL
```bash
curl --request GET \
  --url 'http://localhost:8080/EssentialOilStore/api/orders/detail?id=1' \
  --header 'Authorization: Bearer YOUR_ACCESS_TOKEN'
```

### JavaScript (Fetch)
```javascript
const response = await fetch('http://localhost:8080/EssentialOilStore/api/orders/detail?id=1', {
  method: 'GET',
  headers: {
    'Authorization': 'Bearer YOUR_ACCESS_TOKEN'
  }
});

const data = await response.json();
console.log(data);
```
