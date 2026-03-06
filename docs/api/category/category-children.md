# API: Category Children (Subcategories)

## URL
`GET /api/categories/children`

## Description
Get list of child categories (subcategories) by parent category ID.

## Request

### Method
`GET`

### Query Parameters
- `parentId` (integer, required): Parent category ID

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Children categories retrieved successfully",
  "data": {
    "categories": [
      {
        "id": 2,
        "name": "Lavender",
        "description": "Lavender essential oil",
        "image": "https://example.com/lavender.jpg",
        "parentId": 1,
        "status": "active"
      },
      {
        "id": 3,
        "name": "Eucalyptus",
        "description": "Eucalyptus essential oil",
        "image": "https://example.com/eucalyptus.jpg",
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
  "message": "Parent ID is required"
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
curl -X GET "http://localhost:8080/api/categories/children?parentId=1"
```

### JavaScript
```javascript
fetch('http://localhost:8080/api/categories/children?parentId=1')
  .then(response => response.json())
  .then(data => console.log(data));
```
