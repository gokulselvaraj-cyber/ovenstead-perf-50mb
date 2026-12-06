CREATE SCHEMA IF NOT EXISTS collections;

CREATE TABLE collections.write_off (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    currency VARCHAR(40),
    channel VARCHAR(12),
    region VARCHAR(12),
    rate_percent NUMERIC(6,3),
    account_id VARCHAR(40),
    reference VARCHAR(40),
    reason_code VARCHAR(40),
    status VARCHAR(12),
    limit_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    active BOOLEAN,
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    effective_date DATE,
    approved_by VARCHAR(40),
    score INTEGER,
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    attempts INTEGER,
    expiry_date DATE,
    due_date DATE,
    risk_band VARCHAR(12),
    note VARCHAR(40),
    branch_code VARCHAR(40),
    customer_id VARCHAR(40),
    priority INTEGER
);

CREATE INDEX ix_write_off_currency ON collections.write_off (currency);
CREATE INDEX ix_write_off_account_id ON collections.write_off (account_id);
