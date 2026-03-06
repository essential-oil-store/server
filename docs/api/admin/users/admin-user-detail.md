# API: Admin User Detail

## URL
`GET /api/admin/users/detail`

## Description
Get detail of a user by id.

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `admin`

## Query Parameters
- `id` (int, required)

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Admin user retrieved successfully",
  "data": {
    "user": {
      "id": 11,
      "email": "alice@example.com",
      "fullName": "Alice",
      "avatar": "",
      "role": "user",
      "status": "active"
    }
  }
}
```

### Error Responses
#### 400 Bad Request
```json
{
  "status": 400,
  "message": "id is required and must be greater than 0"
}
```

#### 404 Not Found
```json
{
  "status": 404,
  "message": "User not found"
}
```
