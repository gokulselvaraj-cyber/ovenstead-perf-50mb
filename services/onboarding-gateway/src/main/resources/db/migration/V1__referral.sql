CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.referral (
    id VARCHAR(36) PRIMARY KEY,
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    active BOOLEAN,
    score INTEGER,
    status VARCHAR(12),
    product_code VARCHAR(40),
    term INTEGER,
    amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    priority INTEGER,
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    expiry_date DATE,
    reference VARCHAR(40),
    updated_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    approved_by VARCHAR(40),
    region VARCHAR(12),
    due_date DATE,
    external_id VARCHAR(40),
    effective_date DATE,
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    channel VARCHAR(12),
    note VARCHAR(40),
    branch_code VARCHAR(40)
);

CREATE INDEX ix_referral_currency ON onboarding.referral (currency);
CREATE INDEX ix_referral_product_code ON onboarding.referral (product_code);
