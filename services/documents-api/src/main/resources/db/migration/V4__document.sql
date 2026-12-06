CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.document (
    id VARCHAR(36) PRIMARY KEY,
    risk_band VARCHAR(12),
    note VARCHAR(40),
    channel VARCHAR(12),
    attempts INTEGER,
    currency VARCHAR(40),
    fee_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    customer_id VARCHAR(40),
    external_id VARCHAR(40),
    status VARCHAR(12),
    score INTEGER,
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    effective_date DATE,
    expiry_date DATE,
    reference VARCHAR(40),
    created_at TIMESTAMPTZ,
    region VARCHAR(12),
    priority INTEGER,
    rate_percent NUMERIC(6,3),
    active BOOLEAN,
    due_date DATE,
    branch_code VARCHAR(40),
    product_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    term INTEGER,
    reason_code VARCHAR(40)
);

CREATE INDEX ix_document_note ON documents.document (note);
CREATE INDEX ix_document_currency ON documents.document (currency);
