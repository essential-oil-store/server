# API: Category List

## URL
`GET /api/categories`

## Description
Get list of categories with optional filters.

## Request

### Method
`GET`

### Query Parameters
- `parentId` (integer, optional): Filter by parent category ID
- `root` (boolean, optional): Get only root categories (categories without parent)
- `active` (boolean, optional): Get only active categories

**Note**: If no filters are provided, returns all categories.

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Categories retrieved successfully",
  "data": {
    "categories": [
      {
        "id": 1,
        "name": "Essential Oils",
        "description": "Pure essential oils",
        "image": "https://example.com/oils.jpg",
        "parentId": null,
        "status": "active"
      },
      {
        "id": 2,
        "name": "Lavender",
        "description": "Lavender essential oil",
        "image": "https://example.com/lavender.jpg",
        "parentId": 1,
        "status": "active"
      }
    ]
  }
}
```

### Error Responses

#### 400 Bad Request - Validation Error
```json
{
  "status": 400,
  "message": "Invalid parentId parameter"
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
curl -X GET "http://localhost:8080/api/categories?active=true"
```

### JavaScript
```javascript
fetch('http://localhost:8080/api/categories?active=true')
  .then(response => response.json())
  .then(data => console.log(data));
```
