# API: Admin Update User

## URL
`POST /api/admin/users/update`

## Description
Update user information as admin.
If you need new avatar image, upload file first via `POST /api/admin/users/upload-avatar`, then send returned avatar path in JSON.

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `admin`

## Request Body (JSON)
```json
{
  "userId": 99,
  "email": "new-email@example.com",
  "password": "newpassword123",
  "fullName": "Updated Name",
  "avatar": "/uploads/avatars/admin_user_99_1739700000000.jpg",
  "role": "admin",
  "status": "active"
}
```

## Field Rules
- `userId` (int, required)
- `email` (string, optional)
- `password` (string, optional, min 6 chars)
- `fullName` (string, optional)
- `avatar` (string, optional): value from upload API
- `role` (string, optional): `user`, `admin`
- `status` (string, optional): `active`, `inactive`
- Must provide at least one updatable field (`email/password/fullName/avatar/role/status`)

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Admin user updated successfully",
  "data": {
    "user": {
      "id": 99,
      "email": "new-email@example.com",
      "fullName": "Updated Name",
      "avatar": "http://localhost:8080/EssentialOilStore/uploads/avatars/admin_user_99_1739700000000.jpg",
      "role": "admin",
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
  "message": "At least one field must be provided to update"
}
```

#### 404 Not Found
```json
{
  "status": 404,
  "message": "User not found"
}
```

#### 409 Conflict
```json
{
  "status": 409,
  "message": "Email already exists"
}
```
