# API: Admin Create Product

## URL
`POST /api/admin/products/create`

## Description
Create a new product as admin.
If you need image file, upload first via `POST /api/admin/products/upload-image`, then send returned image path in JSON.

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `admin`

## Request Body (JSON)
```json
{
  "name": "Lavender Essential Oil",
  "shortDescription": "Relaxing scent",
  "description": "# Product description in markdown",
  "price": 12.50,
  "originalPrice": 15.00,
  "image": "/uploads/products/admin_product_10_1739700000000.jpg",
  "categoryId": 2,
  "status": "active",
  "stock": 120,
  "soldCount": 0
}
```

## Field Rules
- `name` (string, required)
- `shortDescription` (string, optional)
- `description` (string, optional)
- `price` (decimal, required, >= 0)
- `originalPrice` (decimal, optional, >= 0)
- `image` (string, required): value from upload API
- `categoryId` (int, required)
- `status` (string, optional, default `active`): `active`, `inactive`, `out_of_stock`
- `stock` (int, optional, default 0)
- `soldCount` (int, optional, default 0)
