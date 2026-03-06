# API: Get Current User

## URL
`GET /api/auth/me`

## Description
Get current authenticated user information. Requires authentication token.

## Request

### Headers
```
Authorization: Bearer {accessToken}
```

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "User information retrieved successfully",
  "data": {
    "user": {
      "id": 1,
      "email": "user@example.com",
      "fullName": "John Doe",
      "role": "user",
      "status": "active",
      "avatar": ""
    }
  }
}
```

### Error Responses

#### 401 Unauthorized - Authentication Required
```json
{
  "status": 401,
  "message": "Authentication required"
}
```

#### 401 Unauthorized - Invalid Token
```json
{
  "status": 401,
  "message": "Invalid or expired access token"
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
curl -X GET http://localhost:8080/api/auth/me \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
```
