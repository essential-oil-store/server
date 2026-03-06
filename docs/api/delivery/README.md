# Delivery Order APIs

## Overview
Delivery APIs for managing shipping workflow.

## Endpoints
- [List Pending Orders](./delivery-order-pending-list.md) - `GET /api/delivery/orders/pending`
- [List My Shipping Orders](./delivery-order-shipping-list.md) - `GET /api/delivery/orders/shipping`
- [My Assignment History](./delivery-order-history.md) - `GET /api/delivery/orders/history`
- [Order Detail](./delivery-order-detail.md) - `GET /api/delivery/orders/detail`
- [Receive Order](./delivery-order-receive.md) - `POST /api/delivery/orders/receive`
- [Complete Order](./delivery-order-complete.md) - `POST /api/delivery/orders/complete`
- [Cancel Shipping](./delivery-order-cancel.md) - `POST /api/delivery/orders/cancel`

## Authentication & Authorization
- Requires JWT Bearer token
- Requires user role: `delivery`

## Notes
- Endpoint prefix is `/api/delivery/*` (implementation path).
- Business term is `delivery`.
- Status synchronization is handled in application service layer (transactional code), not by SQL triggers.
- If you see errors related to `order_deliveries`, run migration:
  - `database/migrations/20260306_delivery_order_assignments.sql`
