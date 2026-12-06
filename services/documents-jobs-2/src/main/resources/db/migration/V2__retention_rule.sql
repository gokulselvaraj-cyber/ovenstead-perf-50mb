CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.retention_rule (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    product_code VARCHAR(40),
    expiry_date DATE,
    reference VARCHAR(40),
    customer_id VARCHAR(40),
    risk_band VARCHAR(12),
    created_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    due_date DATE,
    priority INTEGER,
    score INTEGER,
    term INTEGER,
    branch_code VARCHAR(40),
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    active BOOLEAN,
    note VARCHAR(40),
    currency VARCHAR(40),
    account_id VARCHAR(40),
    channel VARCHAR(12),
    region VARCHAR(12),
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    external_id VARCHAR(40),
    amount NUMERIC(14,2)
);

CREATE INDEX ix_retention_rule_product_code ON documents.retention_rule (product_code);
CREATE INDEX ix_retention_rule_expiry_date ON documents.retention_rule (expiry_date);
