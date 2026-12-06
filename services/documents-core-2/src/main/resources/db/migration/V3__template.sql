CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.template (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    expiry_date DATE,
    region VARCHAR(12),
    reason_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    due_date DATE,
    currency VARCHAR(40),
    customer_id VARCHAR(40),
    approved_by VARCHAR(40),
    status VARCHAR(12),
    product_code VARCHAR(40),
    score INTEGER,
    effective_date DATE,
    term INTEGER,
    risk_band VARCHAR(12),
    updated_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    priority INTEGER,
    channel VARCHAR(12),
    active BOOLEAN,
    external_id VARCHAR(40),
    amount NUMERIC(14,2)
);

CREATE INDEX ix_template_note ON documents.template (note);
CREATE INDEX ix_template_expiry_date ON documents.template (expiry_date);
