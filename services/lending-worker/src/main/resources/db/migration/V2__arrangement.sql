CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.arrangement (
    id VARCHAR(36) PRIMARY KEY,
    product_code VARCHAR(40),
    due_date DATE,
    risk_band VARCHAR(12),
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    term INTEGER,
    channel VARCHAR(12),
    priority INTEGER,
    external_id VARCHAR(40),
    reference VARCHAR(40),
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    score INTEGER,
    attempts INTEGER,
    account_id VARCHAR(40),
    region VARCHAR(12),
    active BOOLEAN,
    status VARCHAR(12),
    expiry_date DATE,
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2)
);

CREATE INDEX ix_arrangement_product_code ON lending.arrangement (product_code);
CREATE INDEX ix_arrangement_due_date ON lending.arrangement (due_date);
