CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.template (
    id VARCHAR(36) PRIMARY KEY,
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    note VARCHAR(40),
    created_at TIMESTAMPTZ,
    region VARCHAR(12),
    due_date DATE,
    term INTEGER,
    channel VARCHAR(12),
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    reference VARCHAR(40),
    active BOOLEAN,
    customer_id VARCHAR(40),
    approved_by VARCHAR(40),
    score INTEGER,
    rate_percent NUMERIC(6,3),
    currency VARCHAR(40),
    attempts INTEGER,
    account_id VARCHAR(40),
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    status VARCHAR(12),
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    reason_code VARCHAR(40),
    expiry_date DATE,
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40)
);

CREATE INDEX ix_template_note ON documents.template (note);
CREATE INDEX ix_template_due_date ON documents.template (due_date);
