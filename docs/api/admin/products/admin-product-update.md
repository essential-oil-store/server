# API: Admin Update Product

## URL
`POST /api/admin/products/update`

## Description
Update product information as admin.
If you need new image file, upload first via `POST /api/admin/products/upload-image`, then send returned image path in JSON.

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `admin`

## Request Body (JSON)
```json
{
  "productId": 1,
  "name": "Lavender Essential Oil Premium",
  "description": "## Updated markdown",
  "price": 13.99,
  "originalPrice": 16.00,
  "image": "/uploads/products/admin_product_1_1739700000000.jpg",
  "stock": 100
}
```

## Field Rules
- `productId` (int, required)
- `name` (string, optional)
- `shortDescription` (string, optional)
- `description` (string, optional)
- `price` (decimal, optional, >= 0)
- `originalPrice` (decimal, optional, >= 0)
- `image` (string, optional): value from upload API
- `categoryId` (int, optional)
- `status` (string, optional): `active`, `inactive`, `out_of_stock`
- `stock` (int, optional)
- `soldCount` (int, optional)
- Must provide at least one updatable field
