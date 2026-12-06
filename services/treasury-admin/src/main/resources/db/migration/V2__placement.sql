CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.placement (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    due_date DATE,
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    channel VARCHAR(12),
    reference VARCHAR(40),
    effective_date DATE,
    expiry_date DATE,
    product_code VARCHAR(40),
    region VARCHAR(12),
    branch_code VARCHAR(40),
    customer_id VARCHAR(40),
    currency VARCHAR(40),
    status VARCHAR(12),
    active BOOLEAN,
    score INTEGER,
    note VARCHAR(40),
    term INTEGER,
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    attempts INTEGER,
    priority INTEGER
);

CREATE INDEX ix_placement_external_id ON treasury.placement (external_id);
CREATE INDEX ix_placement_due_date ON treasury.placement (due_date);
