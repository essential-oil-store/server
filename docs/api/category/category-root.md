# API: Category Root (Parent Categories)

## URL
`GET /api/categories/root`

## Description
Get list of root categories (categories without parent).

## Request

### Method
`GET`

### Query Parameters
No parameters required.

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Root categories retrieved successfully",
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
        "name": "Diffusers",
        "description": "Aromatherapy diffusers",
        "image": "https://example.com/diffusers.jpg",
        "parentId": null,
        "status": "active"
      }
    ]
  }
}
```

### Error Responses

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
curl -X GET "http://localhost:8080/api/categories/root"
```

### JavaScript
```javascript
fetch('http://localhost:8080/api/categories/root')
  .then(response => response.json())
  .then(data => console.log(data));
```
