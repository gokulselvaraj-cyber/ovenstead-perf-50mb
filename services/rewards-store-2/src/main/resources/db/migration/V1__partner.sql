CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.partner (
    id VARCHAR(36) PRIMARY KEY,
    channel VARCHAR(12),
    note VARCHAR(40),
    rate_percent NUMERIC(6,3),
    customer_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    status VARCHAR(12),
    priority INTEGER,
    risk_band VARCHAR(12),
    updated_at TIMESTAMPTZ,
    effective_date DATE,
    attempts INTEGER,
    account_id VARCHAR(40),
    amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    branch_code VARCHAR(40),
    term INTEGER,
    score INTEGER,
    currency VARCHAR(40),
    fee_amount NUMERIC(14,2),
    region VARCHAR(12),
    product_code VARCHAR(40),
    due_date DATE,
    external_id VARCHAR(40),
    approved_by VARCHAR(40),
    expiry_date DATE,
    active BOOLEAN,
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_partner_note ON rewards.partner (note);
CREATE INDEX ix_partner_customer_id ON rewards.partner (customer_id);
