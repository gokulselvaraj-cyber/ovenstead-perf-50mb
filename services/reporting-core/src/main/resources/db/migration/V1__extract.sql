CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.extract (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    risk_band VARCHAR(12),
    effective_date DATE,
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    account_id VARCHAR(40),
    reason_code VARCHAR(40),
    amount NUMERIC(14,2),
    due_date DATE,
    product_code VARCHAR(40),
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    channel VARCHAR(12),
    created_at TIMESTAMPTZ,
    reference VARCHAR(40),
    note VARCHAR(40),
    region VARCHAR(12),
    expiry_date DATE,
    branch_code VARCHAR(40),
    score INTEGER,
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ,
    active BOOLEAN,
    external_id VARCHAR(40),
    term INTEGER,
    status VARCHAR(12)
);

CREATE INDEX ix_extract_approved_by ON reporting.extract (approved_by);
CREATE INDEX ix_extract_customer_id ON reporting.extract (customer_id);
