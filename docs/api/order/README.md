# Order APIs

This section contains documentation for all order-related endpoints.

## Endpoints

- [Create Order](order-create.md) - `POST /api/orders/create`
- [List Orders](order-list.md) - `GET /api/orders`
- [Order Detail](order-detail.md) - `GET /api/orders/detail`
- [Update Order Status](order-update-status.md) - `POST /api/orders/update-status`

## Authentication

All order endpoints require authentication. Include the access token in the `Authorization` header:

```
Authorization: Bearer {accessToken}
```
