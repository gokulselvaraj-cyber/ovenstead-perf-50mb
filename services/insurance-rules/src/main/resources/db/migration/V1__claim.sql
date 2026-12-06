CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.claim (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    score INTEGER,
    updated_at TIMESTAMPTZ,
    note VARCHAR(40),
    external_id VARCHAR(40),
    due_date DATE,
    status VARCHAR(12),
    term INTEGER,
    branch_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    effective_date DATE,
    active BOOLEAN,
    limit_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    customer_id VARCHAR(40),
    reason_code VARCHAR(40),
    currency VARCHAR(40),
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    channel VARCHAR(12),
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    product_code VARCHAR(40),
    amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    priority INTEGER,
    region VARCHAR(12)
);

CREATE INDEX ix_claim_reference ON insurance.claim (reference);
CREATE INDEX ix_claim_note ON insurance.claim (note);
