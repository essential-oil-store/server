# API: Admin Delete Users (Bulk)

## URL
`POST /api/admin/users/delete`

## Description
Delete multiple users in one request.

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `admin`

## Request Body
```json
{
  "userIds": [21, 22, 23]
}
```

## Field Rules
- `userIds` (int[], required, non-empty)
- All IDs must be > 0

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Admin users deleted successfully",
  "data": {
    "requestedCount": 3,
    "deletedCount": 3
  }
}
```

### Error Response
#### 400 Bad Request
```json
{
  "status": 400,
  "message": "Each userId must be greater than 0"
}
```
