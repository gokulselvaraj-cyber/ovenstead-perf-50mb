CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.partner (
    id VARCHAR(36) PRIMARY KEY,
    due_date DATE,
    note VARCHAR(40),
    fee_amount NUMERIC(14,2),
    active BOOLEAN,
    expiry_date DATE,
    external_id VARCHAR(40),
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    channel VARCHAR(12),
    reference VARCHAR(40),
    effective_date DATE,
    amount NUMERIC(14,2),
    account_id VARCHAR(40),
    status VARCHAR(12),
    region VARCHAR(12),
    customer_id VARCHAR(40),
    attempts INTEGER,
    priority INTEGER,
    currency VARCHAR(40),
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    term INTEGER,
    risk_band VARCHAR(12),
    score INTEGER,
    reason_code VARCHAR(40)
);

CREATE INDEX ix_partner_due_date ON rewards.partner (due_date);
CREATE INDEX ix_partner_note ON rewards.partner (note);
