# API: Admin Order List

## URL
`GET /api/admin/orders`

## Description
Get orders with filters, sorting, and pagination.

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `admin`

## Query Parameters
- `userId` (int, optional)
- `status` (string, optional): `pending`, `shipping`, `completed`, `cancelled`
- `createdFrom` (string, optional): ISO-8601 datetime
- `createdTo` (string, optional): ISO-8601 datetime
- `minTotal` (decimal, optional)
- `maxTotal` (decimal, optional)
- `keyword` (string, optional): search in shipping name/phone/address/notes
- `orderBy` (string, optional): `id`, `created_at`, `updated_at`, `total`, `status` (default: `created_at`)
- `sortDirection` (string, optional): `ASC` or `DESC` (default: `DESC`)
- `page` (int, optional, default: 1)
- `limit` (int, optional, default: 20, max: 100)

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Admin orders retrieved successfully",
  "data": {
    "orders": [
      {
        "id": 101,
        "user": {
          "id": 2,
          "email": "john@example.com",
          "fullName": "John Doe",
          "avatar": "",
          "role": "user",
          "status": "active"
        },
        "status": "pending",
        "total": 42.97,
        "shippingAddress": "123 Main Street",
        "shippingPhone": "0123456789",
        "shippingName": "John Doe",
        "notes": "Call before delivery",
        "createdAt": "2026-02-13T08:00:00Z",
        "updatedAt": "2026-02-13T08:00:00Z",
        "products": []
      }
    ],
    "pagination": {
      "total": 120,
      "limit": 20,
      "offset": 0,
      "page": 1,
      "totalPages": 6
    }
  }
}
```

### Error Responses
#### 400 Bad Request
```json
{
  "status": 400,
  "message": "Invalid status. Must be pending, shipping, completed, or cancelled"
}
```

#### 401 Unauthorized
```json
{
  "status": 401,
  "message": "Authentication required"
}
```

#### 403 Forbidden
```json
{
  "status": 403,
  "message": "Admin privileges required"
}
```
