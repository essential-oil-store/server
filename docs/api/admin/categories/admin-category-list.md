# Admin Category List

- Method: `GET`
- Endpoint: `/api/admin/categories`

## Query params
- `parentId` (optional, number)
- `root` (optional, boolean)
- `status` (optional: `active|inactive`)
- `createdFrom` (optional, ISO-8601)
- `createdTo` (optional, ISO-8601)
- `keyword` (optional)
- `orderBy` (optional: `id|name|status|parent_id|created_at|updated_at`)
- `sortDirection` (optional: `ASC|DESC`)
- `page` (optional, default 1)
- `limit` (optional, default 20, max 100)
