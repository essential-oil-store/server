# API: Admin Product List

## URL
`GET /api/admin/products`

## Description
Get products with filters, sorting, and pagination.

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `admin`

## Query Parameters
- `categoryId` (int, optional)
- `status` (string, optional): `active`, `inactive`, `out_of_stock`
- `createdFrom` (string, optional): ISO-8601 datetime
- `createdTo` (string, optional): ISO-8601 datetime
- `minPrice` (decimal, optional)
- `maxPrice` (decimal, optional)
- `keyword` (string, optional): search in name/short description/description
- `orderBy` (string, optional): `id`, `name`, `price`, `original_price`, `category_id`, `status`, `stock`, `sold_count`, `created_at`, `updated_at` (default: `created_at`)
- `sortDirection` (string, optional): `ASC` or `DESC` (default: `ASC`)
- `page` (int, optional, default: 1)
- `limit` (int, optional, default: 20, max: 100)

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Admin products retrieved successfully",
  "data": {
    "products": [
      {
        "id": 1,
        "name": "Lavender Essential Oil",
        "shortDescription": "Relaxing scent",
        "description": "...",
        "price": 12.5,
        "originalPrice": 15.0,
        "image": "http://localhost:8080/EssentialOilStore/uploads/products/admin_product_create_1739683200000.jpg",
        "category": {
          "id": 2,
          "name": "Essential Oils",
          "description": "...",
          "image": "",
          "parentId": null,
          "status": "active"
        },
        "status": "active",
        "stock": 120,
        "soldCount": 80
      }
    ],
    "pagination": {
      "total": 100,
      "limit": 20,
      "offset": 0,
      "page": 1,
      "totalPages": 5
    }
  }
}
```
