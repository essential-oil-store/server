# Wishlist APIs

This section contains documentation for all Wishlist-related APIs.

## Available APIs

- [List Wishlist Items](./wishlist-list.md) - `GET /api/wishlist`
- [Check Wishlist Item](./wishlist-check.md) - `GET /api/wishlist/check`
- [Add to Wishlist](./wishlist-add.md) - `POST /api/wishlist/add`
- [Remove from Wishlist](./wishlist-remove.md) - `POST /api/wishlist/remove`
- [Clear Wishlist](./wishlist-clear.md) - `POST /api/wishlist/clear`

## Authentication

All Wishlist APIs require authentication. Include the access token in the Authorization header:

```
Authorization: Bearer {accessToken}
```
