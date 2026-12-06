CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.template (
    id VARCHAR(36) PRIMARY KEY,
    region VARCHAR(12),
    updated_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    status VARCHAR(12),
    approved_by VARCHAR(40),
    reason_code VARCHAR(40),
    risk_band VARCHAR(12),
    limit_amount NUMERIC(14,2),
    expiry_date DATE,
    term INTEGER,
    customer_id VARCHAR(40),
    effective_date DATE,
    rate_percent NUMERIC(6,3),
    account_id VARCHAR(40),
    product_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    channel VARCHAR(12),
    note VARCHAR(40),
    due_date DATE,
    created_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    attempts INTEGER,
    branch_code VARCHAR(40),
    currency VARCHAR(40),
    reference VARCHAR(40),
    score INTEGER,
    active BOOLEAN,
    priority INTEGER
);

CREATE INDEX ix_template_external_id ON documents.template (external_id);
CREATE INDEX ix_template_approved_by ON documents.template (approved_by);
