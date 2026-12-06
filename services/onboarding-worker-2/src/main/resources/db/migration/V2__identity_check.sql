CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.identity_check (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    expiry_date DATE,
    status VARCHAR(12),
    due_date DATE,
    branch_code VARCHAR(40),
    attempts INTEGER,
    account_id VARCHAR(40),
    channel VARCHAR(12),
    score INTEGER,
    approved_by VARCHAR(40),
    effective_date DATE,
    risk_band VARCHAR(12),
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    customer_id VARCHAR(40),
    external_id VARCHAR(40),
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    amount NUMERIC(14,2),
    note VARCHAR(40),
    region VARCHAR(12),
    term INTEGER,
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    created_at TIMESTAMPTZ,
    priority INTEGER
);

CREATE INDEX ix_identity_check_expiry_date ON onboarding.identity_check (expiry_date);
CREATE INDEX ix_identity_check_due_date ON onboarding.identity_check (due_date);
