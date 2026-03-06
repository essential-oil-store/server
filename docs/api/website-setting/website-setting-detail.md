# API: Website Setting Detail

## URL
`GET /api/website-settings/detail`

## Description
Get a specific website setting by ID or name.

## Request

### Method
`GET`

### Query Parameters
- `id` (integer, optional): Website setting ID
- `name` (string, optional): Website setting name

**Note**: Either `id` or `name` must be provided.

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Website setting retrieved successfully",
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
  "message": "Either id or name must be provided"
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

**Example 1: Get by ID**
```bash
curl -X GET "http://localhost:8080/api/website-settings/detail?id=1"
```

**Example 2: Get by name**
```bash
curl -X GET "http://localhost:8080/api/website-settings/detail?name=brand.title"
```

### JavaScript

**Example 1: Get by ID**
```javascript
fetch('http://localhost:8080/api/website-settings/detail?id=1')
  .then(response => response.json())
  .then(data => console.log('Setting:', data.data));
```

**Example 2: Get by name**
```javascript
fetch('http://localhost:8080/api/website-settings/detail?name=brand.title')
  .then(response => response.json())
  .then(data => console.log('Setting:', data.data));
```
