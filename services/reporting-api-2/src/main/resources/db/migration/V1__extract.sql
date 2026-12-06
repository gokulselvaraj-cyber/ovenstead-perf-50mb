CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.extract (
    id VARCHAR(36) PRIMARY KEY,
    reason_code VARCHAR(40),
    priority INTEGER,
    account_id VARCHAR(40),
    customer_id VARCHAR(40),
    region VARCHAR(12),
    note VARCHAR(40),
    risk_band VARCHAR(12),
    amount NUMERIC(14,2),
    due_date DATE,
    active BOOLEAN,
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    score INTEGER,
    term INTEGER,
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    channel VARCHAR(12),
    created_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    currency VARCHAR(40),
    effective_date DATE,
    status VARCHAR(12)
);

CREATE INDEX ix_extract_reason_code ON reporting.extract (reason_code);
CREATE INDEX ix_extract_account_id ON reporting.extract (account_id);
