CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.document (
    id VARCHAR(36) PRIMARY KEY,
    account_id VARCHAR(40),
    priority INTEGER,
    region VARCHAR(12),
    rate_percent NUMERIC(6,3),
    note VARCHAR(40),
    score INTEGER,
    reason_code VARCHAR(40),
    effective_date DATE,
    branch_code VARCHAR(40),
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    limit_amount NUMERIC(14,2),
    active BOOLEAN,
    updated_at TIMESTAMPTZ,
    due_date DATE,
    amount NUMERIC(14,2),
    reference VARCHAR(40),
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    term INTEGER,
    currency VARCHAR(40),
    channel VARCHAR(12),
    risk_band VARCHAR(12),
    expiry_date DATE,
    external_id VARCHAR(40),
    customer_id VARCHAR(40),
    attempts INTEGER
);

CREATE INDEX ix_document_account_id ON documents.document (account_id);
CREATE INDEX ix_document_note ON documents.document (note);
