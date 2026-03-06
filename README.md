# Essential Oil Store Server

## Introduction
Essential Oil Store Server is a REST API backend for an essential oils e-commerce system. The project is built with Java Servlet, CDI (Weld), JDBC, and SQL Server, and provides complete APIs for both end users and administrators.

## Core Features
- Authentication and authorization with JWT.
- User management: register, login, profile updates, password change, avatar update.
- Category and product management.
- Cart and wishlist management.
- Order management.
- Admin APIs: users, products, categories, orders, website settings, and statistics.

## Technology Stack
- Java Servlet 3.1
- CDI/Weld
- JDBC
- Microsoft SQL Server
- Jackson
- JJWT
- Apache Tomcat 9

## Project Architecture
The source code follows a layered architecture:
- Controller: receives HTTP requests and returns JSON responses.
- Service: handles business logic.
- DAO: handles data access.
- Database: SQL Server.

API filter chain:
1. CorsFilter
2. JwtAuthenticationFilter
3. AuthGuardFilter
4. AdminGuardFilter

## Folder Structure
- `src/java`: backend source code.
- `src/resources/properties`: runtime configuration files.
- `web`: web app configuration and static assets.
- `database/schema.sql`: schema and seed data.
- `docs/api`: detailed API documentation by module.
- `lib`: JAR libraries and local Tomcat bundle.

## Database
The script `database/schema.sql` creates the main tables:
- users
- categories
- products
- cart_items
- wishlist_items
- orders
- order_items
- website_settings

## Environment Configuration
Create runtime config files from templates in `src/resources/properties`:
- `app/app.properties`
- `cors/cors.properties`
- `database/sqlserver-jdbc.properties`
- `jwt/jwt.properties`

Required values to update:
- Database connection: `db.url`, `db.username`, `db.password`
- JWT secrets: `jwt.access.token.secret`, `jwt.refresh.token.secret`
- Application URL: `app.url`

## Run Locally
### 1. Prepare database
- Create a SQL Server database.
- Run `database/schema.sql`.

### 2. Update configuration
- Fill in real values in the `.properties` files.

### 3. Deploy to Tomcat
This project currently does not use Maven/Gradle. You can:
- Import into an IDE and deploy using a Tomcat server.
- Build a WAR manually and copy it to Tomcat `webapps`.

Default context path in `web/META-INF/context.xml` is `/EssentialOilStore`.

Default base URL:
`http://localhost:8080/EssentialOilStore/api`

If deployed at root context, base URL:
`http://localhost:8080/api`

## API Documentation
Detailed API docs are located at:
- `docs/api/README.md`

## Deployment Notes
- Configure CORS properly for production environments.
- Use strong JWT secrets and separate values per environment.
- Deploy behind a reverse proxy with HTTPS in production.

## Recommended Next Improvements
- Standardize build and packaging with Maven or Gradle.
- Add unit and integration tests.
- Add database migrations using Flyway or Liquibase.
