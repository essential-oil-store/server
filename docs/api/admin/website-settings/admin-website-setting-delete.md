# Admin Delete Website Setting

- Method: `POST`
- Endpoint: `/api/admin/website-settings/delete`

## Query parameters
- `id` (optional)
- `name` (optional)

Note: must provide at least one of `id` or `name`.

## Rules
- Returns `404` if the target setting is not found.
