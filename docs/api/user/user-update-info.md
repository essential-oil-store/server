# API: Update User Basic Info

## URL
`POST /api/user/update-info`

## Description
Update current user's basic information (e.g. full name).

## Authentication
Required (JWT Bearer token).

## Request

### Method
`POST`

### Headers
- `Content-Type: application/json`
- `Authorization: Bearer {accessToken}`

### Request Body
```json
{
  "fullName": "John Doe"
}
```

### Request Body Parameters
- `fullName` (string, required): User full name

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "User information updated successfully",
  "data": {
    "id": 2,
    "email": "john@example.com",
    "fullName": "John Doe",
    "avatar": "/uploads/avatars/user_2_1700000000000.png",
    "role": "user",
    "status": "active"
  }
}
```

### Error Responses

#### 400 Bad Request
```json
{
  "status": 400,
  "message": "Full name is required"
}
```

#### 401 Unauthorized
```json
{
  "status": 401,
  "message": "Authentication required"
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
curl -X POST "http://localhost:8080/api/user/update-info" \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer {accessToken}" \
  -d '{
    "fullName": "John Doe"
  }'
```
