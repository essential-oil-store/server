# Admin Create Category

- Method: `POST`
- Endpoint: `/api/admin/categories/create`
- Content-Type: `application/json`

## JSON body
- `name` (required)
- `description` (optional)
- `image` (required, string path/url from `upload-image` API)
- `parentId` (optional)
- `status` (optional: `active|inactive`, default `active`)
