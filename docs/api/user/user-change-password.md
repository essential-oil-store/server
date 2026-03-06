# API: Change Password

## URL
`POST /api/user/change-password`

## Description
Change current user's password.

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
  "currentPassword": "old_password",
  "newPassword": "new_password_123"
}
```

### Request Body Parameters
- `currentPassword` (string, required)
- `newPassword` (string, required): Minimum 6 characters. Must be different from `currentPassword`

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Password changed successfully",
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
  "message": "Current password is incorrect"
}
```

#### 400 Bad Request - Same Password
```json
{
  "status": 400,
  "message": "New password must be different from current password"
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
curl -X POST "http://localhost:8080/api/user/change-password" \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer {accessToken}" \
  -d '{
    "currentPassword": "old_password",
    "newPassword": "new_password_123"
  }'
```
