# Admin Update Website Setting

- Method: `POST`
- Endpoint: `/api/admin/website-settings/update`
- Content-Type: `application/json`

## JSON body
- `name` (required): setting key to update
- `value` (required): new value

## Rules
- No query parameters are required.
- The API finds a setting by `name` and updates `value`.
- Returns `404` when setting is not found.
