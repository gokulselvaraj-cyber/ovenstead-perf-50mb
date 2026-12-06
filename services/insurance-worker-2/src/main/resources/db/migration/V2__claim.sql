CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.claim (
    id VARCHAR(36) PRIMARY KEY,
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    reference VARCHAR(40),
    expiry_date DATE,
    effective_date DATE,
    active BOOLEAN,
    region VARCHAR(12),
    amount NUMERIC(14,2),
    priority INTEGER,
    external_id VARCHAR(40),
    due_date DATE,
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    account_id VARCHAR(40),
    attempts INTEGER,
    note VARCHAR(40),
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    term INTEGER,
    score INTEGER,
    channel VARCHAR(12),
    branch_code VARCHAR(40),
    approved_by VARCHAR(40)
);

CREATE INDEX ix_claim_currency ON insurance.claim (currency);
CREATE INDEX ix_claim_product_code ON insurance.claim (product_code);
