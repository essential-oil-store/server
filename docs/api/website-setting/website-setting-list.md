# API: Website Setting List

## URL
`GET /api/website-settings`

## Description
Get list of all website settings.
Result is ordered by `created_at ASC` (then `id ASC`).

## Request

### Method
`GET`

### Query Parameters
None

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Website settings retrieved successfully",
  "data": {
    "settings": [
      {
        "id": 1,
        "name": "brand.title",
        "value": "Essential Oil Store"
      },
      {
        "id": 2,
        "name": "brand.description",
        "value": "Your trusted source for premium essential oils and natural wellness products"
      },
      {
        "id": 3,
        "name": "support.phone",
        "value": "0123456789"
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
curl -X GET "http://localhost:8080/api/website-settings"
```

### JavaScript
```javascript
fetch('http://localhost:8080/api/website-settings')
  .then(response => response.json())
  .then(data => {
    console.log('Website settings:', data.data.settings);
    data.data.settings.forEach(setting => {
      console.log(`${setting.name}: ${setting.value}`);
    });
  });
```
