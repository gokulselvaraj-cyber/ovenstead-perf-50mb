CREATE SCHEMA IF NOT EXISTS savings;

CREATE TABLE savings.withdrawal (
    id VARCHAR(36) PRIMARY KEY,
    amount NUMERIC(14,2),
    note VARCHAR(40),
    branch_code VARCHAR(40),
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    score INTEGER,
    expiry_date DATE,
    term INTEGER,
    created_at TIMESTAMPTZ,
    status VARCHAR(12),
    external_id VARCHAR(40),
    channel VARCHAR(12),
    limit_amount NUMERIC(14,2),
    attempts INTEGER,
    updated_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    region VARCHAR(12),
    effective_date DATE,
    risk_band VARCHAR(12),
    due_date DATE,
    product_code VARCHAR(40),
    reason_code VARCHAR(40),
    account_id VARCHAR(40),
    active BOOLEAN,
    reference VARCHAR(40),
    currency VARCHAR(40),
    priority INTEGER
);

CREATE INDEX ix_withdrawal_note ON savings.withdrawal (note);
CREATE INDEX ix_withdrawal_branch_code ON savings.withdrawal (branch_code);
