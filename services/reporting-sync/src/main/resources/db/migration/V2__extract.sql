CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.extract (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    term INTEGER,
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    account_id VARCHAR(40),
    effective_date DATE,
    branch_code VARCHAR(40),
    note VARCHAR(40),
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    due_date DATE,
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    score INTEGER,
    customer_id VARCHAR(40),
    status VARCHAR(12),
    external_id VARCHAR(40),
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    expiry_date DATE,
    rate_percent NUMERIC(6,3),
    risk_band VARCHAR(12),
    attempts INTEGER,
    reference VARCHAR(40),
    channel VARCHAR(12)
);

CREATE INDEX ix_extract_currency ON reporting.extract (currency);
CREATE INDEX ix_extract_account_id ON reporting.extract (account_id);
