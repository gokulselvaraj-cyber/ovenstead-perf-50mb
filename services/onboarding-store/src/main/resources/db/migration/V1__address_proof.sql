CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.address_proof (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    active BOOLEAN,
    approved_by VARCHAR(40),
    reference VARCHAR(40),
    due_date DATE,
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    term INTEGER,
    channel VARCHAR(12),
    status VARCHAR(12),
    reason_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    score INTEGER,
    priority INTEGER,
    account_id VARCHAR(40),
    customer_id VARCHAR(40),
    effective_date DATE,
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    note VARCHAR(40),
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    product_code VARCHAR(40)
);

CREATE INDEX ix_address_proof_currency ON onboarding.address_proof (currency);
CREATE INDEX ix_address_proof_approved_by ON onboarding.address_proof (approved_by);
