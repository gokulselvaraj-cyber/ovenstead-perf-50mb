CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.repayment (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    amount NUMERIC(14,2),
    external_id VARCHAR(40),
    effective_date DATE,
    risk_band VARCHAR(12),
    created_at TIMESTAMPTZ,
    score INTEGER,
    term INTEGER,
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    due_date DATE,
    region VARCHAR(12),
    product_code VARCHAR(40),
    reason_code VARCHAR(40),
    note VARCHAR(40),
    branch_code VARCHAR(40),
    status VARCHAR(12),
    currency VARCHAR(40),
    fee_amount NUMERIC(14,2),
    attempts INTEGER,
    expiry_date DATE,
    customer_id VARCHAR(40),
    reference VARCHAR(40),
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    priority INTEGER,
    channel VARCHAR(12)
);

CREATE INDEX ix_repayment_external_id ON lending.repayment (external_id);
CREATE INDEX ix_repayment_effective_date ON lending.repayment (effective_date);
