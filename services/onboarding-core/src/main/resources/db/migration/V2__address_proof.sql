CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.address_proof (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    channel VARCHAR(12),
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    account_id VARCHAR(40),
    effective_date DATE,
    score INTEGER,
    due_date DATE,
    expiry_date DATE,
    note VARCHAR(40),
    term INTEGER,
    region VARCHAR(12),
    approved_by VARCHAR(40),
    active BOOLEAN,
    customer_id VARCHAR(40),
    priority INTEGER,
    reason_code VARCHAR(40),
    status VARCHAR(12),
    product_code VARCHAR(40),
    reference VARCHAR(40),
    risk_band VARCHAR(12),
    created_at TIMESTAMPTZ
);

CREATE INDEX ix_address_proof_currency ON onboarding.address_proof (currency);
CREATE INDEX ix_address_proof_branch_code ON onboarding.address_proof (branch_code);
