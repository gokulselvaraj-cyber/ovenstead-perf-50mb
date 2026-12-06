CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.credit_decision (
    id VARCHAR(36) PRIMARY KEY,
    limit_amount NUMERIC(14,2),
    channel VARCHAR(12),
    reference VARCHAR(40),
    score INTEGER,
    region VARCHAR(12),
    status VARCHAR(12),
    expiry_date DATE,
    external_id VARCHAR(40),
    note VARCHAR(40),
    term INTEGER,
    approved_by VARCHAR(40),
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    priority INTEGER,
    attempts INTEGER,
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    due_date DATE,
    risk_band VARCHAR(12),
    amount NUMERIC(14,2),
    currency VARCHAR(40),
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    active BOOLEAN
);

CREATE INDEX ix_credit_decision_reference ON lending.credit_decision (reference);
CREATE INDEX ix_credit_decision_expiry_date ON lending.credit_decision (expiry_date);
