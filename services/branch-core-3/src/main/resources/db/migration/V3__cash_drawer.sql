CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.cash_drawer (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    active BOOLEAN,
    due_date DATE,
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    reference VARCHAR(40),
    effective_date DATE,
    approved_by VARCHAR(40),
    account_id VARCHAR(40),
    score INTEGER,
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    channel VARCHAR(12),
    term INTEGER,
    rate_percent NUMERIC(6,3),
    amount NUMERIC(14,2),
    priority INTEGER,
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    attempts INTEGER,
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    branch_code VARCHAR(40),
    region VARCHAR(12),
    note VARCHAR(40),
    external_id VARCHAR(40)
);

CREATE INDEX ix_cash_drawer_due_date ON branch.cash_drawer (due_date);
CREATE INDEX ix_cash_drawer_currency ON branch.cash_drawer (currency);
