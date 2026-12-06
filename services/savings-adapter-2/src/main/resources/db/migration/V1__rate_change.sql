CREATE SCHEMA IF NOT EXISTS savings;

CREATE TABLE savings.rate_change (
    id VARCHAR(36) PRIMARY KEY,
    account_id VARCHAR(40),
    reference VARCHAR(40),
    fee_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    region VARCHAR(12),
    expiry_date DATE,
    note VARCHAR(40),
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    active BOOLEAN,
    amount NUMERIC(14,2),
    currency VARCHAR(40),
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    term INTEGER,
    due_date DATE,
    attempts INTEGER,
    status VARCHAR(12),
    effective_date DATE,
    approved_by VARCHAR(40),
    priority INTEGER,
    external_id VARCHAR(40),
    customer_id VARCHAR(40),
    channel VARCHAR(12),
    product_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    score INTEGER
);

CREATE INDEX ix_rate_change_account_id ON savings.rate_change (account_id);
CREATE INDEX ix_rate_change_reference ON savings.rate_change (reference);
