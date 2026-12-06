CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.template (
    id VARCHAR(36) PRIMARY KEY,
    account_id VARCHAR(40),
    currency VARCHAR(40),
    expiry_date DATE,
    attempts INTEGER,
    customer_id VARCHAR(40),
    active BOOLEAN,
    due_date DATE,
    branch_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    product_code VARCHAR(40),
    note VARCHAR(40),
    term INTEGER,
    channel VARCHAR(12),
    status VARCHAR(12),
    risk_band VARCHAR(12),
    approved_by VARCHAR(40),
    created_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    effective_date DATE,
    limit_amount NUMERIC(14,2),
    score INTEGER,
    reason_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    amount NUMERIC(14,2),
    reference VARCHAR(40),
    external_id VARCHAR(40),
    region VARCHAR(12)
);

CREATE INDEX ix_template_account_id ON documents.template (account_id);
CREATE INDEX ix_template_currency ON documents.template (currency);
