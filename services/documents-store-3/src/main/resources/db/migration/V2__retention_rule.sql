CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.retention_rule (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    active BOOLEAN,
    updated_at TIMESTAMPTZ,
    attempts INTEGER,
    branch_code VARCHAR(40),
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    channel VARCHAR(12),
    product_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    score INTEGER,
    term INTEGER,
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    status VARCHAR(12),
    fee_amount NUMERIC(14,2),
    due_date DATE,
    reason_code VARCHAR(40),
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    risk_band VARCHAR(12),
    expiry_date DATE,
    currency VARCHAR(40),
    customer_id VARCHAR(40),
    region VARCHAR(12),
    note VARCHAR(40),
    amount NUMERIC(14,2),
    effective_date DATE
);

CREATE INDEX ix_retention_rule_reference ON documents.retention_rule (reference);
CREATE INDEX ix_retention_rule_branch_code ON documents.retention_rule (branch_code);
