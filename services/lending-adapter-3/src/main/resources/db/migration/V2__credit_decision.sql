CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.credit_decision (
    id VARCHAR(36) PRIMARY KEY,
    region VARCHAR(12),
    rate_percent NUMERIC(6,3),
    due_date DATE,
    account_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    effective_date DATE,
    status VARCHAR(12),
    channel VARCHAR(12),
    term INTEGER,
    external_id VARCHAR(40),
    priority INTEGER,
    attempts INTEGER,
    product_code VARCHAR(40),
    branch_code VARCHAR(40),
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    expiry_date DATE,
    currency VARCHAR(40),
    note VARCHAR(40),
    reference VARCHAR(40),
    risk_band VARCHAR(12),
    score INTEGER,
    active BOOLEAN,
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    approved_by VARCHAR(40),
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_credit_decision_due_date ON lending.credit_decision (due_date);
CREATE INDEX ix_credit_decision_account_id ON lending.credit_decision (account_id);
