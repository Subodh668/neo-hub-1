-- ═══════════════════════════════════════════════
--   NEO-HUB Complete Database Schema
-- ═══════════════════════════════════════════════

SET sql_mode = '';
CREATE DATABASE IF NOT EXISTS neohub;
USE neohub;

-- Users Table (covers both USER and ADMIN roles)
CREATE TABLE IF NOT EXISTS users (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    full_name     VARCHAR(100)          NOT NULL,
    email         VARCHAR(150)          NOT NULL UNIQUE,
    password      VARCHAR(255)          NOT NULL,
    phone         VARCHAR(20),
    province      VARCHAR(100),
    district      VARCHAR(100),
    city          VARCHAR(100),
    ward          VARCHAR(50),
    street        VARCHAR(255),
    landmark      VARCHAR(255),
    profile_image VARCHAR(255),
    role          ENUM('USER','ADMIN')  DEFAULT 'USER',
    is_active     BOOLEAN               DEFAULT TRUE,
    created_at    TIMESTAMP             DEFAULT CURRENT_TIMESTAMP,
    updated_at    TIMESTAMP             DEFAULT CURRENT_TIMESTAMP
                                        ON UPDATE CURRENT_TIMESTAMP
);

-- Categories Table
CREATE TABLE IF NOT EXISTS categories (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100)  NOT NULL UNIQUE,
    description TEXT,
    image       VARCHAR(255),
    is_active   BOOLEAN       DEFAULT TRUE,
    created_at  TIMESTAMP     DEFAULT CURRENT_TIMESTAMP
);

-- Products Table
CREATE TABLE IF NOT EXISTS products (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(200)  NOT NULL,
    description TEXT,
    price       DECIMAL(10,2) NOT NULL,
    stock       INT           DEFAULT 0,
    image       VARCHAR(255),
    category_id INT,
    is_active   BOOLEAN       DEFAULT TRUE,
    created_at  TIMESTAMP     DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMP     DEFAULT CURRENT_TIMESTAMP
                              ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (category_id) REFERENCES categories(id)
                              ON DELETE SET NULL
);

-- Carts Table
CREATE TABLE IF NOT EXISTS carts (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    user_id    INT NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                         ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id)
                          ON DELETE CASCADE
);

-- Cart Items Table
CREATE TABLE IF NOT EXISTS cart_items (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    cart_id    INT NOT NULL,
    product_id INT NOT NULL,
    quantity   INT NOT NULL DEFAULT 1,
    FOREIGN KEY (cart_id)    REFERENCES carts(id)
                             ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(id)
                             ON DELETE CASCADE
);

