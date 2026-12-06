CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.cash_drawer (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    region VARCHAR(12),
    expiry_date DATE,
    status VARCHAR(12),
    term INTEGER,
    updated_at TIMESTAMPTZ,
    reference VARCHAR(40),
    active BOOLEAN,
    currency VARCHAR(40),
    external_id VARCHAR(40),
    channel VARCHAR(12),
    product_code VARCHAR(40),
    reason_code VARCHAR(40),
    effective_date DATE,
    risk_band VARCHAR(12),
    account_id VARCHAR(40),
    customer_id VARCHAR(40),
    attempts INTEGER,
    priority INTEGER,
    note VARCHAR(40),
    due_date DATE,
    score INTEGER,
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_cash_drawer_branch_code ON branch.cash_drawer (branch_code);
CREATE INDEX ix_cash_drawer_expiry_date ON branch.cash_drawer (expiry_date);
