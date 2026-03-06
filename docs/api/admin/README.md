# Admin APIs

## Overview
Admin-only APIs for viewing system statistics. All endpoints under `/api/admin/*` are protected by `AdminGuardFilter` and require the user to have role `admin`.

## Endpoints

### [Admin Stats](./statistics/admin-stats.md)
`GET /api/admin/stats`

Get dashboard statistics in one API:
- `total`: total metrics (all time)
- `period`: metrics in selected period (`day/week/month/year/all`)

### [Admin Order APIs](./orders/README.md)
`/api/admin/orders/*`

Manage orders as admin:
- List with filters, sort, and pagination
- View detail
- Create order
- Update order
- Delete multiple orders in one request

### [Admin User APIs](./users/README.md)
`/api/admin/users/*`

Manage users as admin:
- List with filters, sort, and pagination
- View detail
- Upload avatar
- Create user
- Update user
- Delete multiple users in one request

### [Admin Product APIs](./products/README.md)
`/api/admin/products/*`

Manage products as admin:
- List with filters, sort, and pagination
- View detail
- Upload image
- Create product
- Update product
- Delete multiple products in one request

### [Admin Category APIs](./categories/README.md)
`/api/admin/categories/*`

Manage categories as admin:
- List with filters, sort, and pagination
- View detail
- Create category
- Update category
- Update category image (separate API)
- Delete multiple categories in one request

### [Admin Website Setting APIs](./website-settings/README.md)
`/api/admin/website-settings/*`

Manage website settings as admin:
- Create setting
- Update setting
- Delete setting
