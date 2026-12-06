CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.placement (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    expiry_date DATE,
    due_date DATE,
    term INTEGER,
    score INTEGER,
    attempts INTEGER,
    reference VARCHAR(40),
    customer_id VARCHAR(40),
    external_id VARCHAR(40),
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    active BOOLEAN,
    channel VARCHAR(12),
    status VARCHAR(12),
    account_id VARCHAR(40),
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    note VARCHAR(40),
    currency VARCHAR(40),
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    branch_code VARCHAR(40),
    priority INTEGER,
    approved_by VARCHAR(40),
    region VARCHAR(12)
);

CREATE INDEX ix_placement_expiry_date ON treasury.placement (expiry_date);
CREATE INDEX ix_placement_due_date ON treasury.placement (due_date);
