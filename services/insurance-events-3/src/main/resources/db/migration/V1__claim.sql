CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.claim (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    score INTEGER,
    limit_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    expiry_date DATE,
    active BOOLEAN,
    attempts INTEGER,
    reference VARCHAR(40),
    branch_code VARCHAR(40),
    due_date DATE,
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    effective_date DATE,
    reason_code VARCHAR(40),
    channel VARCHAR(12),
    priority INTEGER,
    fee_amount NUMERIC(14,2),
    region VARCHAR(12),
    status VARCHAR(12),
    note VARCHAR(40),
    account_id VARCHAR(40),
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    external_id VARCHAR(40),
    term INTEGER
);

CREATE INDEX ix_claim_currency ON insurance.claim (currency);
CREATE INDEX ix_claim_expiry_date ON insurance.claim (expiry_date);
