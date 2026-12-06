CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.extract (
    id VARCHAR(36) PRIMARY KEY,
    effective_date DATE,
    attempts INTEGER,
    region VARCHAR(12),
    updated_at TIMESTAMPTZ,
    status VARCHAR(12),
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    product_code VARCHAR(40),
    amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    customer_id VARCHAR(40),
    reason_code VARCHAR(40),
    reference VARCHAR(40),
    created_at TIMESTAMPTZ,
    expiry_date DATE,
    term INTEGER,
    currency VARCHAR(40),
    account_id VARCHAR(40),
    channel VARCHAR(12),
    note VARCHAR(40),
    active BOOLEAN,
    score INTEGER,
    risk_band VARCHAR(12),
    branch_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    due_date DATE,
    approved_by VARCHAR(40)
);

CREATE INDEX ix_extract_effective_date ON reporting.extract (effective_date);
CREATE INDEX ix_extract_product_code ON reporting.extract (product_code);
