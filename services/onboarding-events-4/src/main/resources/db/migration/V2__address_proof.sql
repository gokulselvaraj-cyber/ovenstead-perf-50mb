CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.address_proof (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    product_code VARCHAR(40),
    due_date DATE,
    region VARCHAR(12),
    branch_code VARCHAR(40),
    priority INTEGER,
    currency VARCHAR(40),
    status VARCHAR(12),
    account_id VARCHAR(40),
    customer_id VARCHAR(40),
    external_id VARCHAR(40),
    reason_code VARCHAR(40),
    amount NUMERIC(14,2),
    note VARCHAR(40),
    active BOOLEAN,
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    score INTEGER,
    reference VARCHAR(40),
    effective_date DATE,
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    term INTEGER,
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    channel VARCHAR(12)
);

CREATE INDEX ix_address_proof_product_code ON onboarding.address_proof (product_code);
CREATE INDEX ix_address_proof_due_date ON onboarding.address_proof (due_date);
