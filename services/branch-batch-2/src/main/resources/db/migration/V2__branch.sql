CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.branch (
    id VARCHAR(36) PRIMARY KEY,
    reason_code VARCHAR(40),
    risk_band VARCHAR(12),
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    reference VARCHAR(40),
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    attempts INTEGER,
    score INTEGER,
    priority INTEGER,
    term INTEGER,
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    created_at TIMESTAMPTZ,
    region VARCHAR(12),
    amount NUMERIC(14,2),
    expiry_date DATE,
    note VARCHAR(40),
    due_date DATE,
    active BOOLEAN,
    branch_code VARCHAR(40),
    currency VARCHAR(40),
    account_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    channel VARCHAR(12),
    status VARCHAR(12),
    fee_amount NUMERIC(14,2)
);

CREATE INDEX ix_branch_reason_code ON branch.branch (reason_code);
CREATE INDEX ix_branch_customer_id ON branch.branch (customer_id);
