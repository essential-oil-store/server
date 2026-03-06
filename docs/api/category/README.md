# Category APIs

## Overview
APIs for managing and retrieving category information with parent-child relationships.

## Endpoints

### [Category List](./category-list.md)
`POST /api/categories`

Get list of categories with optional filters (parentId, root, active).

### [Category Detail](./category-detail.md)
`POST /api/categories/detail`

Get detailed information of a single category by ID.

### [Root Categories](./category-root.md)
`POST /api/categories/root`

Get list of root categories (categories without parent).

### [Category Children](./category-children.md)
`POST /api/categories/children`

Get list of child categories (subcategories) by parent category ID.

## Category Hierarchy

Categories support parent-child relationships:
- **Root Categories**: Categories without a parent (`parentId = null`)
- **Child Categories**: Categories with a parent category

Example structure:
```
Essential Oils (root)
  ├── Lavender (child)
  ├── Eucalyptus (child)
  └── Peppermint (child)
```

## Category Status Values

- `active`: Category is active and visible
- `inactive`: Category is inactive and hidden

## Notes

- Products belong to child categories (not root categories)
- Use root categories to get main navigation items
- Use children endpoint to get subcategories for a specific parent
