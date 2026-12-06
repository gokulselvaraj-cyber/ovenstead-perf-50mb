CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.claim (
    id VARCHAR(36) PRIMARY KEY,
    expiry_date DATE,
    risk_band VARCHAR(12),
    priority INTEGER,
    account_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    term INTEGER,
    due_date DATE,
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    status VARCHAR(12),
    customer_id VARCHAR(40),
    score INTEGER,
    limit_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    active BOOLEAN,
    attempts INTEGER,
    product_code VARCHAR(40),
    region VARCHAR(12),
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    note VARCHAR(40),
    effective_date DATE,
    currency VARCHAR(40),
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ
);

CREATE INDEX ix_claim_expiry_date ON insurance.claim (expiry_date);
CREATE INDEX ix_claim_account_id ON insurance.claim (account_id);
