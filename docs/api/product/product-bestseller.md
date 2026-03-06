# API: Product Bestsellers

## URL
`GET /api/products/bestsellers`

## Description
Get list of bestseller products sorted by sold count in descending order. Products are automatically sorted by the number of units sold (`sold_count`), with the highest selling products first.

## Request

### Method
`GET`

### Query Parameters
- `limit` (integer, optional): Number of items per page (max 100). Default: 20
- `status` (string, optional): Filter by status (active, inactive, out_of_stock). Default: "active"

**Note:** Products are automatically sorted by `sold_count` in descending order (highest first). This API does not support custom sorting or category filtering.

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Bestseller products retrieved successfully",
  "data": {
    "products": [
      {
        "id": 1,
        "name": "Lavender Essential Oil - 10ml",
        "shortDescription": "Pure lavender essential oil, 10ml bottle",
        "description": "# Main Heading (H1)\n\n## Sub Heading (H2)\n\n...",
        "price": 15.99,
        "image": "https://example.com/lavender.jpg",
        "category": {
          "id": 4,
          "name": "Lavender",
          "description": "Lavender essential oil",
          "image": "https://example.com/category.jpg",
          "parentId": 1,
          "status": "active"
        },
        "status": "active",
        "stock": 100,
        "soldCount": 150
      },
      {
        "id": 2,
        "name": "Eucalyptus Essential Oil - 10ml",
        "shortDescription": "Pure eucalyptus essential oil, 10ml bottle",
        "description": "# Main Heading (H1)\n\n...",
        "price": 12.99,
        "image": "https://example.com/eucalyptus.jpg",
        "category": {
          "id": 5,
          "name": "Eucalyptus",
          "description": "Eucalyptus essential oil",
          "image": "https://example.com/category.jpg",
          "parentId": 1,
          "status": "active"
        },
        "status": "active",
        "stock": 80,
        "soldCount": 120
      }
    ],
    "pagination": {
      "total": 50,
      "limit": 20,
      "offset": 0,
      "page": 1,
      "totalPages": 3
    }
  }
}
```

### Response Fields

#### Product Object
- `id` (integer): Product ID
- `name` (string): Product name
- `shortDescription` (string): Short product description
- `description` (string): Full product description in Markdown format
- `price` (decimal): Product price
- `image` (string): Product image URL
- `category` (object): Category information
  - `id` (integer): Category ID
  - `name` (string): Category name
  - `description` (string): Category description
  - `image` (string): Category image URL
  - `parentId` (integer, nullable): Parent category ID (null for root categories)
  - `status` (string): Category status
- `status` (string): Product status (active, inactive, out_of_stock)
- `stock` (integer): Available stock quantity
- `soldCount` (integer): Number of units sold (used for bestseller ranking)

#### Pagination Object
- `total` (integer): Total number of products matching the criteria
- `limit` (integer): Number of items per page
- `offset` (integer): Number of items skipped
- `page` (integer): Current page number (calculated as `(offset / limit) + 1`)
- `totalPages` (integer): Total number of pages (calculated as `ceil(total / limit)`)

### Error Responses

#### 400 Bad Request - Validation Error
```json
{
  "status": 400,
  "message": "Limit cannot exceed 100"
}
```

#### 500 Internal Server Error
```json
{
  "status": 500,
  "message": "An unexpected error occurred"
}
```

## Example

### cURL

**Example 1: Get top 20 bestsellers (default)**
```bash
curl -X GET "http://localhost:8080/api/products/bestsellers"
```

**Example 2: Get top 10 bestsellers**
```bash
curl -X GET "http://localhost:8080/api/products/bestsellers?limit=10"
```

**Example 3: Get bestsellers with specific status**
```bash
curl -X GET "http://localhost:8080/api/products/bestsellers?status=active&limit=15"
```

### JavaScript

**Example 1: Get top 20 bestsellers**
```javascript
fetch('http://localhost:8080/api/products/bestsellers')
  .then(response => response.json())
  .then(data => console.log(data));
```

**Example 2: Get top 10 bestsellers**
```javascript
fetch('http://localhost:8080/api/products/bestsellers?limit=10')
  .then(response => response.json())
  .then(data => {
    console.log('Bestsellers:', data.data.products);
    console.log('Total:', data.data.pagination.total);
  });
```

**Example 3: Get bestsellers with pagination**
```javascript
const limit = 10;
const offset = 0;

fetch(`http://localhost:8080/api/products/bestsellers?limit=${limit}&offset=${offset}`)
  .then(response => response.json())
  .then(data => {
    const products = data.data.products;
    const pagination = data.data.pagination;
    
    console.log(`Page ${pagination.page} of ${pagination.totalPages}`);
    console.log(`Showing ${products.length} of ${pagination.total} bestsellers`);
    
    products.forEach((product, index) => {
      console.log(`${index + 1}. ${product.name} - Sold: ${product.soldCount}`);
    });
  });
```

## Notes

1. **Sorting**: Products are automatically sorted by `sold_count` in descending order (highest first). This sorting cannot be customized.

2. **Sold Count**: The `soldCount` field represents the total number of units sold for each product. This value is automatically incremented when an order is created and completed.

3. **Status Filter**: By default, only products with `status="active"` are returned. You can filter by other statuses if needed.

4. **Pagination**: Use `limit` and `offset` parameters for pagination. The `offset` parameter is not directly exposed but can be calculated from the page number if needed.

5. **No Category Filter**: This API does not support category filtering. To get bestsellers from a specific category, use the regular Product List API with `orderBy=sold_count&sortDirection=DESC`.

6. **Performance**: An index on `sold_count` is created for optimal query performance.
