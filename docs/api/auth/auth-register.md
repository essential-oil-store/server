# API: User Registration

## URL
`POST /api/auth/register`

## Description
Register a new user account.

## Request

### Headers
```
Content-Type: application/json
```

### Body
```json
{
  "email": "user@example.com",
  "password": "password123",
  "fullName": "John Doe"
}
```

### Request DTO
- `email` (string, required): User email address
- `password` (string, required): User password (minimum 6 characters)
- `fullName` (string, required): User full name

## Response

### Success Response (201 Created)
```json
{
  "status": 201,
  "message": "Registration successful",
  "data": {}
}
```

### Error Responses

#### 400 Bad Request - Validation Error
```json
{
  "status": 400,
  "message": "Email is required"
}
```

#### 409 Conflict - Email Already Exists
```json
{
  "status": 409,
  "message": "Email already exists"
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
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "user@example.com",
    "password": "password123",
    "fullName": "John Doe"
  }'
```
