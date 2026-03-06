# API: Refresh Access Token

## URL
`POST /api/auth/refresh`

## Description
Refresh access token using refresh token.

## Request

### Headers
```
Content-Type: application/json
```

### Body
```json
{
  "refreshToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

### Request DTO
- `refreshToken` (string, required): Refresh token

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Access token refreshed successfully",
  "data": {
    "accessToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
  }
}
```

### Error Responses

#### 400 Bad Request - Validation Error
```json
{
  "status": 400,
  "message": "Refresh token is required"
}
```

#### 401 Unauthorized - Invalid Token
```json
{
  "status": 401,
  "message": "Invalid or expired refresh token"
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
curl -X POST http://localhost:8080/api/auth/refresh \
  -H "Content-Type: application/json" \
  -d '{
    "refreshToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
  }'
```
