# Admin Update Category

- Method: `POST`
- Endpoint: `/api/admin/categories/update`
- Content-Type: `application/json`

## JSON body
- `categoryId` (required)
- `name` (optional)
- `description` (optional)
- `parentId` (optional)
- `setRoot` (optional, true to remove parent)
- `status` (optional: `active|inactive`)

Note: update endpoint does not update `image`. Use `update-image` API.
Validation note: category must already have uploaded image before update.
