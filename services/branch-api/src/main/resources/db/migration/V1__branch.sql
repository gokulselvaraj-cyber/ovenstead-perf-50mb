CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.branch (
    id VARCHAR(36) PRIMARY KEY,
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    active BOOLEAN,
    attempts INTEGER,
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    status VARCHAR(12),
    reference VARCHAR(40),
    effective_date DATE,
    expiry_date DATE,
    external_id VARCHAR(40),
    branch_code VARCHAR(40),
    due_date DATE,
    channel VARCHAR(12),
    currency VARCHAR(40),
    term INTEGER,
    customer_id VARCHAR(40),
    region VARCHAR(12),
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    fee_amount NUMERIC(14,2),
    score INTEGER,
    reason_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    product_code VARCHAR(40)
);

CREATE INDEX ix_branch_note ON branch.branch (note);
CREATE INDEX ix_branch_reference ON branch.branch (reference);
