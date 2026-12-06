CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.template (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    status VARCHAR(12),
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    fee_amount NUMERIC(14,2),
    active BOOLEAN,
    reference VARCHAR(40),
    risk_band VARCHAR(12),
    effective_date DATE,
    term INTEGER,
    approved_by VARCHAR(40),
    reason_code VARCHAR(40),
    amount NUMERIC(14,2),
    due_date DATE,
    note VARCHAR(40),
    product_code VARCHAR(40),
    account_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    currency VARCHAR(40),
    created_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    priority INTEGER,
    expiry_date DATE,
    region VARCHAR(12),
    attempts INTEGER,
    updated_at TIMESTAMPTZ,
    score INTEGER,
    channel VARCHAR(12)
);

CREATE INDEX ix_template_external_id ON documents.template (external_id);
CREATE INDEX ix_template_branch_code ON documents.template (branch_code);
