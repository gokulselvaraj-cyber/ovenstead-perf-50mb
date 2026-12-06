CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.credit_decision (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    risk_band VARCHAR(12),
    amount NUMERIC(14,2),
    external_id VARCHAR(40),
    effective_date DATE,
    term INTEGER,
    active BOOLEAN,
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    status VARCHAR(12),
    fee_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    score INTEGER,
    channel VARCHAR(12),
    due_date DATE,
    branch_code VARCHAR(40),
    attempts INTEGER,
    limit_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    region VARCHAR(12),
    note VARCHAR(40),
    expiry_date DATE,
    priority INTEGER
);

CREATE INDEX ix_credit_decision_reference ON lending.credit_decision (reference);
CREATE INDEX ix_credit_decision_external_id ON lending.credit_decision (external_id);
