CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.claim (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    currency VARCHAR(40),
    customer_id VARCHAR(40),
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    term INTEGER,
    external_id VARCHAR(40),
    region VARCHAR(12),
    score INTEGER,
    channel VARCHAR(12),
    note VARCHAR(40),
    active BOOLEAN,
    priority INTEGER,
    risk_band VARCHAR(12),
    due_date DATE,
    approved_by VARCHAR(40),
    expiry_date DATE,
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    status VARCHAR(12),
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    product_code VARCHAR(40),
    attempts INTEGER
);

CREATE INDEX ix_claim_currency ON insurance.claim (currency);
CREATE INDEX ix_claim_customer_id ON insurance.claim (customer_id);
