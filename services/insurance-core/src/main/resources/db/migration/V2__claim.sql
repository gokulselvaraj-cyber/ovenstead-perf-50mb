CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.claim (
    id VARCHAR(36) PRIMARY KEY,
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    created_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    active BOOLEAN,
    product_code VARCHAR(40),
    reason_code VARCHAR(40),
    priority INTEGER,
    due_date DATE,
    score INTEGER,
    term INTEGER,
    amount NUMERIC(14,2),
    account_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    branch_code VARCHAR(40),
    region VARCHAR(12),
    fee_amount NUMERIC(14,2),
    effective_date DATE,
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    reference VARCHAR(40),
    external_id VARCHAR(40),
    channel VARCHAR(12),
    status VARCHAR(12),
    risk_band VARCHAR(12),
    approved_by VARCHAR(40)
);

CREATE INDEX ix_claim_customer_id ON insurance.claim (customer_id);
CREATE INDEX ix_claim_product_code ON insurance.claim (product_code);
