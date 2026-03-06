-- Migration: add delivery order assignment table
-- Date: 2026-03-06

IF OBJECT_ID('dbo.order_deliveries', 'U') IS NULL
BEGIN
    CREATE TABLE dbo.order_deliveries (
        id INT IDENTITY(1,1) PRIMARY KEY,
        order_id INT NOT NULL,
        delivery_user_id INT NOT NULL,
        status NVARCHAR(50) NOT NULL,
        note NVARCHAR(1000) NULL,
        assigned_at DATETIME2 NOT NULL DEFAULT GETDATE(),
        released_at DATETIME2 NULL,
        created_at DATETIME2 NOT NULL DEFAULT GETDATE(),
        updated_at DATETIME2 NOT NULL DEFAULT GETDATE(),
        CONSTRAINT fk_order_deliveries_order FOREIGN KEY (order_id) REFERENCES dbo.orders(id) ON DELETE CASCADE,
        CONSTRAINT fk_order_deliveries_delivery_user FOREIGN KEY (delivery_user_id) REFERENCES dbo.users(id)
    );
END;

IF NOT EXISTS (SELECT 1 FROM sys.indexes WHERE name = 'idx_order_deliveries_order_id' AND object_id = OBJECT_ID('dbo.order_deliveries'))
BEGIN
    CREATE INDEX idx_order_deliveries_order_id ON dbo.order_deliveries(order_id);
END;

IF NOT EXISTS (SELECT 1 FROM sys.indexes WHERE name = 'idx_order_deliveries_delivery_user_id' AND object_id = OBJECT_ID('dbo.order_deliveries'))
BEGIN
    CREATE INDEX idx_order_deliveries_delivery_user_id ON dbo.order_deliveries(delivery_user_id);
END;

IF NOT EXISTS (SELECT 1 FROM sys.indexes WHERE name = 'ux_order_deliveries_active_order' AND object_id = OBJECT_ID('dbo.order_deliveries'))
BEGIN
    CREATE UNIQUE INDEX ux_order_deliveries_active_order
    ON dbo.order_deliveries(order_id)
    WHERE status = 'shipping' AND released_at IS NULL;
END;
