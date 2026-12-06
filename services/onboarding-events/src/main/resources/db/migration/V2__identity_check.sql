CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.identity_check (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    expiry_date DATE,
    due_date DATE,
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    region VARCHAR(12),
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    customer_id VARCHAR(40),
    reference VARCHAR(40),
    priority INTEGER,
    active BOOLEAN,
    approved_by VARCHAR(40),
    term INTEGER,
    note VARCHAR(40),
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    attempts INTEGER,
    channel VARCHAR(12),
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    status VARCHAR(12),
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3),
    currency VARCHAR(40),
    score INTEGER
);

CREATE INDEX ix_identity_check_external_id ON onboarding.identity_check (external_id);
CREATE INDEX ix_identity_check_expiry_date ON onboarding.identity_check (expiry_date);
