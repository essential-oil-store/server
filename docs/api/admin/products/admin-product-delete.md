# API: Admin Delete Products (Bulk)

## URL
`POST /api/admin/products/delete`

## Description
Delete multiple products in one request.

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `admin`

## Request Body
```json
{
  "productIds": [5, 6, 7]
}
```

## Field Rules
- `productIds` (int[], required, non-empty)
- All IDs must be > 0

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Admin products deleted successfully",
  "data": {
    "requestedCount": 3,
    "deletedCount": 3
  }
}
```
