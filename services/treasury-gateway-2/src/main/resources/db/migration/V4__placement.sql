CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.placement (
    id VARCHAR(36) PRIMARY KEY,
    due_date DATE,
    product_code VARCHAR(40),
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    status VARCHAR(12),
    customer_id VARCHAR(40),
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    expiry_date DATE,
    approved_by VARCHAR(40),
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    term INTEGER,
    region VARCHAR(12),
    score INTEGER,
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    attempts INTEGER,
    created_at TIMESTAMPTZ,
    currency VARCHAR(40),
    active BOOLEAN,
    reason_code VARCHAR(40),
    external_id VARCHAR(40),
    channel VARCHAR(12),
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    note VARCHAR(40),
    effective_date DATE
);

CREATE INDEX ix_placement_due_date ON treasury.placement (due_date);
CREATE INDEX ix_placement_product_code ON treasury.placement (product_code);
