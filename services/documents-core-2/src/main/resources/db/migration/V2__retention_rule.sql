CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.retention_rule (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    active BOOLEAN,
    reason_code VARCHAR(40),
    account_id VARCHAR(40),
    score INTEGER,
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    term INTEGER,
    product_code VARCHAR(40),
    branch_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    region VARCHAR(12),
    effective_date DATE,
    note VARCHAR(40),
    priority INTEGER,
    due_date DATE,
    status VARCHAR(12),
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    channel VARCHAR(12),
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    expiry_date DATE,
    attempts INTEGER,
    external_id VARCHAR(40)
);

CREATE INDEX ix_retention_rule_customer_id ON documents.retention_rule (customer_id);
CREATE INDEX ix_retention_rule_reason_code ON documents.retention_rule (reason_code);
