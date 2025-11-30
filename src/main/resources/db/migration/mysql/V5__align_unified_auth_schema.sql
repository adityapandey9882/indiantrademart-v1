-- V5: Align unified auth tables (users, buyers, otp_verification) with JPA entities

SET FOREIGN_KEY_CHECKS = 0;

-- ======================================================
-- 2) OTP_VERIFICATION TABLE – ensure schema matches OtpVerification entity
-- Final expected columns:
--   email_or_phone (VARCHAR 255, NOT NULL)
--   otp_code       (VARCHAR 10, NOT NULL)
--   expiry_time    (TIMESTAMP, NOT NULL)
-- ======================================================

-- Ensure otp_code column exists with correct type
ALTER TABLE otp_verification
    MODIFY COLUMN otp_code VARCHAR(10) NOT NULL;

-- Rename expires_at -> expiry_time to match JPA entity
ALTER TABLE otp_verification
    CHANGE COLUMN expires_at expiry_time TIMESTAMP NOT NULL;


-- ======================================================
-- 3) BUYERS TABLE – add missing columns used by Buyer entity
-- ======================================================

ALTER TABLE buyers
    -- Extra counters & prefs
    ADD COLUMN wishlist_items INT DEFAULT 0,
    ADD COLUMN email_notifications TINYINT(1) DEFAULT 1,
    ADD COLUMN sms_notifications TINYINT(1) DEFAULT 0,
    ADD COLUMN marketing_emails TINYINT(1) DEFAULT 1,
    ADD COLUMN price_alerts TINYINT(1) DEFAULT 1,
    ADD COLUMN new_product_alerts TINYINT(1) DEFAULT 0,
    ADD COLUMN order_updates TINYINT(1) DEFAULT 1,

    -- Verification & KYC enums/flags
    ADD COLUMN verification_status VARCHAR(50) DEFAULT 'PENDING',
    ADD COLUMN kyc_status VARCHAR(50) DEFAULT 'NOT_SUBMITTED',
    ADD COLUMN kyc_submitted TINYINT(1) DEFAULT 0,
    ADD COLUMN kyc_approved TINYINT(1) DEFAULT 0,
    ADD COLUMN kyc_submitted_at TIMESTAMP NULL,
    ADD COLUMN kyc_approved_at TIMESTAMP NULL,

    -- Buyer profile completeness
    ADD COLUMN profile_completed TINYINT(1) DEFAULT 0,
    ADD COLUMN profile_completion_score INT DEFAULT 0,

    -- Subscription / membership info
    ADD COLUMN membership_tier VARCHAR(50) DEFAULT 'FREE',
    ADD COLUMN membership_expiry TIMESTAMP NULL,
    ADD COLUMN subscription_start_date TIMESTAMP NULL,
    ADD COLUMN subscription_end_date TIMESTAMP NULL,
    ADD COLUMN subscription_expiry_date TIMESTAMP NULL,

    -- Activity fields
    ADD COLUMN last_login TIMESTAMP NULL,
    ADD COLUMN last_activity TIMESTAMP NULL,
    ADD COLUMN login_count BIGINT DEFAULT 0,
    ADD COLUMN session_duration_minutes BIGINT DEFAULT 0,

    -- Privacy & security
    ADD COLUMN profile_visibility VARCHAR(50) DEFAULT 'PUBLIC',
    ADD COLUMN two_factor_enabled TINYINT(1) DEFAULT 0,

    -- Additional compatibility fields from entity
    ADD COLUMN password_hash VARCHAR(255),
    ADD COLUMN last_login_date TIMESTAMP NULL,
    ADD COLUMN email_verification_token VARCHAR(255),
    ADD COLUMN email_verification_token_expiry TIMESTAMP NULL,
    ADD COLUMN email_verification_date TIMESTAMP NULL,
    ADD COLUMN phone_verification_otp VARCHAR(20),
    ADD COLUMN phone_verification_otp_expiry TIMESTAMP NULL,
    ADD COLUMN phone_verification_date TIMESTAMP NULL,
    ADD COLUMN kyc_data TEXT,
    ADD COLUMN kyc_attempts INT DEFAULT 0,
    ADD COLUMN kyc_verification_date TIMESTAMP NULL,
    ADD COLUMN suspension_end_date TIMESTAMP NULL,
    ADD COLUMN status_reason VARCHAR(255),
    ADD COLUMN total_order_value DECIMAL(15,2) DEFAULT 0.00;

-- ======================================================
-- 4) OPTIONAL: BUYER PREFERENCES TABLES (if not already present)
-- These are extra helper tables (create only if they don't exist)
-- ======================================================

CREATE TABLE IF NOT EXISTS buyer_notification_preferences (
    buyer_id BIGINT NOT NULL,
    email_notifications TINYINT(1) DEFAULT 1,
    sms_notifications TINYINT(1) DEFAULT 0,
    marketing_emails TINYINT(1) DEFAULT 1,
    price_alerts TINYINT(1) DEFAULT 1,
    new_product_alerts TINYINT(1) DEFAULT 0,
    order_updates TINYINT(1) DEFAULT 1,
    CONSTRAINT fk_buyer_notif_prefs_buyer FOREIGN KEY (buyer_id) REFERENCES buyers(id) ON DELETE CASCADE,
    INDEX idx_buyer_notif_prefs_buyer (buyer_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS buyer_kyc_audit (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    buyer_id BIGINT NOT NULL,
    status_before VARCHAR(50),
    status_after VARCHAR(50),
    changed_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    changed_by VARCHAR(255),
    remarks VARCHAR(1000),
    CONSTRAINT fk_buyer_kyc_audit_buyer FOREIGN KEY (buyer_id) REFERENCES buyers(id) ON DELETE CASCADE,
    INDEX idx_buyer_kyc_audit_buyer (buyer_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS buyer_login_audit (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    buyer_id BIGINT NOT NULL,
    login_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    ip_address VARCHAR(100),
    user_agent VARCHAR(500),
    successful TINYINT(1) DEFAULT 1,
    CONSTRAINT fk_buyer_login_audit_buyer FOREIGN KEY (buyer_id) REFERENCES buyers(id) ON DELETE CASCADE,
    INDEX idx_buyer_login_audit_buyer (buyer_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS buyer_payment_methods (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    buyer_id BIGINT NOT NULL,
    payment_method VARCHAR(50) NOT NULL,
    CONSTRAINT fk_buyer_pay_methods_buyer FOREIGN KEY (buyer_id) REFERENCES buyers(id) ON DELETE CASCADE,
    INDEX idx_buyer_pay_methods_buyer (buyer_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS buyer_documents (
    buyer_id BIGINT NOT NULL,
    document_url VARCHAR(1000) NOT NULL,
    CONSTRAINT fk_buyer_docs_buyer FOREIGN KEY (buyer_id) REFERENCES buyers(id) ON DELETE CASCADE,
    INDEX idx_buyer_docs_buyer (buyer_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

SET FOREIGN_KEY_CHECKS = 1;
