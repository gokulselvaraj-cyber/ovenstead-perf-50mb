CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.placement (
    id VARCHAR(36) PRIMARY KEY,
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    customer_id VARCHAR(40),
    region VARCHAR(12),
    product_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    due_date DATE,
    priority INTEGER,
    external_id VARCHAR(40),
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    effective_date DATE,
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    score INTEGER,
    status VARCHAR(12),
    active BOOLEAN,
    amount NUMERIC(14,2),
    note VARCHAR(40),
    channel VARCHAR(12),
    attempts INTEGER,
    currency VARCHAR(40),
    created_at TIMESTAMPTZ,
    term INTEGER,
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_placement_expiry_date ON treasury.placement (expiry_date);
CREATE INDEX ix_placement_approved_by ON treasury.placement (approved_by);
