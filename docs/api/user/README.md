# User APIs

## Overview
APIs for updating user profile information.

All endpoints below require authentication (JWT Bearer token).

## Endpoints

### Update User Basic Info
`POST /api/user/update-info`

Update basic information like `fullName`.

- Docs: [user-update-info.md](./user-update-info.md)

### Update User Avatar
`POST /api/user/update-avatar`

Upload and update user avatar.

- Docs: [user-update-avatar.md](./user-update-avatar.md)

### Change Password
`POST /api/user/change-password`

Change current user's password.

- Docs: [user-change-password.md](./user-change-password.md)
