# Admin Product APIs

## Overview
Admin APIs for managing products.

## Endpoints
- [List Products](./admin-product-list.md) - `GET /api/admin/products`
- [Product Detail](./admin-product-detail.md) - `GET /api/admin/products/detail`
- [Create Product](./admin-product-create.md) - `POST /api/admin/products/create`
- [Update Product](./admin-product-update.md) - `POST /api/admin/products/update`
- [Upload Product Image](./admin-product-upload-image.md) - `POST /api/admin/products/upload-image`
- [Delete Products (Bulk)](./admin-product-delete.md) - `POST /api/admin/products/delete`

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `admin`
