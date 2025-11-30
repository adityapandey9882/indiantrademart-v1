-- V6__normalize_otp_verification.sql

-- 1) Make sure user_id is mandatory (OTP always linked to a user)
ALTER TABLE otp_verification
    MODIFY COLUMN user_id BIGINT NOT NULL;

-- 2) Add clean email & phone columns for debug / audit
ALTER TABLE otp_verification
    ADD COLUMN email VARCHAR(255) NULL AFTER otp_type,
    ADD COLUMN phone VARCHAR(20) NULL AFTER email;

-- 3) Helpful indexes for fast lookup by user & otp
CREATE INDEX idx_otp_user_type_verified
    ON otp_verification (user_id, otp_type, is_verified);

CREATE INDEX idx_otp_email
    ON otp_verification (email);

CREATE INDEX idx_otp_phone
    ON otp_verification (phone);
