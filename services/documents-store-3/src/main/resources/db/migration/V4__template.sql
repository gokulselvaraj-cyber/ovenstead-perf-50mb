CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.template (
    id VARCHAR(36) PRIMARY KEY,
    account_id VARCHAR(40),
    product_code VARCHAR(40),
    risk_band VARCHAR(12),
    priority INTEGER,
    status VARCHAR(12),
    reason_code VARCHAR(40),
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    fee_amount NUMERIC(14,2),
    region VARCHAR(12),
    due_date DATE,
    customer_id VARCHAR(40),
    external_id VARCHAR(40),
    channel VARCHAR(12),
    active BOOLEAN,
    score INTEGER,
    note VARCHAR(40),
    branch_code VARCHAR(40),
    effective_date DATE,
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    term INTEGER,
    attempts INTEGER
);

CREATE INDEX ix_template_account_id ON documents.template (account_id);
CREATE INDEX ix_template_product_code ON documents.template (product_code);
