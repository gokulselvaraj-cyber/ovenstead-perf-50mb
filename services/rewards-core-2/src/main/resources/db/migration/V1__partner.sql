CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.partner (
    id VARCHAR(36) PRIMARY KEY,
    expiry_date DATE,
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    reference VARCHAR(40),
    rate_percent NUMERIC(6,3),
    currency VARCHAR(40),
    attempts INTEGER,
    note VARCHAR(40),
    account_id VARCHAR(40),
    effective_date DATE,
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    external_id VARCHAR(40),
    status VARCHAR(12),
    active BOOLEAN,
    region VARCHAR(12),
    risk_band VARCHAR(12),
    priority INTEGER,
    updated_at TIMESTAMPTZ,
    score INTEGER,
    branch_code VARCHAR(40),
    approved_by VARCHAR(40),
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    term INTEGER,
    customer_id VARCHAR(40),
    channel VARCHAR(12),
    due_date DATE
);

CREATE INDEX ix_partner_expiry_date ON rewards.partner (expiry_date);
CREATE INDEX ix_partner_product_code ON rewards.partner (product_code);
