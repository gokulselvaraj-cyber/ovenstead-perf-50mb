CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.referral (
    id VARCHAR(36) PRIMARY KEY,
    due_date DATE,
    priority INTEGER,
    term INTEGER,
    note VARCHAR(40),
    effective_date DATE,
    product_code VARCHAR(40),
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    region VARCHAR(12),
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    approved_by VARCHAR(40),
    attempts INTEGER,
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    active BOOLEAN,
    fee_amount NUMERIC(14,2),
    score INTEGER,
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    status VARCHAR(12),
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    branch_code VARCHAR(40)
);

CREATE INDEX ix_referral_due_date ON onboarding.referral (due_date);
CREATE INDEX ix_referral_note ON onboarding.referral (note);
