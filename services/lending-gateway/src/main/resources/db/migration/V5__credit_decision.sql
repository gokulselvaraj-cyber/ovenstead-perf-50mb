CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.credit_decision (
    id VARCHAR(36) PRIMARY KEY,
    account_id VARCHAR(40),
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    due_date DATE,
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    rate_percent NUMERIC(6,3),
    fee_amount NUMERIC(14,2),
    priority INTEGER,
    status VARCHAR(12),
    limit_amount NUMERIC(14,2),
    reference VARCHAR(40),
    external_id VARCHAR(40),
    reason_code VARCHAR(40),
    attempts INTEGER,
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    region VARCHAR(12),
    created_at TIMESTAMPTZ,
    channel VARCHAR(12),
    effective_date DATE,
    active BOOLEAN,
    customer_id VARCHAR(40),
    term INTEGER,
    score INTEGER,
    note VARCHAR(40)
);

CREATE INDEX ix_credit_decision_account_id ON lending.credit_decision (account_id);
CREATE INDEX ix_credit_decision_expiry_date ON lending.credit_decision (expiry_date);
