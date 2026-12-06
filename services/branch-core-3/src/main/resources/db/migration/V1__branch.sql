CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.branch (
    id VARCHAR(36) PRIMARY KEY,
    region VARCHAR(12),
    due_date DATE,
    external_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    effective_date DATE,
    expiry_date DATE,
    amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    status VARCHAR(12),
    customer_id VARCHAR(40),
    term INTEGER,
    product_code VARCHAR(40),
    note VARCHAR(40),
    channel VARCHAR(12),
    branch_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    currency VARCHAR(40),
    score INTEGER,
    attempts INTEGER,
    reference VARCHAR(40),
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    priority INTEGER
);

CREATE INDEX ix_branch_due_date ON branch.branch (due_date);
CREATE INDEX ix_branch_external_id ON branch.branch (external_id);
