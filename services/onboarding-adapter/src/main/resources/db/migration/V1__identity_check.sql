CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.identity_check (
    id VARCHAR(36) PRIMARY KEY,
    product_code VARCHAR(40),
    branch_code VARCHAR(40),
    due_date DATE,
    priority INTEGER,
    term INTEGER,
    active BOOLEAN,
    effective_date DATE,
    approved_by VARCHAR(40),
    limit_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    attempts INTEGER,
    customer_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    note VARCHAR(40),
    created_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    channel VARCHAR(12),
    expiry_date DATE,
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    score INTEGER,
    external_id VARCHAR(40),
    account_id VARCHAR(40),
    status VARCHAR(12),
    region VARCHAR(12),
    currency VARCHAR(40)
);

CREATE INDEX ix_identity_check_product_code ON onboarding.identity_check (product_code);
CREATE INDEX ix_identity_check_branch_code ON onboarding.identity_check (branch_code);
