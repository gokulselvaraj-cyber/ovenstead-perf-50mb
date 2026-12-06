CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.document (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    note VARCHAR(40),
    priority INTEGER,
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    term INTEGER,
    due_date DATE,
    rate_percent NUMERIC(6,3),
    risk_band VARCHAR(12),
    external_id VARCHAR(40),
    branch_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    score INTEGER,
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    account_id VARCHAR(40),
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    effective_date DATE,
    region VARCHAR(12),
    attempts INTEGER,
    status VARCHAR(12),
    customer_id VARCHAR(40),
    active BOOLEAN
);

CREATE INDEX ix_document_currency ON documents.document (currency);
CREATE INDEX ix_document_note ON documents.document (note);
