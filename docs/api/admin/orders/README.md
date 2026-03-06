# Admin Order APIs

## Overview
Admin APIs for managing orders.

## Endpoints
- [List Orders](./admin-order-list.md) - `GET /api/admin/orders`
- [Order Detail](./admin-order-detail.md) - `GET /api/admin/orders/detail`
- [Create Order](./admin-order-create.md) - `POST /api/admin/orders/create`
- [Update Order](./admin-order-update.md) - `POST /api/admin/orders/update`
- [Delete Orders (Bulk)](./admin-order-delete.md) - `POST /api/admin/orders/delete`

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `admin`
