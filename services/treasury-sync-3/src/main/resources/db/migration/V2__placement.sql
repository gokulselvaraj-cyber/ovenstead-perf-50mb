CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.placement (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    region VARCHAR(12),
    risk_band VARCHAR(12),
    product_code VARCHAR(40),
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    active BOOLEAN,
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    priority INTEGER,
    channel VARCHAR(12),
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    term INTEGER,
    score INTEGER,
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    status VARCHAR(12),
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    due_date DATE,
    note VARCHAR(40),
    approved_by VARCHAR(40),
    attempts INTEGER
);

CREATE INDEX ix_placement_reference ON treasury.placement (reference);
CREATE INDEX ix_placement_currency ON treasury.placement (currency);
