CREATE SCHEMA IF NOT EXISTS collections;

CREATE TABLE collections.write_off (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    due_date DATE,
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    channel VARCHAR(12),
    currency VARCHAR(40),
    score INTEGER,
    status VARCHAR(12),
    reference VARCHAR(40),
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    customer_id VARCHAR(40),
    product_code VARCHAR(40),
    effective_date DATE,
    fee_amount NUMERIC(14,2),
    priority INTEGER,
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    term INTEGER,
    risk_band VARCHAR(12),
    region VARCHAR(12),
    expiry_date DATE,
    note VARCHAR(40),
    amount NUMERIC(14,2)
);

CREATE INDEX ix_write_off_due_date ON collections.write_off (due_date);
CREATE INDEX ix_write_off_branch_code ON collections.write_off (branch_code);
