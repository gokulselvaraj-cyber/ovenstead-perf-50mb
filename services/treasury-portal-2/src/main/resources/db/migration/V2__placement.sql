CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.placement (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    score INTEGER,
    reference VARCHAR(40),
    term INTEGER,
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    channel VARCHAR(12),
    effective_date DATE,
    external_id VARCHAR(40),
    account_id VARCHAR(40),
    customer_id VARCHAR(40),
    product_code VARCHAR(40),
    due_date DATE,
    region VARCHAR(12),
    risk_band VARCHAR(12),
    branch_code VARCHAR(40),
    status VARCHAR(12),
    note VARCHAR(40),
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    expiry_date DATE,
    amount NUMERIC(14,2),
    currency VARCHAR(40),
    active BOOLEAN,
    reason_code VARCHAR(40)
);

CREATE INDEX ix_placement_approved_by ON treasury.placement (approved_by);
CREATE INDEX ix_placement_reference ON treasury.placement (reference);
