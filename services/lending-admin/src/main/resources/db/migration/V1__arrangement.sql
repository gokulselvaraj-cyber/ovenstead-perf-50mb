CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.arrangement (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    score INTEGER,
    effective_date DATE,
    status VARCHAR(12),
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    expiry_date DATE,
    due_date DATE,
    external_id VARCHAR(40),
    reference VARCHAR(40),
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    channel VARCHAR(12),
    term INTEGER,
    branch_code VARCHAR(40),
    customer_id VARCHAR(40),
    priority INTEGER,
    reason_code VARCHAR(40),
    active BOOLEAN,
    attempts INTEGER,
    risk_band VARCHAR(12),
    account_id VARCHAR(40),
    region VARCHAR(12),
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2)
);

CREATE INDEX ix_arrangement_note ON lending.arrangement (note);
CREATE INDEX ix_arrangement_effective_date ON lending.arrangement (effective_date);
