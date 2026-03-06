# API: Admin Delete Orders (Bulk)

## URL
`POST /api/admin/orders/delete`

## Description
Delete multiple orders in one request.

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `admin`

## Request Body
```json
{
  "orderIds": [101, 102, 103]
}
```

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Admin orders deleted successfully",
  "data": {
    "requestedCount": 3,
    "deletedCount": 3
  }
}
```

## Notes
- API will delete related `order_items` first, then delete orders.
- Duplicate IDs in input are automatically deduplicated.
