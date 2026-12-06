CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.retention_rule (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    amount NUMERIC(14,2),
    priority INTEGER,
    external_id VARCHAR(40),
    expiry_date DATE,
    currency VARCHAR(40),
    risk_band VARCHAR(12),
    fee_amount NUMERIC(14,2),
    effective_date DATE,
    product_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    due_date DATE,
    reference VARCHAR(40),
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    approved_by VARCHAR(40),
    attempts INTEGER,
    channel VARCHAR(12),
    active BOOLEAN,
    branch_code VARCHAR(40),
    status VARCHAR(12),
    term INTEGER,
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    region VARCHAR(12)
);

CREATE INDEX ix_retention_rule_external_id ON documents.retention_rule (external_id);
CREATE INDEX ix_retention_rule_expiry_date ON documents.retention_rule (expiry_date);
