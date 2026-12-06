CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.arrangement (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    channel VARCHAR(12),
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    note VARCHAR(40),
    product_code VARCHAR(40),
    due_date DATE,
    effective_date DATE,
    reason_code VARCHAR(40),
    active BOOLEAN,
    currency VARCHAR(40),
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    approved_by VARCHAR(40),
    score INTEGER,
    amount NUMERIC(14,2),
    term INTEGER,
    customer_id VARCHAR(40),
    branch_code VARCHAR(40),
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    expiry_date DATE,
    region VARCHAR(12),
    account_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    reference VARCHAR(40)
);

CREATE INDEX ix_arrangement_external_id ON lending.arrangement (external_id);
CREATE INDEX ix_arrangement_note ON lending.arrangement (note);
