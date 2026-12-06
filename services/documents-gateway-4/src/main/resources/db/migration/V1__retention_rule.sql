CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.retention_rule (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    active BOOLEAN,
    branch_code VARCHAR(40),
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    external_id VARCHAR(40),
    account_id VARCHAR(40),
    product_code VARCHAR(40),
    risk_band VARCHAR(12),
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    status VARCHAR(12),
    effective_date DATE,
    term INTEGER,
    channel VARCHAR(12),
    created_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    due_date DATE,
    reference VARCHAR(40),
    expiry_date DATE,
    score INTEGER,
    region VARCHAR(12),
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_retention_rule_note ON documents.retention_rule (note);
CREATE INDEX ix_retention_rule_branch_code ON documents.retention_rule (branch_code);
