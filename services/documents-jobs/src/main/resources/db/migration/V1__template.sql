CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.template (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    fee_amount NUMERIC(14,2),
    channel VARCHAR(12),
    product_code VARCHAR(40),
    currency VARCHAR(40),
    account_id VARCHAR(40),
    score INTEGER,
    region VARCHAR(12),
    note VARCHAR(40),
    active BOOLEAN,
    customer_id VARCHAR(40),
    priority INTEGER,
    approved_by VARCHAR(40),
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    expiry_date DATE,
    risk_band VARCHAR(12),
    due_date DATE,
    created_at TIMESTAMPTZ,
    reference VARCHAR(40),
    attempts INTEGER,
    term INTEGER
);

CREATE INDEX ix_template_external_id ON documents.template (external_id);
CREATE INDEX ix_template_reason_code ON documents.template (reason_code);
