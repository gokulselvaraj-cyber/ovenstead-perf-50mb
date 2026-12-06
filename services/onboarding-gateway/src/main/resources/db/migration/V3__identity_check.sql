CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.identity_check (
    id VARCHAR(36) PRIMARY KEY,
    priority INTEGER,
    note VARCHAR(40),
    score INTEGER,
    status VARCHAR(12),
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    due_date DATE,
    product_code VARCHAR(40),
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    channel VARCHAR(12),
    approved_by VARCHAR(40),
    expiry_date DATE,
    account_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    region VARCHAR(12),
    external_id VARCHAR(40),
    effective_date DATE,
    term INTEGER,
    reference VARCHAR(40),
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3),
    amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    active BOOLEAN
);

CREATE INDEX ix_identity_check_note ON onboarding.identity_check (note);
CREATE INDEX ix_identity_check_branch_code ON onboarding.identity_check (branch_code);
