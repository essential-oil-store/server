# API: Website Setting Update

## URL
`POST /api/admin/website-settings/update`

## Description
Update a website setting by `name` (admin only).

## Request

### Method
`POST`

### Headers
- `Content-Type: application/json`

### Request Body
```json
{
  "name": "brand.title",
  "value": "Updated Essential Oil Store"
}
```

### Request Body Parameters
- `name` (string, required): setting key to update
- `value` (string, required): new setting value

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Admin website setting updated successfully",
  "data": {
    "id": 1,
    "name": "brand.title",
    "value": "Updated Essential Oil Store"
  }
}
```

### Error Responses

#### 400 Bad Request - Validation Error
```json
{
  "status": 400,
  "message": "name is required"
}
```

#### 404 Not Found
```json
{
  "status": 404,
  "message": "Website setting not found"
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

**Example**
```bash
curl -X POST "http://localhost:8080/api/admin/website-settings/update" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "brand.title",
    "value": "Updated Essential Oil Store"
  }'
```

### JavaScript

**Example**
```javascript
fetch('http://localhost:8080/api/admin/website-settings/update', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json'
  },
  body: JSON.stringify({
    name: 'brand.title',
    value: 'Updated Essential Oil Store'
  })
})
  .then(response => response.json())
  .then(data => {
    console.log('Updated setting:', data.data);
  });
```
