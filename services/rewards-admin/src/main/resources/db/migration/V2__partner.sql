CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.partner (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    active BOOLEAN,
    score INTEGER,
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    expiry_date DATE,
    currency VARCHAR(40),
    due_date DATE,
    status VARCHAR(12),
    channel VARCHAR(12),
    rate_percent NUMERIC(6,3),
    fee_amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    customer_id VARCHAR(40),
    term INTEGER,
    attempts INTEGER,
    external_id VARCHAR(40),
    branch_code VARCHAR(40),
    effective_date DATE,
    region VARCHAR(12),
    priority INTEGER,
    risk_band VARCHAR(12),
    note VARCHAR(40),
    reason_code VARCHAR(40),
    account_id VARCHAR(40),
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_partner_reference ON rewards.partner (reference);
CREATE INDEX ix_partner_product_code ON rewards.partner (product_code);
