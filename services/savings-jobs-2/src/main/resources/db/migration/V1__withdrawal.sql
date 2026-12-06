CREATE SCHEMA IF NOT EXISTS savings;

CREATE TABLE savings.withdrawal (
    id VARCHAR(36) PRIMARY KEY,
    priority INTEGER,
    reference VARCHAR(40),
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    external_id VARCHAR(40),
    term INTEGER,
    currency VARCHAR(40),
    score INTEGER,
    product_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    note VARCHAR(40),
    created_at TIMESTAMPTZ,
    region VARCHAR(12),
    status VARCHAR(12),
    expiry_date DATE,
    account_id VARCHAR(40),
    reason_code VARCHAR(40),
    attempts INTEGER,
    branch_code VARCHAR(40),
    effective_date DATE,
    channel VARCHAR(12),
    approved_by VARCHAR(40),
    customer_id VARCHAR(40),
    due_date DATE,
    active BOOLEAN,
    risk_band VARCHAR(12),
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_withdrawal_reference ON savings.withdrawal (reference);
CREATE INDEX ix_withdrawal_external_id ON savings.withdrawal (external_id);
