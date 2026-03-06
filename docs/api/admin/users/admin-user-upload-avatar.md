# API: Admin Upload User Avatar

## URL
`POST /api/admin/users/upload-avatar`

## Description
Upload avatar image file and get avatar path/url for later use in create/update user JSON APIs.

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `admin`

## Request Format
`multipart/form-data`

## Form Fields
- `avatar` (file image, required)
- `userId` (int, optional): used only for file naming prefix

## Example cURL
```bash
curl -X POST "http://localhost:8080/EssentialOilStore/api/admin/users/upload-avatar" \
  -H "Authorization: Bearer {accessToken}" \
  -F "userId=99" \
  -F "avatar=@/path/to/avatar.jpg"
```

## Response
```json
{
  "status": 200,
  "message": "Admin user avatar uploaded successfully",
  "data": {
    "avatar": "/uploads/avatars/admin_user_99_1739700000000.jpg",
    "avatarUrl": "http://localhost:8080/EssentialOilStore/uploads/avatars/admin_user_99_1739700000000.jpg"
  }
}
```
