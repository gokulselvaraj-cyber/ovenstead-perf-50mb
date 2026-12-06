CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.placement (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    risk_band VARCHAR(12),
    active BOOLEAN,
    term INTEGER,
    branch_code VARCHAR(40),
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    status VARCHAR(12),
    attempts INTEGER,
    priority INTEGER,
    score INTEGER,
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    reference VARCHAR(40),
    region VARCHAR(12),
    account_id VARCHAR(40),
    expiry_date DATE,
    due_date DATE,
    rate_percent NUMERIC(6,3),
    channel VARCHAR(12),
    currency VARCHAR(40),
    created_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    note VARCHAR(40),
    effective_date DATE,
    reason_code VARCHAR(40),
    amount NUMERIC(14,2)
);

CREATE INDEX ix_placement_approved_by ON treasury.placement (approved_by);
CREATE INDEX ix_placement_branch_code ON treasury.placement (branch_code);
