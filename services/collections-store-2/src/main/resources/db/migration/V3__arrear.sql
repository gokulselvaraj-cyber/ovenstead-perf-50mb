CREATE SCHEMA IF NOT EXISTS collections;

CREATE TABLE collections.arrear (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    attempts INTEGER,
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    expiry_date DATE,
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3),
    score INTEGER,
    updated_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    reference VARCHAR(40),
    created_at TIMESTAMPTZ,
    status VARCHAR(12),
    priority INTEGER,
    external_id VARCHAR(40),
    term INTEGER,
    region VARCHAR(12),
    branch_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    effective_date DATE,
    customer_id VARCHAR(40),
    due_date DATE,
    account_id VARCHAR(40),
    note VARCHAR(40)
);

CREATE INDEX ix_arrear_reason_code ON collections.arrear (reason_code);
CREATE INDEX ix_arrear_expiry_date ON collections.arrear (expiry_date);
