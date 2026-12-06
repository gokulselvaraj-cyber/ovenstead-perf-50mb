CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.placement (
    id VARCHAR(36) PRIMARY KEY,
    branch_code VARCHAR(40),
    product_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    channel VARCHAR(12),
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    status VARCHAR(12),
    score INTEGER,
    active BOOLEAN,
    account_id VARCHAR(40),
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    due_date DATE,
    term INTEGER,
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    amount NUMERIC(14,2),
    expiry_date DATE,
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    region VARCHAR(12),
    note VARCHAR(40),
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    reference VARCHAR(40),
    customer_id VARCHAR(40)
);

CREATE INDEX ix_placement_branch_code ON treasury.placement (branch_code);
CREATE INDEX ix_placement_product_code ON treasury.placement (product_code);
