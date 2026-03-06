# Website Setting APIs

## Overview
APIs for managing website settings using EAV (Entity-Attribute-Value) pattern. These settings are used to store configuration values for the website such as brand information, support contact details, and policy texts.

## Endpoints

### [Website Setting List](./website-setting-list.md)
`GET /api/website-settings`

Get list of all website settings.

### [Website Setting Detail](./website-setting-detail.md)
`GET /api/website-settings/detail`

Get a specific website setting by ID or name.

## Admin-only write APIs
- Create: `POST /api/admin/website-settings/create`
- Update: `POST /api/admin/website-settings/update`
- Delete: `POST /api/admin/website-settings/delete`

## Database Schema

The `website_settings` table uses an EAV (Entity-Attribute-Value) pattern with the following structure:

- `id` (INT): Primary key
- `name` (NVARCHAR(255)): Unique setting name (e.g., "brand.title", "support.phone")
- `value` (NVARCHAR(MAX)): Setting value (can be long text, supports Markdown)
- `created_at` (DATETIME2): Creation timestamp
- `updated_at` (DATETIME2): Last update timestamp

## Default Settings

The following settings are created by default:

### Brand Settings
- `brand.title`: Website title
- `brand.description`: Website description
- `brand.logo_text`: Logo text

### Support Settings
- `support.facebook_url`: Facebook page URL
- `support.zalo_url`: Zalo contact URL
- `support.phone`: Support phone number
- `support.email`: Support email address

### Policy Settings
- `policies.privacy_text`: Privacy policy text (Markdown format)
- `policies.terms_text`: Terms of service text (Markdown format)

## Usage Examples

### Get all settings
```javascript
fetch('/api/website-settings')
  .then(response => response.json())
  .then(data => {
    const settings = data.data.settings;
    // Convert array to object for easier access
    const settingsMap = {};
    settings.forEach(setting => {
      settingsMap[setting.name] = setting.value;
    });
    console.log('Brand title:', settingsMap['brand.title']);
  });
```

### Get specific setting
```javascript
fetch('/api/website-settings/detail?name=brand.title')
  .then(response => response.json())
  .then(data => {
    console.log('Brand title:', data.data.value);
  });
```

### Update setting (admin only)
```javascript
fetch('/api/admin/website-settings/update', {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify({
    name: 'brand.title',
    value: 'New Brand Title'
  })
})
  .then(response => response.json())
  .then(data => console.log('Updated:', data.data));
```
