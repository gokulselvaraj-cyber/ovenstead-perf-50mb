CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.extract (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    priority INTEGER,
    score INTEGER,
    risk_band VARCHAR(12),
    attempts INTEGER,
    term INTEGER,
    expiry_date DATE,
    region VARCHAR(12),
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    external_id VARCHAR(40),
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    reference VARCHAR(40),
    reason_code VARCHAR(40),
    channel VARCHAR(12),
    fee_amount NUMERIC(14,2),
    active BOOLEAN,
    effective_date DATE,
    due_date DATE,
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    branch_code VARCHAR(40)
);

CREATE INDEX ix_extract_currency ON reporting.extract (currency);
CREATE INDEX ix_extract_expiry_date ON reporting.extract (expiry_date);
