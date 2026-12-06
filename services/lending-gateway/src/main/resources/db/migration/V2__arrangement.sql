CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.arrangement (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    priority INTEGER,
    fee_amount NUMERIC(14,2),
    term INTEGER,
    reason_code VARCHAR(40),
    active BOOLEAN,
    status VARCHAR(12),
    customer_id VARCHAR(40),
    account_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    score INTEGER,
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    region VARCHAR(12),
    rate_percent NUMERIC(6,3),
    external_id VARCHAR(40),
    attempts INTEGER,
    currency VARCHAR(40),
    due_date DATE,
    expiry_date DATE,
    product_code VARCHAR(40),
    channel VARCHAR(12),
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    effective_date DATE
);

CREATE INDEX ix_arrangement_note ON lending.arrangement (note);
CREATE INDEX ix_arrangement_branch_code ON lending.arrangement (branch_code);
