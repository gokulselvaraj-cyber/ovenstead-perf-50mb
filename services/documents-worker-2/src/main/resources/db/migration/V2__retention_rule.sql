CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.retention_rule (
    id VARCHAR(36) PRIMARY KEY,
    risk_band VARCHAR(12),
    product_code VARCHAR(40),
    account_id VARCHAR(40),
    score INTEGER,
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    due_date DATE,
    expiry_date DATE,
    reference VARCHAR(40),
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    term INTEGER,
    effective_date DATE,
    priority INTEGER,
    active BOOLEAN,
    rate_percent NUMERIC(6,3),
    channel VARCHAR(12),
    attempts INTEGER,
    amount NUMERIC(14,2),
    status VARCHAR(12),
    region VARCHAR(12),
    branch_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    note VARCHAR(40)
);

CREATE INDEX ix_retention_rule_product_code ON documents.retention_rule (product_code);
CREATE INDEX ix_retention_rule_account_id ON documents.retention_rule (account_id);
