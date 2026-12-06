CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.partner (
    id VARCHAR(36) PRIMARY KEY,
    updated_at TIMESTAMPTZ,
    due_date DATE,
    region VARCHAR(12),
    priority INTEGER,
    note VARCHAR(40),
    expiry_date DATE,
    amount NUMERIC(14,2),
    attempts INTEGER,
    approved_by VARCHAR(40),
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    customer_id VARCHAR(40),
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    reason_code VARCHAR(40),
    term INTEGER,
    currency VARCHAR(40),
    effective_date DATE,
    risk_band VARCHAR(12),
    created_at TIMESTAMPTZ,
    channel VARCHAR(12),
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    fee_amount NUMERIC(14,2),
    score INTEGER,
    reference VARCHAR(40),
    active BOOLEAN
);

CREATE INDEX ix_partner_due_date ON rewards.partner (due_date);
CREATE INDEX ix_partner_note ON rewards.partner (note);
