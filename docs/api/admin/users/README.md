# Admin User APIs

## Overview
Admin APIs for managing users.

## Endpoints
- [List Users](./admin-user-list.md) - `GET /api/admin/users`
- [User Detail](./admin-user-detail.md) - `GET /api/admin/users/detail`
- [Create User](./admin-user-create.md) - `POST /api/admin/users/create`
- [Update User](./admin-user-update.md) - `POST /api/admin/users/update`
- [Upload User Avatar](./admin-user-upload-avatar.md) - `POST /api/admin/users/upload-avatar`
- [Delete Users (Bulk)](./admin-user-delete.md) - `POST /api/admin/users/delete`

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `admin`
