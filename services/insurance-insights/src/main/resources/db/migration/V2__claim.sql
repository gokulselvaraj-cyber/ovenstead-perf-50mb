CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.claim (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    reference VARCHAR(40),
    term INTEGER,
    region VARCHAR(12),
    currency VARCHAR(40),
    branch_code VARCHAR(40),
    priority INTEGER,
    note VARCHAR(40),
    approved_by VARCHAR(40),
    external_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    amount NUMERIC(14,2),
    effective_date DATE,
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    product_code VARCHAR(40),
    channel VARCHAR(12),
    risk_band VARCHAR(12),
    customer_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    score INTEGER,
    due_date DATE,
    attempts INTEGER
);

CREATE INDEX ix_claim_reason_code ON insurance.claim (reason_code);
CREATE INDEX ix_claim_reference ON insurance.claim (reference);
