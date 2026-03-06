# API: Website Setting Create

## URL
`POST /api/admin/website-settings/create`

## Description
Create a new website setting (admin only).

## Request

### Method
`POST`

### Headers
- `Content-Type: application/json`

### Request Body
```json
{
  "name": "brand.title",
  "value": "Essential Oil Store"
}
```

### Request Body Parameters
- `name` (string, required): Setting name (must be unique)
- `value` (string, required): Setting value (can be long text, supports Markdown)

## Response

### Success Response (201 Created)
```json
{
  "status": 201,
  "message": "Admin website setting created successfully",
  "data": {
    "id": 1,
    "name": "brand.title",
    "value": "Essential Oil Store"
  }
}
```

### Error Responses

#### 400 Bad Request - Validation Error
```json
{
  "status": 400,
  "message": "Invalid request data: name is required"
}
```

#### 409 Conflict - Duplicate Name
```json
{
  "status": 409,
  "message": "Website setting with name 'brand.title' already exists"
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
curl -X POST "http://localhost:8080/api/admin/website-settings/create" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "brand.title",
    "value": "Essential Oil Store"
  }'
```

### JavaScript
```javascript
fetch('http://localhost:8080/api/admin/website-settings/create', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json'
  },
  body: JSON.stringify({
    name: 'brand.title',
    value: 'Essential Oil Store'
  })
})
  .then(response => response.json())
  .then(data => {
    console.log('Created setting:', data.data);
  });
```
