-- Essential Oil Store Database Schema (Clean Demo Seed)
-- SQL Server

/*
Rules implemented:
1) Categories are two-level only: parent + child.
2) Products can reference only child categories.
*/

-- Drop tables in dependency order
IF OBJECT_ID('dbo.order_items', 'U') IS NOT NULL DROP TABLE dbo.order_items;
IF OBJECT_ID('dbo.order_deliveries', 'U') IS NOT NULL DROP TABLE dbo.order_deliveries;
IF OBJECT_ID('dbo.orders', 'U') IS NOT NULL DROP TABLE dbo.orders;
IF OBJECT_ID('dbo.wishlist_items', 'U') IS NOT NULL DROP TABLE dbo.wishlist_items;
IF OBJECT_ID('dbo.cart_items', 'U') IS NOT NULL DROP TABLE dbo.cart_items;
IF OBJECT_ID('dbo.products', 'U') IS NOT NULL DROP TABLE dbo.products;
IF OBJECT_ID('dbo.categories', 'U') IS NOT NULL DROP TABLE dbo.categories;
IF OBJECT_ID('dbo.website_settings', 'U') IS NOT NULL DROP TABLE dbo.website_settings;
IF OBJECT_ID('dbo.users', 'U') IS NOT NULL DROP TABLE dbo.users;

-- Users
CREATE TABLE dbo.users (
    id INT IDENTITY(1,1) PRIMARY KEY,
    email NVARCHAR(255) NOT NULL UNIQUE,
    hash_password NVARCHAR(255) NOT NULL,
    full_name NVARCHAR(255) NOT NULL,
    avatar NVARCHAR(500) NULL DEFAULT '/assets/avatars/default-avatar.png',
    role NVARCHAR(50) NOT NULL,
    status NVARCHAR(50) NOT NULL,
    created_at DATETIME2 NOT NULL DEFAULT GETDATE(),
    updated_at DATETIME2 NOT NULL DEFAULT GETDATE()
);

-- Categories (self-reference parent/child)
CREATE TABLE dbo.categories (
    id INT IDENTITY(1,1) PRIMARY KEY,
    name NVARCHAR(255) NOT NULL,
    description NVARCHAR(1000) NULL,
    image NVARCHAR(500) NULL,
    parent_id INT NULL,
    status NVARCHAR(50) NOT NULL,
    created_at DATETIME2 NOT NULL DEFAULT GETDATE(),
    updated_at DATETIME2 NOT NULL DEFAULT GETDATE(),
    CONSTRAINT fk_categories_parent FOREIGN KEY (parent_id) REFERENCES dbo.categories(id)
);

-- Keep category names unique inside same parent
CREATE UNIQUE INDEX ux_categories_parent_name ON dbo.categories(parent_id, name);

-- Website settings (EAV)
CREATE TABLE dbo.website_settings (
    id INT IDENTITY(1,1) PRIMARY KEY,
    name NVARCHAR(255) NOT NULL UNIQUE,
    value NVARCHAR(MAX) NULL,
    created_at DATETIME2 NOT NULL DEFAULT GETDATE(),
    updated_at DATETIME2 NOT NULL DEFAULT GETDATE()
);

-- Products
CREATE TABLE dbo.products (
    id INT IDENTITY(1,1) PRIMARY KEY,
    name NVARCHAR(255) NOT NULL,
    short_description NVARCHAR(500) NULL,
    description NVARCHAR(MAX) NULL,
    price DECIMAL(10,2) NOT NULL,
    original_price DECIMAL(10,2) NULL,
    image NVARCHAR(500) NULL,
    category_id INT NOT NULL,
    status NVARCHAR(50) NOT NULL,
    stock INT NOT NULL,
    sold_count INT NOT NULL DEFAULT 0,
    created_at DATETIME2 NOT NULL DEFAULT GETDATE(),
    updated_at DATETIME2 NOT NULL DEFAULT GETDATE(),
    CONSTRAINT fk_products_category FOREIGN KEY (category_id) REFERENCES dbo.categories(id)
);

-- Cart items
CREATE TABLE dbo.cart_items (
    id INT IDENTITY(1,1) PRIMARY KEY,
    user_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    created_at DATETIME2 NOT NULL DEFAULT GETDATE(),
    updated_at DATETIME2 NOT NULL DEFAULT GETDATE(),
    CONSTRAINT fk_cart_items_user FOREIGN KEY (user_id) REFERENCES dbo.users(id) ON DELETE CASCADE,
    CONSTRAINT fk_cart_items_product FOREIGN KEY (product_id) REFERENCES dbo.products(id) ON DELETE CASCADE,
    CONSTRAINT ux_cart_items_user_product UNIQUE (user_id, product_id)
);

-- Wishlist items
CREATE TABLE dbo.wishlist_items (
    id INT IDENTITY(1,1) PRIMARY KEY,
    user_id INT NOT NULL,
    product_id INT NOT NULL,
    created_at DATETIME2 NOT NULL DEFAULT GETDATE(),
    updated_at DATETIME2 NOT NULL DEFAULT GETDATE(),
    CONSTRAINT fk_wishlist_items_user FOREIGN KEY (user_id) REFERENCES dbo.users(id) ON DELETE CASCADE,
    CONSTRAINT fk_wishlist_items_product FOREIGN KEY (product_id) REFERENCES dbo.products(id) ON DELETE CASCADE,
    CONSTRAINT ux_wishlist_items_user_product UNIQUE (user_id, product_id)
);

-- Orders
CREATE TABLE dbo.orders (
    id INT IDENTITY(1,1) PRIMARY KEY,
    user_id INT NOT NULL,
    status NVARCHAR(50) NOT NULL,
    total DECIMAL(10,2) NOT NULL,
    shipping_address NVARCHAR(500) NOT NULL,
    shipping_phone NVARCHAR(50) NOT NULL,
    shipping_name NVARCHAR(255) NOT NULL,
    notes NVARCHAR(1000) NULL,
    created_at DATETIME2 NOT NULL DEFAULT GETDATE(),
    updated_at DATETIME2 NOT NULL DEFAULT GETDATE(),
    CONSTRAINT fk_orders_user FOREIGN KEY (user_id) REFERENCES dbo.users(id) ON DELETE CASCADE
);

-- Order items
CREATE TABLE dbo.order_items (
    id INT IDENTITY(1,1) PRIMARY KEY,
    order_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    created_at DATETIME2 NOT NULL DEFAULT GETDATE(),
    updated_at DATETIME2 NOT NULL DEFAULT GETDATE(),
    CONSTRAINT fk_order_items_order FOREIGN KEY (order_id) REFERENCES dbo.orders(id) ON DELETE CASCADE,
    CONSTRAINT fk_order_items_product FOREIGN KEY (product_id) REFERENCES dbo.products(id)
);

-- Delivery assignments history (M-M order and delivery users)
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

