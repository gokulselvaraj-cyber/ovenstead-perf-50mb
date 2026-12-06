CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.template (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    score INTEGER,
    amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    due_date DATE,
    region VARCHAR(12),
    status VARCHAR(12),
    product_code VARCHAR(40),
    active BOOLEAN,
    effective_date DATE,
    customer_id VARCHAR(40),
    expiry_date DATE,
    branch_code VARCHAR(40),
    attempts INTEGER,
    risk_band VARCHAR(12),
    priority INTEGER,
    reference VARCHAR(40),
    channel VARCHAR(12),
    account_id VARCHAR(40),
    currency VARCHAR(40),
    note VARCHAR(40),
    external_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    term INTEGER,
    reason_code VARCHAR(40),
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_template_approved_by ON documents.template (approved_by);
CREATE INDEX ix_template_due_date ON documents.template (due_date);
