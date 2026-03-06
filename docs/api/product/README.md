# Product APIs

## Overview
APIs for managing and retrieving product information.

## Endpoints

### [Product List](./product-list.md)
`GET /api/products`

Get list of products with filters and search. Supports filtering by category, status, price range, and sorting.

### [Product Detail](./product-detail.md)
`GET /api/products/detail`

Get detailed information of a single product by ID.

### [Product Bestsellers](./product-bestseller.md)
`GET /api/products/bestsellers`

Get list of bestseller products sorted by sold count in descending order.

## Product Status Values

- `active`: Product is available for purchase
- `inactive`: Product is temporarily unavailable
- `out_of_stock`: Product is out of stock

## Sorting Options

**Order By Fields:**
- `id` - Product ID (default)
- `name` - Product name
- `price` - Product price
- `category_id` - Category ID
- `status` - Product status
- `stock` - Stock quantity
- `sold_count` - Number of units sold (for bestseller ranking)
- `created_at` - Creation date
- `updated_at` - Last update date

**Sort Direction:**
- `ASC` - Ascending (default)
- `DESC` - Descending

## Price Range Filtering

Product List API supports price range filtering:

- `minPrice` (decimal, optional): Filter products with price >= minPrice
- `maxPrice` (decimal, optional): Filter products with price <= maxPrice
- Both parameters can be used together to filter within a price range
- Validation: minPrice >= 0, maxPrice >= 0, and minPrice <= maxPrice (if both provided)

**Examples:**
- `?minPrice=10&maxPrice=50` - Products between $10 and $50
- `?minPrice=20` - Products $20 and above
- `?maxPrice=30` - Products $30 and below

## Pagination

- Default `limit`: 20 items per page
- Maximum `limit`: 100 items per page
- `page = (offset / limit) + 1`
- `totalPages = ceil(total / limit)`
