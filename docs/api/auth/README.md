# Authentication APIs

## Overview
APIs for user authentication and authorization.

## Endpoints

### [Login](./auth-login.md)
`POST /api/auth/login`

Authenticate user and return access token and refresh token.

### [Register](./auth-register.md)
`POST /api/auth/register`

Register a new user account.

### [Get Current User](./auth-me.md)
`GET /api/auth/me`

Get current authenticated user information. Requires authentication token.

### [Refresh Token](./auth-refresh.md)
`POST /api/auth/refresh`

Refresh access token using refresh token.

## Authentication Flow

1. User registers or logs in to get `accessToken` and `refreshToken`
2. Use `accessToken` in `Authorization: Bearer {accessToken}` header for protected endpoints
3. When `accessToken` expires, use `refreshToken` to get a new `accessToken`
4. Use `GET /api/auth/me` to get current user information

## Token Expiration

- **Access Token**: Short-lived (default: 24 hours)
- **Refresh Token**: Long-lived (default: 30 days)
