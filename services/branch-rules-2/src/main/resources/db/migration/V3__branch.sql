CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.branch (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    external_id VARCHAR(40),
    status VARCHAR(12),
    customer_id VARCHAR(40),
    due_date DATE,
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    channel VARCHAR(12),
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    term INTEGER,
    amount NUMERIC(14,2),
    score INTEGER,
    effective_date DATE,
    limit_amount NUMERIC(14,2),
    expiry_date DATE,
    currency VARCHAR(40),
    reference VARCHAR(40),
    risk_band VARCHAR(12),
    account_id VARCHAR(40),
    region VARCHAR(12),
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    priority INTEGER,
    note VARCHAR(40),
    fee_amount NUMERIC(14,2),
    approved_by VARCHAR(40)
);

CREATE INDEX ix_branch_external_id ON branch.branch (external_id);
CREATE INDEX ix_branch_customer_id ON branch.branch (customer_id);
