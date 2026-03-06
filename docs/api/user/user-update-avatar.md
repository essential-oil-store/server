# API: Update User Avatar

## URL
`POST /api/user/update-avatar`

## Description
Upload and update current user's avatar.

## Authentication
Required (JWT Bearer token).

## Request

### Method
`POST`

### Content-Type
`multipart/form-data`

### Form Data
- `avatar` (file, required): Image file (png/jpg/jpeg/webp/gif). Max size: 5MB

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "User avatar updated successfully",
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
  "message": "Avatar file is required (form-data key: avatar)"
}
```

#### 400 Bad Request - Invalid File Type
```json
{
  "status": 400,
  "message": "Avatar must be an image"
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
curl -X POST "http://localhost:8080/api/user/update-avatar" \
  -H "Authorization: Bearer {accessToken}" \
  -F "avatar=@/path/to/avatar.png"
```
