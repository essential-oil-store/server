# Admin Category APIs

## Overview
Admin APIs for managing categories.

## Endpoints
- [List Categories](./admin-category-list.md) - `GET /api/admin/categories`
- [Category Detail](./admin-category-detail.md) - `GET /api/admin/categories/detail`
- [Upload Category Image](./admin-category-upload-image.md) - `POST /api/admin/categories/upload-image`
- [Create Category](./admin-category-create.md) - `POST /api/admin/categories/create`
- [Update Category](./admin-category-update.md) - `POST /api/admin/categories/update`
- [Update Category Image](./admin-category-update-image.md) - `POST /api/admin/categories/update-image`
- [Delete Categories (Bulk)](./admin-category-delete.md) - `POST /api/admin/categories/delete`

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `admin`
