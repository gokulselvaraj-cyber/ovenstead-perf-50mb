CREATE SCHEMA IF NOT EXISTS collections;

CREATE TABLE collections.write_off (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    account_id VARCHAR(40),
    priority INTEGER,
    term INTEGER,
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    due_date DATE,
    score INTEGER,
    active BOOLEAN,
    status VARCHAR(12),
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    approved_by VARCHAR(40),
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    updated_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    expiry_date DATE,
    effective_date DATE,
    external_id VARCHAR(40),
    customer_id VARCHAR(40),
    channel VARCHAR(12),
    attempts INTEGER,
    region VARCHAR(12),
    currency VARCHAR(40)
);

CREATE INDEX ix_write_off_reference ON collections.write_off (reference);
CREATE INDEX ix_write_off_product_code ON collections.write_off (product_code);