-- Indexes
CREATE INDEX idx_users_email ON dbo.users(email);
CREATE INDEX idx_categories_parent_id ON dbo.categories(parent_id);
CREATE INDEX idx_products_category_id ON dbo.products(category_id);
CREATE INDEX idx_products_status ON dbo.products(status);
CREATE INDEX idx_products_sold_count ON dbo.products(sold_count);
CREATE INDEX idx_cart_items_user_id ON dbo.cart_items(user_id);
CREATE INDEX idx_cart_items_product_id ON dbo.cart_items(product_id);
CREATE INDEX idx_wishlist_items_user_id ON dbo.wishlist_items(user_id);
CREATE INDEX idx_wishlist_items_product_id ON dbo.wishlist_items(product_id);
CREATE INDEX idx_orders_user_id ON dbo.orders(user_id);
CREATE INDEX idx_orders_status ON dbo.orders(status);
CREATE INDEX idx_order_items_order_id ON dbo.order_items(order_id);
CREATE INDEX idx_order_items_product_id ON dbo.order_items(product_id);
CREATE INDEX idx_order_deliveries_order_id ON dbo.order_deliveries(order_id);
CREATE INDEX idx_order_deliveries_delivery_user_id ON dbo.order_deliveries(delivery_user_id);
CREATE UNIQUE INDEX ux_order_deliveries_active_order
ON dbo.order_deliveries(order_id)
WHERE status = 'shipping' AND released_at IS NULL;

