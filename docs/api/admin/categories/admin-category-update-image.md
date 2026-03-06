# Admin Update Category Image

- Method: `POST`
- Endpoint: `/api/admin/categories/update-image`
- Content-Type: `multipart/form-data`

## Form-data
- `categoryId` (required)
- `image` (required, file image)

## Success response
- `image` (relative path)
- `imageUrl` (full url)
