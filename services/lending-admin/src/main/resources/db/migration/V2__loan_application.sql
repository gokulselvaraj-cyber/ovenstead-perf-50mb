CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.loan_application (
    id VARCHAR(36) PRIMARY KEY,
    expiry_date DATE,
    region VARCHAR(12),
    channel VARCHAR(12),
    priority INTEGER,
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    term INTEGER,
    fee_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    effective_date DATE,
    reference VARCHAR(40),
    updated_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    active BOOLEAN,
    status VARCHAR(12),
    score INTEGER,
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    note VARCHAR(40),
    risk_band VARCHAR(12),
    due_date DATE,
    attempts INTEGER
);

CREATE INDEX ix_loan_application_expiry_date ON lending.loan_application (expiry_date);
CREATE INDEX ix_loan_application_currency ON lending.loan_application (currency);
