CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.extract (
    id VARCHAR(36) PRIMARY KEY,
    account_id VARCHAR(40),
    score INTEGER,
    term INTEGER,
    effective_date DATE,
    reason_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    created_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    reference VARCHAR(40),
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    channel VARCHAR(12),
    currency VARCHAR(40),
    product_code VARCHAR(40),
    status VARCHAR(12),
    active BOOLEAN,
    note VARCHAR(40),
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    due_date DATE,
    expiry_date DATE,
    region VARCHAR(12),
    approved_by VARCHAR(40)
);

CREATE INDEX ix_extract_account_id ON reporting.extract (account_id);
CREATE INDEX ix_extract_effective_date ON reporting.extract (effective_date);
