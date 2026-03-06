# API: Admin User List

## URL
`GET /api/admin/users`

## Description
Get users with filters, sorting, and pagination.

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `admin`

## Query Parameters
- `role` (string, optional): `user`, `admin`
- `status` (string, optional): `active`, `inactive`
- `createdFrom` (string, optional): ISO-8601 datetime
- `createdTo` (string, optional): ISO-8601 datetime
- `keyword` (string, optional): search in email/full name
- `orderBy` (string, optional): `id`, `email`, `full_name`, `role`, `status`, `created_at`, `updated_at` (default: `created_at`)
- `sortDirection` (string, optional): `ASC` or `DESC` (default: `DESC`)
- `page` (int, optional, default: 1)
- `limit` (int, optional, default: 20, max: 100)

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Admin users retrieved successfully",
  "data": {
    "users": [
      {
        "id": 10,
        "email": "admin@example.com",
        "fullName": "System Admin",
        "avatar": "http://localhost:8080/EssentialOilStore/assets/avatar/admin.png",
        "role": "admin",
        "status": "active"
      }
    ],
    "pagination": {
      "total": 35,
      "limit": 20,
      "offset": 0,
      "page": 1,
      "totalPages": 2
    }
  }
}
```

### Error Responses
#### 400 Bad Request
```json
{
  "status": 400,
  "message": "Invalid role. Must be user or admin"
}
```
