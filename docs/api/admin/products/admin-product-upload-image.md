# API: Admin Upload Product Image

## URL
`POST /api/admin/products/upload-image`

## Description
Upload product image file and get image path/url for later use in create/update product JSON APIs.

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `admin`

## Request Format
`multipart/form-data`

## Form Fields
- `image` (file image, required)
- `productId` (int, optional): used only for file naming prefix

## Example cURL
```bash
curl -X POST "http://localhost:8080/EssentialOilStore/api/admin/products/upload-image" \
  -H "Authorization: Bearer {accessToken}" \
  -F "productId=10" \
  -F "image=@/path/to/product.jpg"
```

## Response
```json
{
  "status": 200,
  "message": "Admin product image uploaded successfully",
  "data": {
    "image": "/uploads/products/admin_product_10_1739700000000.jpg",
    "imageUrl": "http://localhost:8080/EssentialOilStore/uploads/products/admin_product_10_1739700000000.jpg"
  }
}
```