-- Orders Table
CREATE TABLE IF NOT EXISTS orders (
    id                INT AUTO_INCREMENT PRIMARY KEY,
    user_id           INT           NOT NULL,
    delivery_province VARCHAR(100),
    delivery_district VARCHAR(100),
    delivery_city     VARCHAR(100),
    delivery_ward     VARCHAR(50),
    delivery_street   VARCHAR(255),
    delivery_landmark VARCHAR(255),
    delivery_phone    VARCHAR(20),
    subtotal          DECIMAL(10,2) NOT NULL,
    discount_amount   DECIMAL(10,2) DEFAULT 0.00,
    total_amount      DECIMAL(10,2) NOT NULL,
    promo_code        VARCHAR(50),
    points_used       INT           DEFAULT 0,
    points_earned     INT           DEFAULT 0,
    status            ENUM('PENDING','CONFIRMED','PROCESSING',
                           'SHIPPED','DELIVERED','CANCELLED')
                                    DEFAULT 'PENDING',
    notes             TEXT,
    created_at        TIMESTAMP     DEFAULT CURRENT_TIMESTAMP,
    updated_at        TIMESTAMP     DEFAULT CURRENT_TIMESTAMP
                                    ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

-- Order Items Table
CREATE TABLE IF NOT EXISTS order_items (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    order_id     INT           NOT NULL,
    product_id   INT,
    product_name VARCHAR(200)  NOT NULL,
    quantity     INT           NOT NULL,
    unit_price   DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (order_id)   REFERENCES orders(id)
                             ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(id)
                             ON DELETE SET NULL
);

-- Payments Table
CREATE TABLE IF NOT EXISTS payments (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    order_id       INT           NOT NULL UNIQUE,
    payment_method ENUM('CASH_ON_DELIVERY','KHALTI') NOT NULL,
    transaction_id VARCHAR(255),
    pidx           VARCHAR(255),
    amount         DECIMAL(10,2) NOT NULL,
    status         ENUM('PENDING','COMPLETED','FAILED','REFUNDED')
                                 DEFAULT 'PENDING',
    paid_at        TIMESTAMP     NULL,
    created_at     TIMESTAMP     DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (order_id) REFERENCES orders(id)
                           ON DELETE CASCADE
);

-- Promo Codes Table
CREATE TABLE IF NOT EXISTS promo_codes (
    id                  INT AUTO_INCREMENT PRIMARY KEY,
    code                VARCHAR(50)   NOT NULL UNIQUE,
    description         TEXT,
    discount_percent    DECIMAL(5,2)  NOT NULL,
    max_discount_amount DECIMAL(10,2),
    min_order_amount    DECIMAL(10,2) DEFAULT 0.00,
    usage_limit         INT           DEFAULT 0,
    used_count          INT           DEFAULT 0,
    expiry_date         DATE,
    is_active           BOOLEAN       DEFAULT TRUE,
    created_at          TIMESTAMP     DEFAULT CURRENT_TIMESTAMP
);

-- User Points Table
CREATE TABLE IF NOT EXISTS user_points (
    id                 INT AUTO_INCREMENT PRIMARY KEY,
    user_id            INT          NOT NULL,
    transaction_points INT          NOT NULL,
    transaction_type   ENUM('EARNED','USED','EXPIRED') NOT NULL,
    description        VARCHAR(255),
    order_id           INT,
    created_at         TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id)  REFERENCES users(id)
                           ON DELETE CASCADE,
    FOREIGN KEY (order_id) REFERENCES orders(id)
                           ON DELETE SET NULL
);

-- ═══════════════════════════════════════════════
--   SEED DATA
-- ═══════════════════════════════════════════════

-- Default Admin
INSERT INTO users (full_name, email, password, role) VALUES
('Admin', 'admin@neohub.com',
 '$2a$10$aCaiJw4Zpmrko9FiWF1AzOUE542GKLfm8vB6JAeHRCYsaYAow8LSK',
 'ADMIN');

-- Default Categories
INSERT INTO categories (name, description) VALUES
('Arduino',        'Arduino boards and accessories'),
('ESP32 & ESP8266','WiFi and Bluetooth microcontrollers'),
('Sensors',        'Temperature, motion, light and other sensors'),
('Modules',        'WiFi, Bluetooth, GPS and communication modules'),
('Power Supply',   'Batteries, adapters and power management'),
('IoT Kits',       'Ready-made IoT project kits'),
('Displays',       'OLED, LCD and TFT display modules'),
('Cables & Tools', 'Wires, breadboards and tools');

-- Sample Products
INSERT INTO products (name, description, price, stock, category_id) VALUES
('Arduino Uno R3',
 'Original Arduino Uno R3 microcontroller board',
 850.00, 50, 1),
('ESP32 DevKit V1',
 'ESP32 dual-core WiFi and Bluetooth development board',
 650.00, 75, 2),
('DHT22 Temperature Sensor',
 'Digital temperature and humidity sensor',
 250.00, 100, 3),
('HC-SR04 Ultrasonic Sensor',
 'Ultrasonic distance measurement sensor',
 180.00, 120, 3),
('NEO-6M GPS Module',
 'GPS module with antenna for location tracking',
 950.00, 30, 4),
('Smart Home IoT Kit',
 'Complete IoT kit with ESP32, sensors and relays',
 3500.00, 20, 6),
('128x64 OLED Display',
 'I2C 0.96 inch OLED display module',
 320.00, 60, 7),
('PIR Motion Sensor',
 'Passive infrared motion detection sensor',
 150.00, 90, 3);

-- Sample Promo Code
INSERT INTO promo_codes
    (code, description, discount_percent, max_discount_amount,
     min_order_amount, usage_limit, expiry_date)
VALUES
('NEOHUB10', 'Get 10% off on orders above Rs. 500',
  10.00, 200.00, 500.00, 100, '2025-12-31'),
('WELCOME20', 'Welcome discount - 20% off for new customers',
  20.00, 500.00, 1000.00, 50, '2025-06-30');