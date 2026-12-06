CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.placement (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    score INTEGER,
    approved_by VARCHAR(40),
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    status VARCHAR(12),
    channel VARCHAR(12),
    updated_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    due_date DATE,
    priority INTEGER,
    branch_code VARCHAR(40),
    active BOOLEAN,
    created_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    reference VARCHAR(40),
    note VARCHAR(40),
    amount NUMERIC(14,2),
    attempts INTEGER,
    limit_amount NUMERIC(14,2),
    expiry_date DATE,
    term INTEGER,
    external_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    region VARCHAR(12)
);

CREATE INDEX ix_placement_reason_code ON treasury.placement (reason_code);
CREATE INDEX ix_placement_customer_id ON treasury.placement (customer_id);
