CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.loan_application (
    id VARCHAR(36) PRIMARY KEY,
    amount NUMERIC(14,2),
    region VARCHAR(12),
    customer_id VARCHAR(40),
    effective_date DATE,
    external_id VARCHAR(40),
    due_date DATE,
    note VARCHAR(40),
    rate_percent NUMERIC(6,3),
    active BOOLEAN,
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    expiry_date DATE,
    term INTEGER,
    currency VARCHAR(40),
    status VARCHAR(12),
    approved_by VARCHAR(40),
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    product_code VARCHAR(40),
    reference VARCHAR(40),
    created_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    score INTEGER,
    priority INTEGER,
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_loan_application_customer_id ON lending.loan_application (customer_id);
CREATE INDEX ix_loan_application_effective_date ON lending.loan_application (effective_date);
