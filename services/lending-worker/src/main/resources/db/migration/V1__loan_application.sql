CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.loan_application (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    effective_date DATE,
    region VARCHAR(12),
    updated_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    active BOOLEAN,
    status VARCHAR(12),
    customer_id VARCHAR(40),
    due_date DATE,
    note VARCHAR(40),
    reason_code VARCHAR(40),
    expiry_date DATE,
    currency VARCHAR(40),
    channel VARCHAR(12),
    term INTEGER,
    priority INTEGER,
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    created_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    branch_code VARCHAR(40),
    attempts INTEGER,
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_loan_application_approved_by ON lending.loan_application (approved_by);
CREATE INDEX ix_loan_application_effective_date ON lending.loan_application (effective_date);
