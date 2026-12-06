CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.template (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    region VARCHAR(12),
    reason_code VARCHAR(40),
    reference VARCHAR(40),
    priority INTEGER,
    customer_id VARCHAR(40),
    account_id VARCHAR(40),
    status VARCHAR(12),
    score INTEGER,
    due_date DATE,
    limit_amount NUMERIC(14,2),
    term INTEGER,
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    active BOOLEAN,
    note VARCHAR(40),
    branch_code VARCHAR(40),
    approved_by VARCHAR(40),
    external_id VARCHAR(40),
    effective_date DATE,
    channel VARCHAR(12),
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    expiry_date DATE
);

CREATE INDEX ix_template_reason_code ON documents.template (reason_code);
CREATE INDEX ix_template_reference ON documents.template (reference);
