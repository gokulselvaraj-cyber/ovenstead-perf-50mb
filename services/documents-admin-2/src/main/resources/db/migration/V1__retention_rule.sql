CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.retention_rule (
    id VARCHAR(36) PRIMARY KEY,
    effective_date DATE,
    external_id VARCHAR(40),
    due_date DATE,
    note VARCHAR(40),
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    region VARCHAR(12),
    amount NUMERIC(14,2),
    score INTEGER,
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    term INTEGER,
    account_id VARCHAR(40),
    expiry_date DATE,
    active BOOLEAN,
    priority INTEGER,
    reference VARCHAR(40),
    updated_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    fee_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    attempts INTEGER,
    channel VARCHAR(12),
    status VARCHAR(12),
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    branch_code VARCHAR(40)
);

CREATE INDEX ix_retention_rule_effective_date ON documents.retention_rule (effective_date);
CREATE INDEX ix_retention_rule_external_id ON documents.retention_rule (external_id);
