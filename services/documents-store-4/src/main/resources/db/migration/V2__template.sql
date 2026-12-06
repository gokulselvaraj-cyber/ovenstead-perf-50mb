CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.template (
    id VARCHAR(36) PRIMARY KEY,
    amount NUMERIC(14,2),
    account_id VARCHAR(40),
    score INTEGER,
    term INTEGER,
    status VARCHAR(12),
    risk_band VARCHAR(12),
    customer_id VARCHAR(40),
    reference VARCHAR(40),
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    expiry_date DATE,
    fee_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ,
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    effective_date DATE,
    due_date DATE,
    note VARCHAR(40),
    priority INTEGER,
    currency VARCHAR(40),
    branch_code VARCHAR(40),
    attempts INTEGER,
    region VARCHAR(12),
    limit_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    active BOOLEAN
);

CREATE INDEX ix_template_account_id ON documents.template (account_id);
CREATE INDEX ix_template_customer_id ON documents.template (customer_id);
