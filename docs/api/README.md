# API Documentation

## Base URL
```
http://localhost:8080/EssentialOilStore/api
```

> If the app is deployed at the root context (`/`), the base URL is `http://localhost:8080/api`.

## Response Format

### Success Response
```json
{
  "status": 200,
  "message": "Success message",
  "data": { ... }
}
```

### Error Response
```json
{
  "status": 400,
  "message": "Error message"
}
```

---

## API Groups

### [Authentication APIs](./auth/)
- [Login](./auth/auth-login.md) - `POST /api/auth/login`
- [Register](./auth/auth-register.md) - `POST /api/auth/register`
- [Get Current User](./auth/auth-me.md) - `GET /api/auth/me`
- [Refresh Token](./auth/auth-refresh.md) - `POST /api/auth/refresh`

### [User APIs](./user/)
- [Update User Basic Info](./user/user-update-info.md) - `POST /api/user/update-info`
- [Update User Avatar](./user/user-update-avatar.md) - `POST /api/user/update-avatar`
- [Change Password](./user/user-change-password.md) - `POST /api/user/change-password`

### [Product APIs](./product/)
- [Product List](./product/product-list.md) - `GET /api/products`
- [Product Detail](./product/product-detail.md) - `GET /api/products/detail`
- [Product Bestsellers](./product/product-bestseller.md) - `GET /api/products/bestsellers`

### [Category APIs](./category/)
- [Category List](./category/category-list.md) - `GET /api/categories`
- [Category Detail](./category/category-detail.md) - `GET /api/categories/detail`
- [Root Categories](./category/category-root.md) - `GET /api/categories/root`
- [Category Children](./category/category-children.md) - `GET /api/categories/children`

### [Cart APIs](./cart/)
- [List Cart Items](./cart/cart-list.md) - `GET /api/cart`
- [Add to Cart](./cart/cart-add.md) - `POST /api/cart/add`
- [Update Cart Item](./cart/cart-update.md) - `POST /api/cart/update`
- [Remove from Cart](./cart/cart-remove.md) - `POST /api/cart/remove`
- [Clear Cart](./cart/cart-clear.md) - `POST /api/cart/clear`

### [Wishlist APIs](./wishlist/)
- [List Wishlist Items](./wishlist/wishlist-list.md) - `GET /api/wishlist`
- [Check Wishlist Item](./wishlist/wishlist-check.md) - `GET /api/wishlist/check`
- [Add to Wishlist](./wishlist/wishlist-add.md) - `POST /api/wishlist/add`
- [Remove from Wishlist](./wishlist/wishlist-remove.md) - `POST /api/wishlist/remove`
- [Clear Wishlist](./wishlist/wishlist-clear.md) - `POST /api/wishlist/clear`

### [Order APIs](./order/)
- [Create Order](./order/order-create.md) - `POST /api/orders/create`
- [List Orders](./order/order-list.md) - `GET /api/orders`
- [Order Detail](./order/order-detail.md) - `GET /api/orders/detail`

### [Admin APIs](./admin/)
- [Admin Stats](./admin/statistics/admin-stats.md) - `GET /api/admin/stats`
- [Admin Order APIs](./admin/orders/README.md) - `/api/admin/orders/*`
- [Admin User APIs](./admin/users/README.md) - `/api/admin/users/*`
- [Admin Product APIs](./admin/products/README.md) - `/api/admin/products/*`
- [Admin Category APIs](./admin/categories/README.md) - `/api/admin/categories/*`
- [Admin Website Setting APIs](./admin/website-settings/README.md) - `/api/admin/website-settings/*`

### [Delivery APIs](./delivery/)
- [Delivery Order APIs](./delivery/README.md) - `/api/delivery/orders/*`

### [Website Setting APIs](./website-setting/)
- [List Settings](./website-setting/website-setting-list.md) - `GET /api/website-settings`
- [Setting Detail](./website-setting/website-setting-detail.md) - `GET /api/website-settings/detail`

---

## HTTP Status Codes

| Status Code | Description |
|------------|-------------|
| 200 | OK - Request successful |
| 201 | Created - Resource created successfully |
| 400 | Bad Request - Invalid request data or parameters |
| 401 | Unauthorized - Authentication required or invalid token |
| 404 | Not Found - Resource not found |
| 409 | Conflict - Resource already exists |
| 500 | Internal Server Error - Unexpected server error |

## Request Methods

### GET Requests
- Used for retrieving data (list, search, detail)
- Parameters are passed as **query parameters** in the URL
- Example: `GET /api/products?categoryId=1&status=active&limit=20`

### POST Requests
- Used for creating resources or actions that modify state
- Parameters are passed as **JSON body**
- Example: `POST /api/auth/login` with JSON body

## Authentication

Most endpoints require authentication via JWT token in the Authorization header:
```
Authorization: Bearer {accessToken}
```

**Public Endpoints (No Authentication Required):**
- All Product APIs (GET)
- All Category APIs (GET)
- Website Setting read APIs (`GET /api/website-settings`, `GET /api/website-settings/detail`)
- `POST /api/auth/login`
- `POST /api/auth/register`
- `POST /api/auth/refresh`

**Protected Endpoints (Authentication Required):**
- `GET /api/auth/me`
- All User APIs (`/api/user/*`)
- All Cart APIs (`/api/cart/*`)
- All Wishlist APIs (`/api/wishlist/*`)
- All Order APIs (`/api/orders/*`)
- All Admin APIs (`/api/admin/*`)
- All Delivery APIs (`/api/delivery/*`)

## Notes

1. **GET requests**: Use query parameters in URL (e.g., `?id=1&status=active`)
2. **POST requests**: Use JSON body with `Content-Type: application/json` header
3. All timestamps are in ISO 8601 format
4. Pagination: `page = (offset / limit) + 1`, `totalPages = ceil(total / limit)`
5. Search is case-insensitive and searches in both name and description fields
6. Product status values: `active`, `inactive`, `out_of_stock`
7. Category status values: `active`, `inactive`
8. User role values: `user`, `admin`, `delivery`
9. User status values: `active`, `inactive`
