# Admin Create Website Setting

- Method: `POST`
- Endpoint: `/api/admin/website-settings/create`
- Content-Type: `application/json`

## JSON body
- `name` (required): setting key
- `value` (required): setting value

## Rules
- `name` must be unique.
- Returns `409` if the key already exists.
