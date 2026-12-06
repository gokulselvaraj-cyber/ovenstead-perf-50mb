CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.placement (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    updated_at TIMESTAMPTZ,
    due_date DATE,
    approved_by VARCHAR(40),
    risk_band VARCHAR(12),
    account_id VARCHAR(40),
    active BOOLEAN,
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    region VARCHAR(12),
    product_code VARCHAR(40),
    score INTEGER,
    status VARCHAR(12),
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    currency VARCHAR(40),
    customer_id VARCHAR(40),
    effective_date DATE,
    priority INTEGER,
    reason_code VARCHAR(40),
    note VARCHAR(40),
    fee_amount NUMERIC(14,2),
    attempts INTEGER,
    channel VARCHAR(12),
    external_id VARCHAR(40),
    amount NUMERIC(14,2)
);

CREATE INDEX ix_placement_due_date ON treasury.placement (due_date);
CREATE INDEX ix_placement_approved_by ON treasury.placement (approved_by);
