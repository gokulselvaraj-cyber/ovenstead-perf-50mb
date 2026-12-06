CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.retention_rule (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    score INTEGER,
    amount NUMERIC(14,2),
    channel VARCHAR(12),
    term INTEGER,
    product_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    priority INTEGER,
    reason_code VARCHAR(40),
    reference VARCHAR(40),
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    risk_band VARCHAR(12),
    updated_at TIMESTAMPTZ,
    region VARCHAR(12),
    expiry_date DATE,
    customer_id VARCHAR(40),
    status VARCHAR(12),
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    effective_date DATE,
    due_date DATE,
    limit_amount NUMERIC(14,2),
    active BOOLEAN,
    note VARCHAR(40),
    branch_code VARCHAR(40)
);

CREATE INDEX ix_retention_rule_approved_by ON documents.retention_rule (approved_by);
CREATE INDEX ix_retention_rule_product_code ON documents.retention_rule (product_code);
