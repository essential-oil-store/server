# API: Website Setting Delete

## URL
`POST /api/admin/website-settings/delete`

## Description
Delete a website setting by ID or name (admin only).

## Request

### Method
`POST`

### Query Parameters
- `id` (integer, optional): Website setting ID to delete
- `name` (string, optional): Website setting name to delete

**Note**: Either `id` or `name` must be provided.

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Admin website setting deleted successfully",
  "data": null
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

**Example 1: Delete by ID**
```bash
curl -X POST "http://localhost:8080/api/admin/website-settings/delete?id=1"
```

**Example 2: Delete by name**
```bash
curl -X POST "http://localhost:8080/api/admin/website-settings/delete?name=brand.title"
```

### JavaScript

**Example 1: Delete by ID**
```javascript
fetch('http://localhost:8080/api/admin/website-settings/delete?id=1', {
  method: 'POST'
})
  .then(response => response.json())
  .then(data => {
    console.log('Delete result:', data.message);
  });
```

**Example 2: Delete by name**
```javascript
fetch('http://localhost:8080/api/admin/website-settings/delete?name=brand.title', {
  method: 'POST'
})
  .then(response => response.json())
  .then(data => {
    console.log('Delete result:', data.message);
  });
```
