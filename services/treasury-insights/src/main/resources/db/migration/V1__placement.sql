CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.placement (
    id VARCHAR(36) PRIMARY KEY,
    due_date DATE,
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    approved_by VARCHAR(40),
    term INTEGER,
    priority INTEGER,
    product_code VARCHAR(40),
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    region VARCHAR(12),
    effective_date DATE,
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    account_id VARCHAR(40),
    customer_id VARCHAR(40),
    currency VARCHAR(40),
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    active BOOLEAN,
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    updated_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    expiry_date DATE,
    score INTEGER
);

CREATE INDEX ix_placement_due_date ON treasury.placement (due_date);
CREATE INDEX ix_placement_branch_code ON treasury.placement (branch_code);
