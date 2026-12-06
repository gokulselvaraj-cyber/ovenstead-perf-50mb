CREATE SCHEMA IF NOT EXISTS collections;

CREATE TABLE collections.arrear (
    id VARCHAR(36) PRIMARY KEY,
    channel VARCHAR(12),
    customer_id VARCHAR(40),
    active BOOLEAN,
    risk_band VARCHAR(12),
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    region VARCHAR(12),
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    attempts INTEGER,
    product_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ,
    expiry_date DATE,
    status VARCHAR(12),
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    note VARCHAR(40),
    reason_code VARCHAR(40),
    due_date DATE,
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    priority INTEGER,
    fee_amount NUMERIC(14,2),
    term INTEGER,
    score INTEGER,
    currency VARCHAR(40),
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_arrear_customer_id ON collections.arrear (customer_id);
CREATE INDEX ix_arrear_approved_by ON collections.arrear (approved_by);
