CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.cash_drawer (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    created_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    term INTEGER,
    amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    score INTEGER,
    effective_date DATE,
    approved_by VARCHAR(40),
    region VARCHAR(12),
    fee_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    active BOOLEAN,
    priority INTEGER,
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    attempts INTEGER,
    reference VARCHAR(40),
    status VARCHAR(12),
    due_date DATE,
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    customer_id VARCHAR(40)
);

CREATE INDEX ix_cash_drawer_note ON branch.cash_drawer (note);
CREATE INDEX ix_cash_drawer_branch_code ON branch.cash_drawer (branch_code);
