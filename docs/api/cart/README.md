# Cart APIs

This section contains documentation for all Cart-related APIs.

## Available APIs

- [List Cart Items](./cart-list.md) - `GET /api/cart`
- [Add to Cart](./cart-add.md) - `POST /api/cart/add`
- [Update Cart Item](./cart-update.md) - `POST /api/cart/update`
- [Remove from Cart](./cart-remove.md) - `POST /api/cart/remove`
- [Clear Cart](./cart-clear.md) - `POST /api/cart/clear`

## Authentication

All Cart APIs require authentication. Include the access token in the Authorization header:

```
Authorization: Bearer {accessToken}
```
