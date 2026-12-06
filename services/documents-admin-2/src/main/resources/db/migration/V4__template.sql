CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.template (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    note VARCHAR(40),
    reference VARCHAR(40),
    attempts INTEGER,
    effective_date DATE,
    created_at TIMESTAMPTZ,
    term INTEGER,
    approved_by VARCHAR(40),
    active BOOLEAN,
    account_id VARCHAR(40),
    due_date DATE,
    fee_amount NUMERIC(14,2),
    score INTEGER,
    rate_percent NUMERIC(6,3),
    priority INTEGER,
    currency VARCHAR(40),
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    risk_band VARCHAR(12),
    expiry_date DATE,
    channel VARCHAR(12),
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    region VARCHAR(12)
);

CREATE INDEX ix_template_reason_code ON documents.template (reason_code);
CREATE INDEX ix_template_customer_id ON documents.template (customer_id);
