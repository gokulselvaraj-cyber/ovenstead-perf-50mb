CREATE SCHEMA IF NOT EXISTS collections;

CREATE TABLE collections.write_off (
    id VARCHAR(36) PRIMARY KEY,
    expiry_date DATE,
    region VARCHAR(12),
    reason_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    customer_id VARCHAR(40),
    product_code VARCHAR(40),
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    channel VARCHAR(12),
    effective_date DATE,
    created_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    reference VARCHAR(40),
    score INTEGER,
    attempts INTEGER,
    term INTEGER,
    note VARCHAR(40),
    active BOOLEAN,
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    due_date DATE,
    fee_amount NUMERIC(14,2),
    approved_by VARCHAR(40)
);

CREATE INDEX ix_write_off_expiry_date ON collections.write_off (expiry_date);
CREATE INDEX ix_write_off_reason_code ON collections.write_off (reason_code);
