CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.claim (
    id VARCHAR(36) PRIMARY KEY,
    reason_code VARCHAR(40),
    due_date DATE,
    updated_at TIMESTAMPTZ,
    score INTEGER,
    term INTEGER,
    priority INTEGER,
    account_id VARCHAR(40),
    reference VARCHAR(40),
    expiry_date DATE,
    approved_by VARCHAR(40),
    effective_date DATE,
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    product_code VARCHAR(40),
    status VARCHAR(12),
    branch_code VARCHAR(40),
    channel VARCHAR(12),
    attempts INTEGER,
    currency VARCHAR(40),
    active BOOLEAN,
    external_id VARCHAR(40),
    note VARCHAR(40),
    created_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    region VARCHAR(12),
    risk_band VARCHAR(12)
);

CREATE INDEX ix_claim_reason_code ON insurance.claim (reason_code);
CREATE INDEX ix_claim_due_date ON insurance.claim (due_date);