-- Trigger: categories only allow parent + child (no grandchild)
EXEC(N'
CREATE TRIGGER dbo.trg_categories_two_level
ON dbo.categories
AFTER INSERT, UPDATE
AS
BEGIN
    SET NOCOUNT ON;

    IF EXISTS (
        SELECT 1
        FROM inserted i
        WHERE i.parent_id = i.id
    )
    BEGIN
        RAISERROR(''A category cannot be its own parent.'', 16, 1);
        ROLLBACK TRANSACTION;
        RETURN;
    END;

    IF EXISTS (
        SELECT 1
        FROM inserted i
        JOIN dbo.categories p ON i.parent_id = p.id
        WHERE p.parent_id IS NOT NULL
    )
    BEGIN
        RAISERROR(''Only two levels are allowed: parent and child.'', 16, 1);
        ROLLBACK TRANSACTION;
        RETURN;
    END;
END;
');

-- Trigger: products must belong to child categories only
EXEC(N'
CREATE TRIGGER dbo.trg_products_child_category_only
ON dbo.products
AFTER INSERT, UPDATE
AS
BEGIN
    SET NOCOUNT ON;

    IF EXISTS (
        SELECT 1
        FROM inserted i
        LEFT JOIN dbo.categories c ON i.category_id = c.id
        WHERE c.id IS NULL OR c.parent_id IS NULL
    )
    BEGIN
        RAISERROR(''Product category must be a child category.'', 16, 1);
        ROLLBACK TRANSACTION;
        RETURN;
    END;
END;
');

-- Seed data

-- Users
DECLARE @default_avatar NVARCHAR(500) = N'/assets/avatars/default-avatar.png';

INSERT INTO dbo.users (email, hash_password, full_name, avatar, role, status) VALUES
('admin@essentialoils.vn', '5s8k7Xc/+Jn/TYP+x8GtRA==:/5r6KdURUvFo0c6uego65ifezZynv3td4+JffyXefKo=', 'System Admin', @default_avatar, 'admin', 'active'),
('deliver@essentialoils.vn', '5s8k7Xc/+Jn/TYP+x8GtRA==:/5r6KdURUvFo0c6uego65ifezZynv3td4+JffyXefKo=', 'Default Delivery', @default_avatar, 'delivery', 'active'),
('nguyen.an@example.com', '5s8k7Xc/+Jn/TYP+x8GtRA==:/5r6KdURUvFo0c6uego65ifezZynv3td4+JffyXefKo=', 'Nguyen Van An', @default_avatar, 'user', 'active'),
('tran.linh@example.com', '5s8k7Xc/+Jn/TYP+x8GtRA==:/5r6KdURUvFo0c6uego65ifezZynv3td4+JffyXefKo=', 'Tran My Linh', @default_avatar, 'user', 'active'),
('pham.hoang@example.com', '5s8k7Xc/+Jn/TYP+x8GtRA==:/5r6KdURUvFo0c6uego65ifezZynv3td4+JffyXefKo=', 'Pham Duc Hoang', @default_avatar, 'user', 'active'),
('le.ha@example.com', '5s8k7Xc/+Jn/TYP+x8GtRA==:/5r6KdURUvFo0c6uego65ifezZynv3td4+JffyXefKo=', 'Le Thu Ha', @default_avatar, 'user', 'active'),
('do.minh@example.com', '5s8k7Xc/+Jn/TYP+x8GtRA==:/5r6KdURUvFo0c6uego65ifezZynv3td4+JffyXefKo=', 'Do Quang Minh', @default_avatar, 'user', 'active'),
('vu.huyen@example.com', '5s8k7Xc/+Jn/TYP+x8GtRA==:/5r6KdURUvFo0c6uego65ifezZynv3td4+JffyXefKo=', 'Vu Ngoc Huyen', @default_avatar, 'user', 'inactive'),
('bui.khanh@example.com', '5s8k7Xc/+Jn/TYP+x8GtRA==:/5r6KdURUvFo0c6uego65ifezZynv3td4+JffyXefKo=', 'Bui Gia Khanh', @default_avatar, 'user', 'active');

-- Additional users for larger dataset
INSERT INTO dbo.users (email, hash_password, full_name, avatar, role, status) VALUES
('phan.hien@example.com', '5s8k7Xc/+Jn/TYP+x8GtRA==:/5r6KdURUvFo0c6uego65ifezZynv3td4+JffyXefKo=', 'Phan Quoc Hien', @default_avatar, 'user', 'active'),
('hoang.tram@example.com', '5s8k7Xc/+Jn/TYP+x8GtRA==:/5r6KdURUvFo0c6uego65ifezZynv3td4+JffyXefKo=', 'Hoang Ngoc Tram', @default_avatar, 'user', 'active'),
('truong.kiet@example.com', '5s8k7Xc/+Jn/TYP+x8GtRA==:/5r6KdURUvFo0c6uego65ifezZynv3td4+JffyXefKo=', 'Truong Tuan Kiet', @default_avatar, 'user', 'active'),
('mai.quynh@example.com', '5s8k7Xc/+Jn/TYP+x8GtRA==:/5r6KdURUvFo0c6uego65ifezZynv3td4+JffyXefKo=', 'Mai Bao Quynh', @default_avatar, 'user', 'inactive'),
('dang.long@example.com', '5s8k7Xc/+Jn/TYP+x8GtRA==:/5r6KdURUvFo0c6uego65ifezZynv3td4+JffyXefKo=', 'Dang Minh Long', @default_avatar, 'user', 'active'),
('ngo.thao@example.com', '5s8k7Xc/+Jn/TYP+x8GtRA==:/5r6KdURUvFo0c6uego65ifezZynv3td4+JffyXefKo=', 'Ngo Phuong Thao', @default_avatar, 'user', 'active'),
('luu.nam@example.com', '5s8k7Xc/+Jn/TYP+x8GtRA==:/5r6KdURUvFo0c6uego65ifezZynv3td4+JffyXefKo=', 'Luu Hoang Nam', @default_avatar, 'user', 'active'),
('pham.nga@example.com', '5s8k7Xc/+Jn/TYP+x8GtRA==:/5r6KdURUvFo0c6uego65ifezZynv3td4+JffyXefKo=', 'Pham Thu Nga', @default_avatar, 'user', 'active'),
('doan.viet@example.com', '5s8k7Xc/+Jn/TYP+x8GtRA==:/5r6KdURUvFo0c6uego65ifezZynv3td4+JffyXefKo=', 'Doan Quoc Viet', @default_avatar, 'user', 'blocked'),
('vu.mai@example.com', '5s8k7Xc/+Jn/TYP+x8GtRA==:/5r6KdURUvFo0c6uego65ifezZynv3td4+JffyXefKo=', 'Vu Thanh Mai', @default_avatar, 'user', 'active'),
('ly.ha@example.com', '5s8k7Xc/+Jn/TYP+x8GtRA==:/5r6KdURUvFo0c6uego65ifezZynv3td4+JffyXefKo=', 'Ly Minh Ha', @default_avatar, 'user', 'active'),
('tran.dat@example.com', '5s8k7Xc/+Jn/TYP+x8GtRA==:/5r6KdURUvFo0c6uego65ifezZynv3td4+JffyXefKo=', 'Tran Tien Dat', @default_avatar, 'user', 'active');

-- Parent categories (id: 1..5)
INSERT INTO dbo.categories (name, description, image, parent_id, status) VALUES
('Essential Oils', 'Single essential oils from natural sources.', 'https://images.unsplash.com/photo-1608571423539-e951a599af04', NULL, 'active'),
('Diffusers', 'Home and car aroma diffusers.', 'https://images.unsplash.com/photo-1615529182904-14819c35db37', NULL, 'active'),
('Blends', 'Ready-to-use essential oil blends.', 'https://images.unsplash.com/photo-1515377905703-c4788e51af15', NULL, 'active'),
('Accessories', 'Storage and tools for aromatherapy.', 'https://images.unsplash.com/photo-1505576399279-565b52d4ac71', NULL, 'active'),
('Wellness Kits', 'Starter and gift sets.', 'https://images.unsplash.com/photo-1556228578-8c89e6adf883', NULL, 'active');

-- Child categories (id: 6..20)
INSERT INTO dbo.categories (name, description, image, parent_id, status) VALUES
('Floral Oils', 'Soft floral essential oils.', 'https://images.unsplash.com/photo-1471943038886-87c772c31367', 1, 'active'),
('Citrus Oils', 'Fresh citrus essential oils.', 'https://images.unsplash.com/photo-1464965911861-746a04b4bca6', 1, 'active'),
('Herbal Oils', 'Herbal and medicinal aroma oils.', 'https://images.unsplash.com/photo-1514996937319-344454492b37', 1, 'active'),
('Wood and Resin Oils', 'Deep woody and resin notes.', 'https://images.unsplash.com/photo-1611078489935-0cb964de46d6', 1, 'active'),
('Ultrasonic Diffusers', 'Water-based ultrasonic diffusers.', 'https://images.unsplash.com/photo-1582719478250-c89cae4dc85b', 2, 'active'),
('Nebulizing Diffusers', 'Waterless nebulizing diffusers.', 'https://images.unsplash.com/photo-1594035910387-fea47794261f', 2, 'active'),
('Car Diffusers', 'Portable car aroma diffusers.', 'https://images.unsplash.com/photo-1511919884226-fd3cad34687c', 2, 'active'),
('Sleep Blends', 'Blends for deep and stable sleep.', 'https://images.unsplash.com/photo-1511295742362-92c96b0c6abf', 3, 'active'),
('Focus Blends', 'Blends for concentration and productivity.', 'https://images.unsplash.com/photo-1499750310107-5fef28a66643', 3, 'active'),
('Immunity Blends', 'Blends for seasonal support.', 'https://images.unsplash.com/photo-1478145046317-39f10e56b5e9', 3, 'active'),
('Carrier Oils', 'Base oils for topical dilution.', 'https://images.unsplash.com/photo-1514996937319-344454492b37', 4, 'active'),
('Bottles and Roll-ons', 'Empty bottles and roll-on kits.', 'https://images.unsplash.com/photo-1487412720507-e7ab37603c6f', 4, 'active'),
('Storage and Cases', 'Wood boxes and carrying cases.', 'https://images.unsplash.com/photo-1522335789203-aabd1fc54bc9', 4, 'active'),
('Starter Kits', 'Aromatherapy starter bundles.', 'https://images.unsplash.com/photo-1556228578-8c89e6adf883', 5, 'active'),
('Gift Sets', 'Curated gift boxes.', 'https://images.unsplash.com/photo-1549465220-1a8b9238cd48', 5, 'active');

-- Verified image links (HTTP 200 checked on 2026-02-24)
DECLARE @img_01 NVARCHAR(500) = N'https://images.pexels.com/photos/2235323/pexels-photo-2235323.png?cs=srgb&dl=pexels-ma-minh-269866-2235323.jpg&fm=jpg';
DECLARE @img_02 NVARCHAR(500) = N'https://images.pexels.com/photos/7797109/pexels-photo-7797109.jpeg?cs=srgb&dl=pexels-alesiakozik-7797109.jpg&fm=jpg';
DECLARE @img_03 NVARCHAR(500) = N'https://images.pexels.com/photos/6914332/pexels-photo-6914332.jpeg?cs=srgb&dl=pexels-eva-bronzini-6914332.jpg&fm=jpg';
DECLARE @img_04 NVARCHAR(500) = N'https://images.pexels.com/photos/6914334/pexels-photo-6914334.jpeg?cs=srgb&dl=pexels-eva-bronzini-6914334.jpg&fm=jpg';
DECLARE @img_05 NVARCHAR(500) = N'https://images.pexels.com/photos/6694192/pexels-photo-6694192.jpeg?cs=srgb&dl=pexels-tara-winstead-6694192.jpg&fm=jpg';
DECLARE @img_06 NVARCHAR(500) = N'https://images.pexels.com/photos/6693955/pexels-photo-6693955.jpeg?cs=srgb&dl=pexels-tara-winstead-6693955.jpg&fm=jpg';
DECLARE @img_07 NVARCHAR(500) = N'https://images.pexels.com/photos/8852941/pexels-photo-8852941.jpeg?cs=srgb&dl=pexels-doterra-international-llc-8852941.jpg&fm=jpg';
DECLARE @img_08 NVARCHAR(500) = N'https://images.pexels.com/photos/18689585/pexels-photo-18689585.jpeg?cs=srgb&dl=pexels-doterra-international-llc-18689585.jpg&fm=jpg';
DECLARE @img_09 NVARCHAR(500) = N'https://images.pexels.com/photos/6694208/pexels-photo-6694208.jpeg?cs=srgb&dl=pexels-tara-winstead-6694208.jpg&fm=jpg';
DECLARE @img_10 NVARCHAR(500) = N'https://images.pexels.com/photos/28779355/pexels-photo-28779355.jpeg?cs=srgb&dl=pexels-aadrea-essentials-1928103839-28779355.jpg&fm=jpg';
DECLARE @img_11 NVARCHAR(500) = N'https://images.pexels.com/photos/28779399/pexels-photo-28779399.jpeg?cs=srgb&dl=pexels-aadrea-essentials-1928103839-28779399.jpg&fm=jpg';
DECLARE @img_12 NVARCHAR(500) = N'https://images.pexels.com/photos/27768630/pexels-photo-27768630.jpeg?cs=srgb&dl=pexels-umarali07-27768630.jpg&fm=jpg';
DECLARE @img_13 NVARCHAR(500) = N'https://images.pexels.com/photos/30595024/pexels-photo-30595024.jpeg?cs=srgb&dl=pexels-gaeahealthco-30595024.jpg&fm=jpg';

-- Normalize category images to essential-oil related photos
UPDATE dbo.categories
SET image = CASE id
    WHEN 1 THEN @img_01
    WHEN 2 THEN @img_09
    WHEN 3 THEN @img_02
    WHEN 4 THEN @img_10
    WHEN 5 THEN @img_13
    WHEN 6 THEN @img_02
    WHEN 7 THEN @img_05
    WHEN 8 THEN @img_06
    WHEN 9 THEN @img_08
    WHEN 10 THEN @img_09
    WHEN 11 THEN @img_12
    WHEN 12 THEN @img_11
    WHEN 13 THEN @img_03
    WHEN 14 THEN @img_04
    WHEN 15 THEN @img_07
    WHEN 16 THEN @img_10
    WHEN 17 THEN @img_11
    WHEN 18 THEN @img_12
    WHEN 19 THEN @img_13
    WHEN 20 THEN @img_01
    ELSE image
END;

-- Products (all category_id are child categories only: 6..20)
INSERT INTO dbo.products (name, short_description, description, price, original_price, image, category_id, status, stock, sold_count) VALUES
('Lavender Essential Oil 10ml', 'Relaxing floral aroma for evening routine.', 'Steam-distilled lavender for calming and bedtime rituals.', 189000, 229000, 'https://images.unsplash.com/photo-1522335789203-aabd1fc54bc9', 6, 'active', 140, 220),
('Roman Chamomile Oil 10ml', 'Sweet floral profile for stress relief.', 'Premium chamomile oil for diffuser or diluted topical use.', 245000, 289000, 'https://images.unsplash.com/photo-1515377905703-c4788e51af15', 6, 'active', 90, 130),
('Ylang Ylang Oil 10ml', 'Warm floral scent for mood balance.', 'Can be blended with citrus oils for a bright profile.', 209000, 249000, 'https://images.unsplash.com/photo-1471943038886-87c772c31367', 6, 'active', 85, 95),
('Geranium Oil 10ml', 'Floral-herbal scent for skin care blend.', 'Popular in beauty blends and body oils.', 198000, 238000, 'https://images.unsplash.com/photo-1501004318641-b39e6451bec6', 6, 'active', 78, 88),
('Sweet Orange Oil 10ml', 'Fresh citrus scent for uplifting mood.', 'Cold-pressed orange peel with bright top note.', 149000, 179000, 'https://images.unsplash.com/photo-1464965911861-746a04b4bca6', 7, 'active', 200, 340),
('Lemon Oil 10ml', 'Clean citrus scent for daily freshness.', 'Great for office diffusion and odor control.', 145000, 175000, 'https://images.unsplash.com/photo-1473363146913-e64be5f6f6c2', 7, 'active', 185, 301),
('Bergamot Oil 10ml', 'Balanced citrus-floral aroma.', 'Well-loved in anti-stress and sleep blends.', 179000, 219000, 'https://images.unsplash.com/photo-1502741338009-cac2772e18bc', 7, 'active', 120, 180),
('Grapefruit Oil 10ml', 'Sparkling citrus profile for morning use.', 'Can be mixed with peppermint for energizing blend.', 159000, 195000, 'https://images.unsplash.com/photo-1567306226416-28f0efdc88ce', 7, 'active', 110, 142),
('Tea Tree Oil 10ml', 'Fresh herbal scent for cleansing routines.', 'Australian tea tree oil with high terpinen-4-ol.', 169000, 205000, 'https://images.unsplash.com/photo-1514996937319-344454492b37', 8, 'active', 160, 260),
('Peppermint Oil 10ml', 'Cooling herbal note for focus and energy.', 'Use with carrier oil for temples and neck massage.', 165000, 199000, 'https://images.unsplash.com/photo-1628557044797-f21a177c37ec', 8, 'active', 170, 290),
('Eucalyptus Globulus 10ml', 'Fresh camphor aroma for breathing comfort.', 'A classic oil for steam inhalation and diffusion.', 162000, 198000, 'https://images.unsplash.com/photo-1594035910387-fea47794261f', 8, 'active', 150, 244),
('Rosemary Cineole 10ml', 'Sharp herbal tone for concentration.', 'Often used in focus and scalp massage blends.', 171000, 209000, 'https://images.unsplash.com/photo-1515446134809-993c501ca304', 8, 'active', 105, 120),
('Cedarwood Atlas 10ml', 'Warm woody aroma for grounding.', 'Pairs well with lavender and bergamot.', 189000, 229000, 'https://images.unsplash.com/photo-1611078489935-0cb964de46d6', 9, 'active', 96, 98),
('Frankincense Oil 10ml', 'Resinous deep note for meditation.', 'Top choice for premium spiritual blends.', 289000, 339000, 'https://images.unsplash.com/photo-1505576399279-565b52d4ac71', 9, 'active', 70, 84),
('Sandalwood Blend 10ml', 'Soft woody profile with creamy base.', 'Sustainable sandalwood-inspired blend.', 319000, 369000, 'https://images.unsplash.com/photo-1487412720507-e7ab37603c6f', 9, 'active', 66, 61),
('Myrrh Oil 10ml', 'Rich resin aroma for evening rituals.', 'Used in low-ratio blends due to strong depth.', 275000, 325000, 'https://images.unsplash.com/photo-1608571423539-e951a599af04', 9, 'active', 54, 47),
('Ultrasonic Diffuser 200ml - White', 'Compact diffuser for bedroom and office.', 'Auto shut-off, 7-color LED, 8-hour runtime.', 690000, 790000, 'https://images.unsplash.com/photo-1582719478250-c89cae4dc85b', 10, 'active', 75, 112),
('Ultrasonic Diffuser 300ml - Wood Grain', 'Balanced mist output with timer modes.', 'Modern wood-grain design fits living room setup.', 820000, 950000, 'https://images.unsplash.com/photo-1615529182904-14819c35db37', 10, 'active', 60, 98),
('Ultrasonic Diffuser 500ml - Black', 'Large capacity for all-night operation.', 'Recommended for spaces up to 30 square meters.', 990000, 1150000, 'https://images.unsplash.com/photo-1505576399279-565b52d4ac71', 10, 'active', 42, 65),
('Nebulizing Diffuser Pro', 'Waterless diffuser with pure aroma output.', 'Covers large spaces with adjustable intensity.', 1890000, 2190000, 'https://images.unsplash.com/photo-1594035910387-fea47794261f', 11, 'active', 25, 39),
('Nebulizing Diffuser Compact', 'Small-size nebulizer for focused areas.', 'Ideal for office desk and single room use.', 1390000, 1590000, 'https://images.unsplash.com/photo-1611078489935-0cb964de46d6', 11, 'active', 28, 44),
('Car Diffuser USB Type-C', 'Portable diffuser for daily commute.', 'Fits cup holder, low-noise operation.', 390000, 460000, 'https://images.unsplash.com/photo-1511919884226-fd3cad34687c', 12, 'active', 120, 190),
('Car Diffuser Vent Clip', 'Clip-on aroma diffuser for AC vent.', 'No water needed, easy cartridge refill.', 220000, 270000, 'https://images.unsplash.com/photo-1493238792000-8113da705763', 12, 'active', 150, 210),
('Sleep Blend Deep Calm 10ml', 'Lavender, cedarwood and chamomile blend.', 'Formulated for bedtime wind-down routine.', 219000, 259000, 'https://images.unsplash.com/photo-1511295742362-92c96b0c6abf', 13, 'active', 140, 265),
('Sleep Blend Night Reset 10ml', 'Soft floral blend for better sleep quality.', 'Use 30 minutes before bedtime.', 229000, 269000, 'https://images.unsplash.com/photo-1478145046317-39f10e56b5e9', 13, 'active', 132, 221),
('Focus Blend Work Mode 10ml', 'Peppermint, rosemary and lemon blend.', 'Support alertness during study and work.', 215000, 255000, 'https://images.unsplash.com/photo-1499750310107-5fef28a66643', 14, 'active', 118, 174),
('Focus Blend Clear Mind 10ml', 'Balanced herbal-citrus profile.', 'Designed for meeting and productivity blocks.', 212000, 249000, 'https://images.unsplash.com/photo-1517842645767-c639042777db', 14, 'active', 110, 165),
('Immunity Blend Shield 10ml', 'Tea tree, eucalyptus and lemon blend.', 'Popular during seasonal weather changes.', 235000, 279000, 'https://images.unsplash.com/photo-1478145046317-39f10e56b5e9', 15, 'active', 145, 187),
('Immunity Blend Air Guard 10ml', 'Fresh clean blend for home use.', 'Use in diffuser in living room and office.', 239000, 289000, 'https://images.unsplash.com/photo-1514996937319-344454492b37', 15, 'active', 137, 170),
('Jojoba Carrier Oil 100ml', 'Light carrier oil for sensitive skin.', 'Cold-pressed jojoba for dilution and massage.', 199000, 239000, 'https://images.unsplash.com/photo-1505576399279-565b52d4ac71', 16, 'active', 160, 206),
('Sweet Almond Carrier Oil 100ml', 'Soft texture carrier oil for body blends.', 'High vitamin E profile and easy absorption.', 179000, 219000, 'https://images.unsplash.com/photo-1490474418585-ba9bad8fd0ea', 16, 'active', 175, 224),
('Fractionated Coconut Oil 100ml', 'Odorless carrier oil for roll-ons.', 'Stable shelf life for custom blend making.', 169000, 209000, 'https://images.unsplash.com/photo-1466637574441-749b8f19452f', 16, 'active', 168, 231),
('Amber Glass Bottle 10ml (Pack 6)', 'UV-protected empty bottles.', 'Leak-proof caps suitable for custom mixes.', 129000, 159000, 'https://images.unsplash.com/photo-1487412720507-e7ab37603c6f', 17, 'active', 210, 310),
('Roll-on Bottle Kit 10ml (Pack 6)', 'Steel roller balls and labels included.', 'Ideal for personal perfume and wellness oils.', 149000, 179000, 'https://images.unsplash.com/photo-1470337458703-46ad1756a187', 17, 'active', 195, 275),
('Wood Storage Box 24 Bottles', 'Bamboo box for organizing oil collection.', 'Fits standard 5ml to 15ml bottles.', 329000, 389000, 'https://images.unsplash.com/photo-1522335789203-aabd1fc54bc9', 18, 'active', 72, 101),
('Travel Case 30 Bottles', 'Shock-resistant travel organizer.', 'Compact design for workshop and trips.', 359000, 429000, 'https://images.unsplash.com/photo-1542838132-92c53300491e', 18, 'active', 65, 89),
('Beginner Aromatherapy Kit', '6 oils + mini diffuser starter combo.', 'Best-selling entry kit for new users.', 1190000, 1390000, 'https://images.unsplash.com/photo-1556228578-8c89e6adf883', 19, 'active', 55, 97),
('Home Wellness Starter Kit', '8 oils + guidebook + accessories.', 'Designed for family daily routines.', 1590000, 1850000, 'https://images.unsplash.com/photo-1521572163474-6864f9cf17ab', 19, 'active', 44, 63),
('Premium Relax Gift Set', 'Gift box with floral oils and diffuser.', 'Ready-to-gift package for special occasions.', 1890000, 2190000, 'https://images.unsplash.com/photo-1549465220-1a8b9238cd48', 20, 'active', 38, 58),
('Seasonal Care Gift Set', 'Immunity blend set + carrier oils.', 'A practical gift for family wellness.', 1690000, 1990000, 'https://images.unsplash.com/photo-1519681393784-d120267933ba', 20, 'active', 40, 52);

-- Additional products for larger dataset (id continues from 41+)
INSERT INTO dbo.products (name, short_description, description, price, original_price, image, category_id, status, stock, sold_count) VALUES
('Jasmine Absolute 5ml', 'Intense floral note for premium blends.', 'Concentrated floral profile often used in evening diffuser recipes.', 349000, 399000, @img_02, 6, 'active', 52, 43),
('Neroli Oil 5ml', 'Citrus blossom aroma with gentle sweetness.', 'Popular in relaxation blends and natural perfume routines.', 389000, 439000, @img_02, 6, 'active', 48, 35),
('Mandarin Oil 10ml', 'Soft citrus scent for family use.', 'Milder citrus profile suitable for bedtime diffuser routines.', 169000, 209000, @img_05, 7, 'active', 132, 96),
('Lime Oil 10ml', 'Sharp and fresh citrus top note.', 'Works well for morning energy and room refresh blends.', 159000, 199000, @img_05, 7, 'active', 140, 88),
('Clary Sage Oil 10ml', 'Herbal-floral aroma for calming balance.', 'Often mixed with lavender and bergamot for evening use.', 219000, 259000, @img_06, 8, 'active', 96, 72),
('Basil Oil 10ml', 'Green herbal scent for focus sessions.', 'A common choice in concentration and work-mode recipes.', 179000, 219000, @img_06, 8, 'inactive', 84, 55),
('Patchouli Oil 10ml', 'Earthy deep note for grounding blends.', 'Pairs with citrus and floral oils for long-lasting scent.', 229000, 269000, @img_08, 9, 'active', 74, 62),
('Hinoki Wood Oil 10ml', 'Clean woody profile inspired by forest scent.', 'Ideal for spa and meditation atmospheres.', 299000, 349000, @img_08, 9, 'active', 61, 40),
('Ultrasonic Diffuser 120ml - Mini', 'Compact size for desk setup.', 'Silent mode and soft ambient light for work tables.', 520000, 620000, @img_09, 10, 'active', 93, 108),
('Ultrasonic Diffuser 400ml - Ceramic', 'Ceramic shell with low-noise mist.', 'Suitable for living rooms and studio apartments.', 980000, 1130000, @img_09, 10, 'active', 47, 51),
('Nebulizing Diffuser Glass Edition', 'Premium glass body with precise output.', 'Designed for high purity aroma without water.', 2150000, 2450000, @img_12, 11, 'active', 22, 27),
('Nebulizing Diffuser Travel', 'Portable battery-powered nebulizer.', 'Great for short trips and personal workspace use.', 1290000, 1490000, @img_12, 11, 'draft', 34, 19),
('Car Diffuser Magnetic Mount', 'Stable mount for dashboard placement.', 'Leak-resistant design for bumpy road conditions.', 340000, 390000, @img_11, 12, 'active', 142, 126),
('Car Diffuser Smart Timer', 'Auto timer with dual mist level.', 'Helps control scent intensity during long drives.', 460000, 530000, @img_11, 12, 'active', 116, 84),
('Sleep Blend Midnight Calm 10ml', 'Chamomile-lavender blend for bedtime.', 'Formulated for deep unwind after long workdays.', 239000, 279000, @img_03, 13, 'active', 124, 143),
('Focus Blend Brain Boost 10ml', 'Rosemary, lemon and basil blend.', 'Useful for study blocks and long meeting sessions.', 225000, 265000, @img_04, 14, 'active', 109, 121),
('Immunity Blend Fresh Shield 10ml', 'Eucalyptus-forward clean aroma profile.', 'Recommended for seasonal room diffusion.', 245000, 289000, @img_07, 15, 'active', 118, 136),
('Argan Carrier Oil 100ml', 'Silky carrier oil for skin routines.', 'Cold-pressed argan suitable for premium blends.', 269000, 319000, @img_10, 16, 'active', 88, 75),
('Travel Roller Bottle Set (Pack 12)', 'Portable roll-on set with labels.', 'Convenient for personal blend sharing and travel use.', 199000, 239000, @img_11, 17, 'active', 176, 149),
('Deluxe Wooden Oil Box 36 Slots', 'Large storage box for extensive collection.', 'Protects bottles from light and keeps setup organized.', 499000, 579000, @img_12, 18, 'active', 58, 46);

-- Overwrite product description with detailed Markdown content for demo
DECLARE @product_description_template NVARCHAR(MAX) = N'# {{PRODUCT_NAME}}

## Overview
{{SHORT_DESCRIPTION}}

This product is selected for everyday aromatherapy, home wellness, and lifestyle routines.
The content below is intentionally formatted in Markdown so the frontend can render a rich product detail page.

## Key Features
- Carefully selected ingredients with consistent aroma performance.
- Protective packaging to reduce light exposure and oxidation.
- Suitable for standalone use or blending with other products in the catalog.
- Works well for personal use, family routines, and gift occasions.

## How To Use
1. Read the label and check expiration date before first use.
2. Start with a small amount, then adjust based on your preference.
3. For topical use, dilute with a carrier oil at an appropriate ratio.
4. For diffuser use, clean the diffuser regularly to keep scent quality stable.
5. Stop use if irritation occurs and consult a qualified professional when needed.

## Suggested Blends
| Goal | Blend Suggestion |
|---|---|
| Evening relaxation | Lavender + Cedarwood + Chamomile |
| Better focus | Peppermint + Rosemary + Lemon |
| Air freshness | Eucalyptus + Tea Tree + Sweet Orange |

## Storage
- Keep in a cool, dry place away from direct sunlight and heat.
- Close the cap tightly after each use.
- Keep out of reach of children and pets.

## Safety Notes
- This product is not a medicine and does not replace medical treatment.
- Avoid direct contact with eyes, mucous membranes, or broken skin.
- Pregnant or breastfeeding users, and people with medical conditions, should consult a professional before use.

## FAQ
### Can I use this product every day?
Yes. Start with moderate frequency and adjust based on your personal response.

### Is this suitable for beginners?
Yes. Start with a small amount and follow the usage guidance above for safe and effective use.
';

UPDATE dbo.products
SET description =
    REPLACE(
        REPLACE(@product_description_template, N'{{PRODUCT_NAME}}', name),
        N'{{SHORT_DESCRIPTION}}',
        ISNULL(short_description, N'High-quality aromatherapy product designed for daily use.')
    );

-- Normalize product images by child category (all links are essential-oil niche)
UPDATE dbo.products
SET image = CASE category_id
    WHEN 6 THEN @img_02
    WHEN 7 THEN @img_05
    WHEN 8 THEN @img_06
    WHEN 9 THEN @img_08
    WHEN 10 THEN @img_09
    WHEN 11 THEN @img_12
    WHEN 12 THEN @img_11
    WHEN 13 THEN @img_03
    WHEN 14 THEN @img_04
    WHEN 15 THEN @img_07
    WHEN 16 THEN @img_10
    WHEN 17 THEN @img_11
    WHEN 18 THEN @img_12
    WHEN 19 THEN @img_13
    WHEN 20 THEN @img_01
    ELSE @img_01
END;

-- Cart items
INSERT INTO dbo.cart_items (user_id, product_id, quantity) VALUES
(2, 1, 2),
(2, 17, 1),
(3, 24, 1),
(3, 30, 2),
(4, 22, 1),
(5, 36, 1),
(6, 5, 3),
(8, 39, 1);

-- Additional cart items
INSERT INTO dbo.cart_items (user_id, product_id, quantity) VALUES
(9, 41, 1),
(9, 45, 2),
(10, 47, 1),
(10, 52, 1),
(11, 54, 2),
(12, 56, 1),
(13, 58, 1),
(14, 43, 3),
(15, 60, 1),
(16, 50, 1),
(17, 49, 2),
(18, 57, 1),
(19, 46, 1),
(20, 55, 2);

-- Wishlist items
INSERT INTO dbo.wishlist_items (user_id, product_id) VALUES
(2, 20),
(2, 40),
(3, 14),
(3, 37),
(4, 33),
(4, 38),
(5, 24),
(5, 35),
(6, 18),
(8, 39);

-- Additional wishlist items
INSERT INTO dbo.wishlist_items (user_id, product_id) VALUES
(9, 42),
(9, 59),
(10, 44),
(10, 53),
(11, 57),
(12, 60),
(13, 48),
(14, 52),
(15, 55),
(16, 41),
(17, 58),
(18, 43),
(19, 56),
(20, 54);

-- Orders
INSERT INTO dbo.orders (user_id, status, total, shipping_address, shipping_phone, shipping_name, notes) VALUES
(2, 'completed', 1068000, '12 Nguyen Hue, District 1, Ho Chi Minh City', '0901234567', 'Nguyen Van An', 'Call before delivery.'),
(3, 'shipping', 398000, '55 Kim Ma, Ba Dinh, Ha Noi', '0912345678', 'Tran My Linh', ''),
(4, 'pending', 1590000, '198 Le Duan, Hai Chau, Da Nang', '0933456789', 'Pham Duc Hoang', 'Deliver after 18:00.'),
(5, 'pending', 716000, '24 Tran Phu, Nha Trang, Khanh Hoa', '0944567890', 'Le Thu Ha', ''),
(6, 'completed', 1890000, '88 Vo Van Kiet, Ninh Kieu, Can Tho', '0955678901', 'Do Quang Minh', 'Gift wrap requested.'),
(2, 'cancelled', 390000, '12 Nguyen Hue, District 1, Ho Chi Minh City', '0901234567', 'Nguyen Van An', 'Customer changed plan.'),
(8, 'completed', 2389000, '45 Le Loi, Hue City, Thua Thien Hue', '0966789012', 'Bui Gia Khanh', ''),
(3, 'shipping', 458000, '55 Kim Ma, Ba Dinh, Ha Noi', '0912345678', 'Tran My Linh', 'Leave at reception if absent.');

-- Additional orders (id continues from 9+)
INSERT INTO dbo.orders (user_id, status, total, shipping_address, shipping_phone, shipping_name, notes) VALUES
(9, 'pending', 738000, '101 Nguyen Thi Minh Khai, District 3, Ho Chi Minh City', '0977000001', 'Phan Quoc Hien', ''),
(10, 'processing', 980000, '32 Tran Hung Dao, Ninh Kieu, Can Tho', '0977000002', 'Hoang Ngoc Tram', 'Please call when arriving.'),
(11, 'shipping', 2470000, '88 Le Loi, Hai Chau, Da Nang', '0977000003', 'Truong Tuan Kiet', ''),
(12, 'cancelled', 225000, '16 Hai Ba Trung, Vung Tau', '0977000004', 'Mai Bao Quynh', 'Customer requested cancellation.'),
(13, 'completed', 1218000, '57 Quang Trung, Quy Nhon, Binh Dinh', '0977000005', 'Dang Minh Long', ''),
(14, 'completed', 1590000, '22 Dong Da, Nha Trang, Khanh Hoa', '0977000006', 'Ngo Phuong Thao', 'Gift note included.'),
(15, 'pending', 438000, '91 Dien Bien Phu, Hue City', '0977000007', 'Luu Hoang Nam', ''),
(16, 'shipping', 499000, '11 Nguyen Van Cu, Hai Phong', '0977000008', 'Pham Thu Nga', ''),
(17, 'returned', 1290000, '73 Cach Mang Thang 8, District 10, Ho Chi Minh City', '0977000009', 'Doan Quoc Viet', 'Return requested after delivery.'),
(18, 'completed', 828000, '205 Bach Dang, Da Nang', '0977000010', 'Vu Thanh Mai', ''),
(19, 'pending', 245000, '64 Phan Chu Trinh, Pleiku, Gia Lai', '0977000011', 'Ly Minh Ha', ''),
(20, 'completed', 1990000, '130 Hung Vuong, Buon Ma Thuot, Dak Lak', '0977000012', 'Tran Tien Dat', 'Weekend delivery preferred.');

-- Order items
INSERT INTO dbo.order_items (order_id, product_id, quantity, price) VALUES
(1, 1, 2, 189000),
(1, 17, 1, 690000),
(2, 5, 1, 149000),
(2, 30, 1, 199000),
(2, 33, 1, 50000),
(3, 38, 1, 1590000),
(4, 22, 1, 390000),
(4, 34, 2, 163000),
(5, 39, 1, 1890000),
(6, 22, 1, 390000),
(7, 40, 1, 1690000),
(7, 24, 1, 229000),
(7, 30, 2, 235000),
(8, 29, 1, 179000),
(8, 33, 1, 129000),
(8, 2, 1, 150000);

-- Additional order items for orders 9..20
INSERT INTO dbo.order_items (order_id, product_id, quantity, price) VALUES
(9, 41, 1, 349000),
(9, 45, 1, 219000),
(9, 43, 1, 169000),
(10, 50, 1, 980000),
(11, 51, 1, 2150000),
(11, 57, 1, 245000),
(11, 60, 1, 499000),
(12, 56, 1, 225000),
(13, 49, 1, 520000),
(13, 52, 1, 1290000),
(14, 38, 1, 1590000),
(15, 54, 1, 219000),
(15, 53, 1, 219000),
(16, 60, 1, 499000),
(17, 52, 1, 1290000),
(18, 41, 1, 349000),
(18, 44, 1, 159000),
(18, 45, 1, 179000),
(18, 33, 1, 129000),
(19, 57, 1, 245000),
(20, 40, 1, 1690000),
(20, 33, 1, 129000),
(20, 22, 1, 390000);

-- Massive synthetic seed data for stress testing / pagination demos

-- +300 users
;WITH n AS (
    SELECT TOP (300) ROW_NUMBER() OVER (ORDER BY (SELECT NULL)) AS n
    FROM sys.all_objects
)
INSERT INTO dbo.users (email, hash_password, full_name, avatar, role, status)
SELECT
    CONCAT('seed.user', n.n, '@example.com'),
    '5s8k7Xc/+Jn/TYP+x8GtRA==:/5r6KdURUvFo0c6uego65ifezZynv3td4+JffyXefKo=',
    CONCAT('Seed User ', n.n),
    @default_avatar,
    'user',
    CASE
        WHEN n.n % 29 = 0 THEN 'blocked'
        WHEN n.n % 17 = 0 THEN 'inactive'
        ELSE 'active'
    END
FROM n;

-- +240 products (category_id cycles through child categories 6..20)
;WITH n AS (
    SELECT TOP (240) ROW_NUMBER() OVER (ORDER BY (SELECT NULL)) AS n
    FROM sys.all_objects a
    CROSS JOIN sys.all_objects b
)
INSERT INTO dbo.products (name, short_description, description, price, original_price, image, category_id, status, stock, sold_count)
SELECT
    CONCAT('Seed Product ', n.n),
    CONCAT('Synthetic short description #', n.n),
    CONCAT('Synthetic product for load test and pagination demo. Item #', n.n, '.'),
    CAST(99000 + (n.n * 3500 % 1200000) AS DECIMAL(10,2)),
    CAST(129000 + (n.n * 4200 % 1300000) AS DECIMAL(10,2)),
    CASE ((n.n - 1) % 13) + 1
        WHEN 1 THEN @img_01
        WHEN 2 THEN @img_02
        WHEN 3 THEN @img_03
        WHEN 4 THEN @img_04
        WHEN 5 THEN @img_05
        WHEN 6 THEN @img_06
        WHEN 7 THEN @img_07
        WHEN 8 THEN @img_08
        WHEN 9 THEN @img_09
        WHEN 10 THEN @img_10
        WHEN 11 THEN @img_11
        WHEN 12 THEN @img_12
        ELSE @img_13
    END,
    6 + ((n.n - 1) % 15),
    CASE
        WHEN n.n % 21 = 0 THEN 'draft'
        WHEN n.n % 10 = 0 THEN 'inactive'
        ELSE 'active'
    END,
    20 + (n.n % 500),
    n.n % 350
FROM n;

-- +600 cart items from synthetic users/products
;WITH su AS (
    SELECT id AS user_id, ROW_NUMBER() OVER (ORDER BY id) AS rn
    FROM dbo.users
    WHERE email LIKE 'seed.user%@example.com'
),
sp AS (
    SELECT id AS product_id, ROW_NUMBER() OVER (ORDER BY id) AS rn
    FROM dbo.products
),
spc AS (
    SELECT COUNT(*) AS cnt FROM sp
)
INSERT INTO dbo.cart_items (user_id, product_id, quantity)
SELECT su.user_id, p1.product_id, 1 + (su.rn % 4)
FROM su
CROSS JOIN spc
JOIN sp p1 ON p1.rn = ((su.rn * 7 - 1) % spc.cnt) + 1
UNION ALL
SELECT su.user_id, p2.product_id, 1 + (su.rn % 3)
FROM su
CROSS JOIN spc
JOIN sp p2 ON p2.rn = ((su.rn * 11 + 4) % spc.cnt) + 1;

-- +600 wishlist items from synthetic users/products
;WITH su AS (
    SELECT id AS user_id, ROW_NUMBER() OVER (ORDER BY id) AS rn
    FROM dbo.users
    WHERE email LIKE 'seed.user%@example.com'
),
sp AS (
    SELECT id AS product_id, ROW_NUMBER() OVER (ORDER BY id) AS rn
    FROM dbo.products
),
spc AS (
    SELECT COUNT(*) AS cnt FROM sp
)
INSERT INTO dbo.wishlist_items (user_id, product_id)
SELECT su.user_id, p1.product_id
FROM su
CROSS JOIN spc
JOIN sp p1 ON p1.rn = ((su.rn * 13 - 1) % spc.cnt) + 1
UNION ALL
SELECT su.user_id, p2.product_id
FROM su
CROSS JOIN spc
JOIN sp p2 ON p2.rn = ((su.rn * 17 + 2) % spc.cnt) + 1;

-- +500 orders
;WITH nums AS (
    SELECT TOP (500) ROW_NUMBER() OVER (ORDER BY (SELECT NULL)) AS n
    FROM sys.all_objects a
    CROSS JOIN sys.all_objects b
),
u AS (
    SELECT id, full_name, ROW_NUMBER() OVER (ORDER BY id) AS rn
    FROM dbo.users
    WHERE role = 'user'
),
uc AS (
    SELECT COUNT(*) AS cnt FROM u
)
INSERT INTO dbo.orders (user_id, status, total, shipping_address, shipping_phone, shipping_name, notes)
SELECT
    u.id,
    CASE
        WHEN nums.n % 9 = 0 THEN 'cancelled'
        WHEN nums.n % 7 = 0 THEN 'shipping'
        WHEN nums.n % 5 = 0 THEN 'processing'
        WHEN nums.n % 11 = 0 THEN 'returned'
        ELSE 'completed'
    END,
    CAST(180000 + (nums.n * 53000 % 3200000) AS DECIMAL(10,2)),
    CONCAT(nums.n, ' Seed Street, District ', (nums.n % 12) + 1, ', Ho Chi Minh City'),
    CONCAT('09', RIGHT(CONCAT('00000000', CAST(100000 + nums.n AS VARCHAR(10))), 8)),
    u.full_name,
    CONCAT('[seed-bulk]#', nums.n)
FROM nums
CROSS JOIN uc
JOIN u ON u.rn = ((nums.n - 1) % uc.cnt) + 1;

-- +1000 order items (2 items per generated order)
;WITH so AS (
    SELECT id AS order_id, ROW_NUMBER() OVER (ORDER BY id) AS rn
    FROM dbo.orders
    WHERE notes LIKE '[[]seed-bulk]#%'
),
sp AS (
    SELECT id AS product_id, price, ROW_NUMBER() OVER (ORDER BY id) AS rn
    FROM dbo.products
),
spc AS (
    SELECT COUNT(*) AS cnt FROM sp
)
INSERT INTO dbo.order_items (order_id, product_id, quantity, price)
SELECT so.order_id, p1.product_id, 1 + (so.rn % 3), p1.price
FROM so
CROSS JOIN spc
JOIN sp p1 ON p1.rn = ((so.rn * 19 - 1) % spc.cnt) + 1
UNION ALL
SELECT so.order_id, p2.product_id, 1 + (so.rn % 2), p2.price
FROM so
CROSS JOIN spc
JOIN sp p2 ON p2.rn = ((so.rn * 23 - 1) % spc.cnt) + 1;

-- Website settings
INSERT INTO dbo.website_settings (name, value) VALUES
('brand.title', N'Essential Oil Store'),
('brand.description', N'Premium essential oils and aromatherapy products for modern daily wellness.'),
('brand.logo_text', N'ESSENTIAL OIL'),
('support.phone', N'1900 6868'),
('support.email', N'support@essentialoils.vn'),
('support.facebook_url', N'https://facebook.com/essentialoils.vn'),
('support.zalo_url', N'https://zalo.me/19006868'),
('shipping.default_eta_days', N'2-4'),
('policies.privacy_text', N'We only collect information required for order processing, shipping, and customer support.'),
('policies.terms_text', N'Products are for wellness support only and are not a substitute for medical treatment.');

-- Long markdown policy content for demo rendering
UPDATE dbo.website_settings
SET value = N'# Privacy Policy

## 1. Data We Collect
We collect the minimum data required to process orders and support customers:
- Name, phone number, email address, and shipping address.
- Order history, order status, and customer support interactions.
- Basic technical data during website usage (device, browser, and required cookies).

## 2. Purpose of Data Processing
Your data is used to:
1. Confirm, process, ship, and reconcile orders.
2. Provide after-sales support, warranty, and return handling.
3. Improve product quality, website usability, and service performance.
4. Fulfill legal obligations when valid requests are received from authorities.

## 3. Cookies and Tracking Technologies
- Required cookies: session login and shopping cart functionality.
- Analytics cookies: website performance and usability analysis.
- You can manage cookie preferences in your browser, but some features may not work fully if disabled.

## 4. Data Sharing With Third Parties
We only share data when necessary with:
- Shipping partners for order delivery.
- Payment partners for transaction processing.
- Authorized infrastructure/service partners under confidentiality obligations.

We **do not sell personal data** to third parties for commercial purposes.

## 5. Data Protection
- We apply technical and organizational controls to protect personal information.
- Internal access is limited by role and business need.
- Security controls are reviewed and improved on a regular basis.

## 6. Data Retention
Data is retained only for as long as needed for order processing, customer support, transaction reconciliation, and legal compliance.

## 7. Your Rights
You may request to:
- Access, correct, or update your personal information.
- Delete data when retention is no longer legally or operationally required.
- Restrict processing or opt out of marketing communications.

Contact us at **support@essentialoils.vn** or hotline **1900 6868**.

## 8. Policy Updates
This policy may be updated to reflect legal requirements and operational changes.
The latest version is published on our website and takes effect from the posting date.'
WHERE name = 'policies.privacy_text';

UPDATE dbo.website_settings
SET value = N'# Terms and Conditions

## 1. Scope
These terms apply to all purchases, order processing, and website usage on Essential Oil Store.

## 2. User Accounts
- Users are responsible for keeping account credentials secure.
- Account sharing with third parties is not recommended and may increase security risk.
- We may suspend accounts when fraud, abuse, or policy violations are detected.

## 3. Product Information and Pricing
- We aim to provide accurate product details, ingredients, pricing, and stock status.
- Minor technical errors may occur and will be corrected as soon as identified.
- Prices may change based on promotions, inventory conditions, and operational updates.

## 4. Order Placement and Confirmation
1. An order is considered received when the system sends a successful confirmation.
2. We may contact customers to verify order details when necessary.
3. Orders may be canceled if information is invalid, inventory is unavailable, or customer contact fails.

## 5. Payment
- Supported payment methods are displayed during checkout.
- Customers must provide valid payment information and available payment limits.
- Any third-party processing fee (if applicable) is shown before order completion.

## 6. Shipping, Returns, and Refunds
- Delivery time depends on region and shipping partner performance.
- Return/refund eligibility follows the specific conditions of each product group.
- Defective or incorrectly delivered products may be supported for replacement under policy rules.

## 7. Limitation of Liability
- Products are provided for wellness and lifestyle support purposes.
- Website content does not replace professional medical advice.
- We are not liable for misuse, non-compliant usage, or failure to follow safety guidance.

## 8. Prohibited Conduct
- Unauthorized access or interference with systems, data, or payment flows.
- Promotion abuse, fake orders, coupon fraud, or other deceptive behavior.
- Uploading illegal content or actions that disrupt normal platform operations.

## 9. Service Changes and Suspension
We may update features, content, prices, or temporarily suspend services for maintenance or operational reasons when required.

## 10. General Provision
By continuing to use the website, you agree to these terms and any updated versions.
For support, contact: **support@essentialoils.vn** - **1900 6868**.'
WHERE name = 'policies.terms_text';
