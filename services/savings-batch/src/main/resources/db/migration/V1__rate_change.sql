CREATE SCHEMA IF NOT EXISTS savings;

CREATE TABLE savings.rate_change (
    id VARCHAR(36) PRIMARY KEY,
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    status VARCHAR(12),
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    account_id VARCHAR(40),
    expiry_date DATE,
    effective_date DATE,
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    approved_by VARCHAR(40),
    attempts INTEGER,
    active BOOLEAN,
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    due_date DATE,
    score INTEGER,
    customer_id VARCHAR(40),
    priority INTEGER,
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    external_id VARCHAR(40),
    reference VARCHAR(40),
    region VARCHAR(12),
    term INTEGER,
    created_at TIMESTAMPTZ
);

CREATE INDEX ix_rate_change_reason_code ON savings.rate_change (reason_code);
CREATE INDEX ix_rate_change_product_code ON savings.rate_change (product_code);
