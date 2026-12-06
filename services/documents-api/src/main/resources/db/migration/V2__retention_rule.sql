CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.retention_rule (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    status VARCHAR(12),
    external_id VARCHAR(40),
    approved_by VARCHAR(40),
    reason_code VARCHAR(40),
    reference VARCHAR(40),
    branch_code VARCHAR(40),
    priority INTEGER,
    rate_percent NUMERIC(6,3),
    active BOOLEAN,
    currency VARCHAR(40),
    amount NUMERIC(14,2),
    effective_date DATE,
    term INTEGER,
    attempts INTEGER,
    product_code VARCHAR(40),
    account_id VARCHAR(40),
    score INTEGER,
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    due_date DATE,
    fee_amount NUMERIC(14,2),
    note VARCHAR(40),
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    created_at TIMESTAMPTZ
);

CREATE INDEX ix_retention_rule_customer_id ON documents.retention_rule (customer_id);
CREATE INDEX ix_retention_rule_external_id ON documents.retention_rule (external_id);
