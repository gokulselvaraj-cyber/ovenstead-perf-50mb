CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.extract (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    attempts INTEGER,
    approved_by VARCHAR(40),
    priority INTEGER,
    risk_band VARCHAR(12),
    note VARCHAR(40),
    effective_date DATE,
    score INTEGER,
    due_date DATE,
    amount NUMERIC(14,2),
    term INTEGER,
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    external_id VARCHAR(40),
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    region VARCHAR(12),
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    channel VARCHAR(12),
    active BOOLEAN,
    rate_percent NUMERIC(6,3),
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    expiry_date DATE,
    reference VARCHAR(40),
    product_code VARCHAR(40)
);

CREATE INDEX ix_extract_approved_by ON reporting.extract (approved_by);
CREATE INDEX ix_extract_note ON reporting.extract (note);
