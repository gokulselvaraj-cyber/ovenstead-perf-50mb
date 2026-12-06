CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.loan_application (
    id VARCHAR(36) PRIMARY KEY,
    limit_amount NUMERIC(14,2),
    expiry_date DATE,
    active BOOLEAN,
    due_date DATE,
    amount NUMERIC(14,2),
    account_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    term INTEGER,
    channel VARCHAR(12),
    branch_code VARCHAR(40),
    external_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    score INTEGER,
    reference VARCHAR(40),
    fee_amount NUMERIC(14,2),
    effective_date DATE,
    customer_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    reason_code VARCHAR(40),
    attempts INTEGER,
    currency VARCHAR(40),
    status VARCHAR(12),
    note VARCHAR(40),
    region VARCHAR(12),
    priority INTEGER
);

CREATE INDEX ix_loan_application_expiry_date ON lending.loan_application (expiry_date);
CREATE INDEX ix_loan_application_due_date ON lending.loan_application (due_date);
