CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.cash_drawer (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    region VARCHAR(12),
    priority INTEGER,
    status VARCHAR(12),
    risk_band VARCHAR(12),
    external_id VARCHAR(40),
    score INTEGER,
    fee_amount NUMERIC(14,2),
    note VARCHAR(40),
    due_date DATE,
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    reference VARCHAR(40),
    effective_date DATE,
    currency VARCHAR(40),
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    term INTEGER,
    attempts INTEGER,
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    active BOOLEAN,
    channel VARCHAR(12),
    customer_id VARCHAR(40),
    reason_code VARCHAR(40)
);

CREATE INDEX ix_cash_drawer_external_id ON branch.cash_drawer (external_id);
CREATE INDEX ix_cash_drawer_note ON branch.cash_drawer (note);
