CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.placement (
    id VARCHAR(36) PRIMARY KEY,
    effective_date DATE,
    risk_band VARCHAR(12),
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    region VARCHAR(12),
    product_code VARCHAR(40),
    attempts INTEGER,
    note VARCHAR(40),
    channel VARCHAR(12),
    due_date DATE,
    fee_amount NUMERIC(14,2),
    term INTEGER,
    expiry_date DATE,
    score INTEGER,
    currency VARCHAR(40),
    reference VARCHAR(40),
    created_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    external_id VARCHAR(40),
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    active BOOLEAN,
    priority INTEGER,
    account_id VARCHAR(40),
    branch_code VARCHAR(40)
);

CREATE INDEX ix_placement_effective_date ON treasury.placement (effective_date);
CREATE INDEX ix_placement_product_code ON treasury.placement (product_code);
