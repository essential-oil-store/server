# API: Category Detail

## URL
`GET /api/categories/detail`

## Description
Get detailed information of a single category by ID.

## Request

### Method
`GET`

### Query Parameters
- `id` (integer, required): Category ID

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Category retrieved successfully",
  "data": {
    "id": 1,
    "name": "Essential Oils",
    "description": "Pure essential oils extracted from organic plants",
    "image": "https://example.com/oils.jpg",
    "parentId": null,
    "status": "active"
  }
}
```

### Error Responses

#### 400 Bad Request - Validation Error
```json
{
  "status": 400,
  "message": "Category ID is required"
}
```

#### 404 Not Found - Category Not Found
```json
{
  "status": 404,
  "message": "Category not found"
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
curl -X GET "http://localhost:8080/api/categories/detail?id=1"
```

### JavaScript
```javascript
fetch('http://localhost:8080/api/categories/detail?id=1')
  .then(response => response.json())
  .then(data => console.log(data));
```
