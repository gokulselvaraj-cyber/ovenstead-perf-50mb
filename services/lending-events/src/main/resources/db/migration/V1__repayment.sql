CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.repayment (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    risk_band VARCHAR(12),
    priority INTEGER,
    external_id VARCHAR(40),
    active BOOLEAN,
    region VARCHAR(12),
    channel VARCHAR(12),
    due_date DATE,
    term INTEGER,
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    note VARCHAR(40),
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    score INTEGER,
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    branch_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    status VARCHAR(12),
    customer_id VARCHAR(40)
);

CREATE INDEX ix_repayment_approved_by ON lending.repayment (approved_by);
CREATE INDEX ix_repayment_external_id ON lending.repayment (external_id);
