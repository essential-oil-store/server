# API: Product Detail

## URL
`GET /api/products/detail`

## Description
Get detailed information of a single product by ID.

## Request

### Method
`GET`

### Query Parameters
- `id` (integer, required): Product ID

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Product retrieved successfully",
  "data": {
    "product": {
      "id": 1,
      "name": "Lavender Essential Oil",
      "shortDescription": "Pure lavender essential oil, perfect for relaxation and stress relief.",
      "description": "## Lavender Essential Oil\\n\\n- 100% pure essential oil\\n- Sourced from organic lavender flowers\\n- Ideal for relaxation, stress relief, and better sleep.\\n\\n### Usage\\n\\nAdd a few drops to your diffuser or dilute with carrier oil before applying to skin.",
      "price": 29.99,
      "image": "https://example.com/lavender.jpg",
      "category": {
        "id": 1,
        "name": "Essential Oils",
        "description": "Pure essential oils",
        "image": "",
        "parentId": null,
        "status": "active"
      },
      "status": "active",
      "stock": 100,
      "soldCount": 150
    }
  }
}
```

### Error Responses

#### 400 Bad Request - Validation Error
```json
{
  "status": 400,
  "message": "Product ID is required"
}
```

#### 404 Not Found - Product Not Found
```json
{
  "status": 404,
  "message": "Product not found"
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
curl -X GET "http://localhost:8080/api/products/detail?id=1"
```

### JavaScript
```javascript
fetch('http://localhost:8080/api/products/detail?id=1')
  .then(response => response.json())
  .then(data => console.log(data));
```
