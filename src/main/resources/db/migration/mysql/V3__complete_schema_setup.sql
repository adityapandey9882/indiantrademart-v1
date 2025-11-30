-- V3: Companies table and admin/buyer setup

CREATE TABLE IF NOT EXISTS companies (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    vendor_id BIGINT,
    company_name VARCHAR(255) NOT NULL,
    email VARCHAR(255),
    phone VARCHAR(20),
    website VARCHAR(255),
    address VARCHAR(500),
    city VARCHAR(100),
    state VARCHAR(100),
    country VARCHAR(100) DEFAULT 'India',
    pincode VARCHAR(10),
    gst_number VARCHAR(50),
    pan_number VARCHAR(50),
    company_type VARCHAR(50),
    employee_count INT,
    annual_turnover DECIMAL(15,2),
    year_established INT,
    description TEXT,
    logo_url VARCHAR(500),
    is_active TINYINT(1) DEFAULT 1,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NULL,
    INDEX idx_vendor_id (vendor_id),
    INDEX idx_company_name (company_name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Note: users table already has name, is_verified columns from V1/V2

-- Add columns to categories table
ALTER TABLE categories ADD COLUMN display_order INT DEFAULT 0;
ALTER TABLE categories ADD COLUMN category_level INT DEFAULT 0;
ALTER TABLE categories ADD COLUMN visible_to_vendors TINYINT(1) DEFAULT 1;
ALTER TABLE categories ADD COLUMN visible_to_customers TINYINT(1) DEFAULT 1;
ALTER TABLE categories ADD COLUMN meta_title VARCHAR(255);
ALTER TABLE categories ADD COLUMN meta_description VARCHAR(500);
ALTER TABLE categories ADD COLUMN created_by_employee_id BIGINT;
ALTER TABLE categories ADD COLUMN commission_percentage DOUBLE DEFAULT 0.0;

-- Admins table
CREATE TABLE IF NOT EXISTS admins (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    phone VARCHAR(50) UNIQUE,
    password VARCHAR(255) NOT NULL,
    verified TINYINT(1) DEFAULT 0,
    role VARCHAR(50) DEFAULT 'ROLE_ADMIN',
    department VARCHAR(255),
    designation VARCHAR(255),
    is_active TINYINT(1) DEFAULT 1,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NULL,
    CONSTRAINT fk_admins_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL,
    INDEX idx_admins_email (email),
    INDEX idx_admins_phone (phone),
    INDEX idx_admins_user_id (user_id),
    INDEX idx_admins_is_active (is_active)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Buyers table
CREATE TABLE IF NOT EXISTS buyers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,
    company_id BIGINT,
    buyer_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(20) UNIQUE,
    password VARCHAR(255) NOT NULL,
    buyer_type VARCHAR(50) DEFAULT 'INDIVIDUAL',
    buyer_status VARCHAR(50) DEFAULT 'ACTIVE',
    is_verified TINYINT(1) DEFAULT 0,
    is_premium TINYINT(1) DEFAULT 0,
    is_email_verified TINYINT(1) DEFAULT 0,
    is_phone_verified TINYINT(1) DEFAULT 0,
    is_kyc_verified TINYINT(1) DEFAULT 0,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    display_name VARCHAR(150),
    job_title VARCHAR(100),
    department VARCHAR(100),
    bio TEXT,
    profile_image_url VARCHAR(500),
    secondary_email VARCHAR(100),
    secondary_phone VARCHAR(20),
    linkedin_url VARCHAR(500),
    website_url VARCHAR(500),
    company_name VARCHAR(255),
    billing_address_line1 VARCHAR(255),
    billing_address_line2 VARCHAR(255),
    billing_city VARCHAR(50),
    billing_state VARCHAR(50),
    billing_postal_code VARCHAR(10),
    billing_country VARCHAR(50) DEFAULT 'India',
    shipping_address_line1 VARCHAR(255),
    shipping_address_line2 VARCHAR(255),
    shipping_city VARCHAR(50),
    shipping_state VARCHAR(50),
    shipping_postal_code VARCHAR(10),
    shipping_country VARCHAR(50) DEFAULT 'India',
    same_as_billing TINYINT(1) DEFAULT 1,
    business_type VARCHAR(50),
    company_size VARCHAR(50),
    annual_budget DECIMAL(15,2),
    purchasing_authority VARCHAR(50),
    credit_limit DECIMAL(15,2),
    payment_terms_preference INT,
    total_orders BIGINT DEFAULT 0,
    completed_orders BIGINT DEFAULT 0,
    cancelled_orders BIGINT DEFAULT 0,
    total_spent DECIMAL(15,2) DEFAULT 0.00,
    average_order_value DECIMAL(15,2) DEFAULT 0.00,
    last_order_date TIMESTAMP NULL,
    favorite_vendors TEXT,
    profile_views BIGINT DEFAULT 0,
    product_views BIGINT DEFAULT 0,
    inquiries_sent BIGINT DEFAULT 0,
    quotes_requested BIGINT DEFAULT 0,
    reviews_written INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NULL,
    CONSTRAINT fk_buyers_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL,
    CONSTRAINT fk_buyers_company FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE SET NULL,
    INDEX idx_buyers_email (email),
    INDEX idx_buyers_phone (phone),
    INDEX idx_buyers_buyer_status (buyer_status),
    INDEX idx_buyers_is_verified (is_verified)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- OTP Verification table
CREATE TABLE IF NOT EXISTS otp_verification (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,
    otp_code VARCHAR(6) NOT NULL,
    otp_type VARCHAR(50) NOT NULL,
    email_or_phone VARCHAR(255) NOT NULL,
    is_verified TINYINT(1) DEFAULT 0,
    verified_at TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    expires_at TIMESTAMP NOT NULL,
    CONSTRAINT fk_otp_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_otp_user_id (user_id),
    INDEX idx_otp_email_or_phone (email_or_phone),
    INDEX idx_otp_type (otp_type),
    INDEX idx_otp_expires_at (expires_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
