CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.address_proof (
    id VARCHAR(36) PRIMARY KEY,
    priority INTEGER,
    product_code VARCHAR(40),
    score INTEGER,
    status VARCHAR(12),
    region VARCHAR(12),
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    risk_band VARCHAR(12),
    branch_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    effective_date DATE,
    amount NUMERIC(14,2),
    currency VARCHAR(40),
    note VARCHAR(40),
    channel VARCHAR(12),
    fee_amount NUMERIC(14,2),
    term INTEGER,
    due_date DATE,
    approved_by VARCHAR(40),
    expiry_date DATE,
    active BOOLEAN,
    account_id VARCHAR(40),
    reference VARCHAR(40),
    external_id VARCHAR(40),
    attempts INTEGER
);

CREATE INDEX ix_address_proof_product_code ON onboarding.address_proof (product_code);
CREATE INDEX ix_address_proof_customer_id ON onboarding.address_proof (customer_id);
