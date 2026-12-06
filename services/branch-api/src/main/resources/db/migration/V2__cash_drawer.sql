CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.cash_drawer (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    reference VARCHAR(40),
    status VARCHAR(12),
    fee_amount NUMERIC(14,2),
    channel VARCHAR(12),
    effective_date DATE,
    approved_by VARCHAR(40),
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    currency VARCHAR(40),
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    score INTEGER,
    region VARCHAR(12),
    customer_id VARCHAR(40),
    active BOOLEAN,
    due_date DATE,
    reason_code VARCHAR(40),
    risk_band VARCHAR(12),
    term INTEGER,
    external_id VARCHAR(40),
    priority INTEGER,
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_cash_drawer_reference ON branch.cash_drawer (reference);
CREATE INDEX ix_cash_drawer_effective_date ON branch.cash_drawer (effective_date);
