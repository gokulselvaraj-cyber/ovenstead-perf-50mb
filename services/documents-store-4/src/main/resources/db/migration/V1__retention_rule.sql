CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.retention_rule (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    reference VARCHAR(40),
    branch_code VARCHAR(40),
    attempts INTEGER,
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    channel VARCHAR(12),
    term INTEGER,
    region VARCHAR(12),
    active BOOLEAN,
    priority INTEGER,
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    note VARCHAR(40),
    score INTEGER,
    external_id VARCHAR(40),
    reason_code VARCHAR(40),
    status VARCHAR(12),
    due_date DATE,
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_retention_rule_account_id ON documents.retention_rule (account_id);
CREATE INDEX ix_retention_rule_reference ON documents.retention_rule (reference);
