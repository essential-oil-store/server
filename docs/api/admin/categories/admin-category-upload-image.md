# Admin Upload Category Image

- Method: `POST`
- Endpoint: `/api/admin/categories/upload-image`
- Content-Type: `multipart/form-data`

## Form-data
- `image` (required, file image)

## Success response
- `image` (relative path)
- `imageUrl` (full url)
