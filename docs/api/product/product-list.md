# API: Product List

## URL
`GET /api/products`

## Description
Get list of products with filters and keyword search.

## Request

### Method
`GET`

### Query Parameters
- `search` (string, optional): Keyword search in product name, short description, and full description
- `categoryId` (integer, optional): Filter by category ID
- `recursive` (boolean, optional): If `true`, includes products from all child categories recursively. If `false` or not provided, only returns products from the specified category. Default: `false`
- `status` (string, optional): Filter by status (active, inactive, out_of_stock)
- `minPrice` (decimal, optional): Minimum price filter. Products with price >= minPrice will be returned. Must be >= 0
- `maxPrice` (decimal, optional): Maximum price filter. Products with price <= maxPrice will be returned. Must be >= 0
- `orderBy` (string, optional): Sort field (id, name, price, category_id, status, stock, sold_count, created_at, updated_at). Default: "id"
- `sortDirection` (string, optional): Sort direction (ASC, DESC). Default: "ASC"
- `limit` (integer, optional): Number of items per page (max 100). Default: 20
- `offset` (integer, optional): Number of items to skip. Default: 0

**Price Range Filtering:**
- You can use `minPrice` and `maxPrice` together to filter products within a price range
- If only `minPrice` is provided, returns products with price >= minPrice
- If only `maxPrice` is provided, returns products with price <= maxPrice
- If both are provided, `minPrice` must be <= `maxPrice`

**Note:** The `recursive` parameter only works when `categoryId` is provided. When `recursive=true`, the API will:
1. Find all child categories (and their children recursively) of the specified category
2. Return products from the specified category and all its descendant categories

## Response

### Success Response (200 OK)
```json
{
  "status": 200,
  "message": "Products retrieved successfully",
  "data": {
    "products": [
      {
        "id": 1,
        "name": "Lavender Essential Oil",
        "shortDescription": "Pure lavender essential oil",
        "description": "## Lavender Essential Oil\\n\\nPure lavender essential oil extracted from organic lavender flowers.",
        "price": 29.99,
        "image": "https://example.com/lavender.jpg",
        "category": {
          "id": 1,
          "name": "Essential Oils",
          "description": "Pure essential oils",
          "image": "",
          "parentId": null,
          "status": "active"
        },
        "status": "active",
        "stock": 100,
        "soldCount": 150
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

### Error Responses

#### 400 Bad Request - Validation Error
```json
{
  "status": 400,
  "message": "Invalid categoryId parameter"
}
```

#### 400 Bad Request - Limit Exceeded
```json
{
  "status": 400,
  "message": "Limit cannot exceed 100"
}
```

#### 400 Bad Request - Price Range Validation Error
```json
{
  "status": 400,
  "message": "Min price must be less than or equal to max price"
}
```

#### 400 Bad Request - Invalid Price
```json
{
  "status": 400,
  "message": "Min price must be greater than or equal to 0"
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

**Example 1: Get products from a category (non-recursive)**
```bash
curl -X GET "http://localhost:8080/api/products?categoryId=1&status=active&orderBy=price&sortDirection=ASC&limit=20&offset=0"
```

**Example 2: Search products by keyword**
```bash
curl -X GET "http://localhost:8080/api/products?search=lavender&status=active&orderBy=price&sortDirection=ASC&limit=20&offset=0"
```

**Example 3: Get products from a category and all its children (recursive)**
```bash
curl -X GET "http://localhost:8080/api/products?categoryId=1&recursive=true&status=active&orderBy=price&sortDirection=ASC&limit=20&offset=0"
```

**Example 4: Get products with price range filter**
```bash
curl -X GET "http://localhost:8080/api/products?minPrice=10&maxPrice=50&status=active&orderBy=price&sortDirection=ASC"
```

**Example 5: Get products with minimum price only**
```bash
curl -X GET "http://localhost:8080/api/products?minPrice=20&status=active"
```

**Example 6: Get products with maximum price only**
```bash
curl -X GET "http://localhost:8080/api/products?maxPrice=30&status=active"
```

### JavaScript

**Example 1: Non-recursive**
```javascript
fetch('http://localhost:8080/api/products?categoryId=1&status=active&orderBy=price&sortDirection=ASC&limit=20&offset=0')
  .then(response => response.json())
  .then(data => console.log(data));
```

**Example 2: Recursive (includes all child categories)**
```javascript
fetch('http://localhost:8080/api/products?categoryId=1&recursive=true&status=active&orderBy=price&sortDirection=ASC&limit=20&offset=0')
  .then(response => response.json())
  .then(data => console.log(data));
```

**Example 3: Filter by price range**
```javascript
const minPrice = 10;
const maxPrice = 50;

fetch(`http://localhost:8080/api/products?minPrice=${minPrice}&maxPrice=${maxPrice}&status=active&orderBy=price&sortDirection=ASC`)
  .then(response => response.json())
  .then(data => {
    console.log('Products in price range:', data.data.products);
    data.data.products.forEach(product => {
      console.log(`${product.name}: $${product.price}`);
    });
  });
```

**Example 4: Filter by minimum price**
```javascript
fetch('http://localhost:8080/api/products?minPrice=20&status=active')
  .then(response => response.json())
  .then(data => console.log('Products above $20:', data.data.products));
```

**Example 5: Filter by maximum price**
```javascript
fetch('http://localhost:8080/api/products?maxPrice=30&status=active')
  .then(response => response.json())
  .then(data => console.log('Products below $30:', data.data.products));
```
