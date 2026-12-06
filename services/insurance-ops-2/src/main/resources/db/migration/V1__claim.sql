CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.claim (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    reference VARCHAR(40),
    channel VARCHAR(12),
    priority INTEGER,
    created_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    customer_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    effective_date DATE,
    active BOOLEAN,
    product_code VARCHAR(40),
    branch_code VARCHAR(40),
    region VARCHAR(12),
    currency VARCHAR(40),
    amount NUMERIC(14,2),
    note VARCHAR(40),
    limit_amount NUMERIC(14,2),
    term INTEGER,
    expiry_date DATE,
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    approved_by VARCHAR(40),
    due_date DATE,
    score INTEGER,
    attempts INTEGER,
    risk_band VARCHAR(12)
);

CREATE INDEX ix_claim_reference ON insurance.claim (reference);
CREATE INDEX ix_claim_customer_id ON insurance.claim (customer_id);
