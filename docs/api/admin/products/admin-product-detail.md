# API: Admin Product Detail

## URL
`GET /api/admin/products/detail`

## Description
Get detail of a product by id.

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `admin`

## Query Parameters
- `id` (int, required)

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Admin product retrieved successfully",
  "data": {
    "product": {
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
  }
}
```

### Error Responses
#### 400 Bad Request
```json
{
  "status": 400,
  "message": "id is required and must be greater than 0"
}
```

#### 404 Not Found
```json
{
  "status": 404,
  "message": "Product not found"
}
```
