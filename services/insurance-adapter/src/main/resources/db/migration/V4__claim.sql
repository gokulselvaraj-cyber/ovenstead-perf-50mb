CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.claim (
    id VARCHAR(36) PRIMARY KEY,
    priority INTEGER,
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    channel VARCHAR(12),
    product_code VARCHAR(40),
    attempts INTEGER,
    branch_code VARCHAR(40),
    due_date DATE,
    region VARCHAR(12),
    account_id VARCHAR(40),
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    score INTEGER,
    created_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    reason_code VARCHAR(40),
    active BOOLEAN,
    term INTEGER,
    reference VARCHAR(40),
    risk_band VARCHAR(12),
    note VARCHAR(40),
    fee_amount NUMERIC(14,2),
    effective_date DATE,
    customer_id VARCHAR(40),
    currency VARCHAR(40),
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_claim_approved_by ON insurance.claim (approved_by);
CREATE INDEX ix_claim_product_code ON insurance.claim (product_code);
