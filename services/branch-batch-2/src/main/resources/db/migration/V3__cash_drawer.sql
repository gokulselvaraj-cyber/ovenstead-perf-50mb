CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.cash_drawer (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    attempts INTEGER,
    effective_date DATE,
    region VARCHAR(12),
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    product_code VARCHAR(40),
    reference VARCHAR(40),
    account_id VARCHAR(40),
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    term INTEGER,
    rate_percent NUMERIC(6,3),
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    currency VARCHAR(40),
    due_date DATE,
    score INTEGER,
    status VARCHAR(12),
    channel VARCHAR(12),
    approved_by VARCHAR(40),
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    expiry_date DATE,
    priority INTEGER,
    active BOOLEAN
);

CREATE INDEX ix_cash_drawer_customer_id ON branch.cash_drawer (customer_id);
CREATE INDEX ix_cash_drawer_effective_date ON branch.cash_drawer (effective_date);
