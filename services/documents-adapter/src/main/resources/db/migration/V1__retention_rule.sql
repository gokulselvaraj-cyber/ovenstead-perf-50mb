CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.retention_rule (
    id VARCHAR(36) PRIMARY KEY,
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    account_id VARCHAR(40),
    active BOOLEAN,
    note VARCHAR(40),
    status VARCHAR(12),
    attempts INTEGER,
    due_date DATE,
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    reference VARCHAR(40),
    fee_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    channel VARCHAR(12),
    term INTEGER,
    amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    currency VARCHAR(40),
    score INTEGER,
    expiry_date DATE,
    effective_date DATE,
    customer_id VARCHAR(40)
);

CREATE INDEX ix_retention_rule_branch_code ON documents.retention_rule (branch_code);
CREATE INDEX ix_retention_rule_account_id ON documents.retention_rule (account_id);
