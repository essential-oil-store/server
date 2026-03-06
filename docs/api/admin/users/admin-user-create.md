# API: Admin Create User

## URL
`POST /api/admin/users/create`

## Description
Create a new user as admin.
If you need avatar image, upload file first via `POST /api/admin/users/upload-avatar`, then send returned avatar path in JSON.

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `admin`

## Request Body (JSON)
```json
{
  "email": "newuser@example.com",
  "password": "123456",
  "fullName": "New User",
  "avatar": "/uploads/avatars/admin_user_99_1739700000000.jpg",
  "role": "user",
  "status": "active"
}
```

## Field Rules
- `email` (string, required)
- `password` (string, required, min 6 chars)
- `fullName` (string, required)
- `avatar` (string, optional): value from upload API
- `role` (string, optional, default `user`): `user`, `admin`
- `status` (string, optional, default `active`): `active`, `inactive`

## Response

### Success Response (201 Created)
```json
{
  "status": 201,
  "message": "Admin user created successfully",
  "data": {
    "user": {
      "id": 99,
      "email": "newuser@example.com",
      "fullName": "New User",
      "avatar": "http://localhost:8080/EssentialOilStore/uploads/avatars/admin_user_99_1739700000000.jpg",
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
  "message": "password must be at least 6 characters"
}
```

#### 409 Conflict
```json
{
  "status": 409,
  "message": "Email already exists"
}
```
