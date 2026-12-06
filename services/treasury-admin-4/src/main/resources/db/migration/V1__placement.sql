CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.placement (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    active BOOLEAN,
    product_code VARCHAR(40),
    channel VARCHAR(12),
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    expiry_date DATE,
    region VARCHAR(12),
    created_at TIMESTAMPTZ,
    score INTEGER,
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    customer_id VARCHAR(40),
    priority INTEGER,
    note VARCHAR(40),
    approved_by VARCHAR(40),
    effective_date DATE,
    reason_code VARCHAR(40),
    amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    attempts INTEGER,
    status VARCHAR(12),
    fee_amount NUMERIC(14,2),
    due_date DATE,
    risk_band VARCHAR(12),
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40)
);

CREATE INDEX ix_placement_product_code ON treasury.placement (product_code);
CREATE INDEX ix_placement_currency ON treasury.placement (currency);
