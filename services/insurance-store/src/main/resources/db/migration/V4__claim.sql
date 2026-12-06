CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.claim (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    account_id VARCHAR(40),
    amount NUMERIC(14,2),
    reference VARCHAR(40),
    channel VARCHAR(12),
    updated_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    attempts INTEGER,
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    score INTEGER,
    rate_percent NUMERIC(6,3),
    branch_code VARCHAR(40),
    active BOOLEAN,
    effective_date DATE,
    customer_id VARCHAR(40),
    region VARCHAR(12),
    approved_by VARCHAR(40),
    fee_amount NUMERIC(14,2),
    due_date DATE,
    expiry_date DATE,
    term INTEGER,
    status VARCHAR(12),
    external_id VARCHAR(40),
    risk_band VARCHAR(12),
    product_code VARCHAR(40),
    reason_code VARCHAR(40)
);

CREATE INDEX ix_claim_currency ON insurance.claim (currency);
CREATE INDEX ix_claim_account_id ON insurance.claim (account_id);
