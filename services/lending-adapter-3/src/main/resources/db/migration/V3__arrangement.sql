CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.arrangement (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    reason_code VARCHAR(40),
    note VARCHAR(40),
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    amount NUMERIC(14,2),
    account_id VARCHAR(40),
    term INTEGER,
    external_id VARCHAR(40),
    customer_id VARCHAR(40),
    expiry_date DATE,
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    due_date DATE,
    branch_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    effective_date DATE,
    reference VARCHAR(40),
    priority INTEGER,
    region VARCHAR(12),
    attempts INTEGER,
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    active BOOLEAN,
    currency VARCHAR(40),
    created_at TIMESTAMPTZ,
    channel VARCHAR(12)
);

CREATE INDEX ix_arrangement_reason_code ON lending.arrangement (reason_code);
CREATE INDEX ix_arrangement_note ON lending.arrangement (note);
