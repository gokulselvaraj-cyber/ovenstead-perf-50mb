CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.document (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    amount NUMERIC(14,2),
    reference VARCHAR(40),
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    priority INTEGER,
    attempts INTEGER,
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    region VARCHAR(12),
    due_date DATE,
    external_id VARCHAR(40),
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    customer_id VARCHAR(40),
    account_id VARCHAR(40),
    note VARCHAR(40),
    fee_amount NUMERIC(14,2),
    term INTEGER,
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    effective_date DATE,
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    score INTEGER,
    active BOOLEAN
);

CREATE INDEX ix_document_reference ON documents.document (reference);
CREATE INDEX ix_document_expiry_date ON documents.document (expiry_date);
