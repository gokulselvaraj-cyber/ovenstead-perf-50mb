CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.placement (
    id VARCHAR(36) PRIMARY KEY,
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    note VARCHAR(40),
    channel VARCHAR(12),
    active BOOLEAN,
    attempts INTEGER,
    risk_band VARCHAR(12),
    term INTEGER,
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    account_id VARCHAR(40),
    region VARCHAR(12),
    effective_date DATE,
    priority INTEGER,
    customer_id VARCHAR(40),
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    created_at TIMESTAMPTZ,
    due_date DATE,
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    status VARCHAR(12),
    external_id VARCHAR(40),
    reference VARCHAR(40),
    score INTEGER
);

CREATE INDEX ix_placement_expiry_date ON treasury.placement (expiry_date);
CREATE INDEX ix_placement_note ON treasury.placement (note);
