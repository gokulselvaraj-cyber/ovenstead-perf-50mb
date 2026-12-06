CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.document (
    id VARCHAR(36) PRIMARY KEY,
    region VARCHAR(12),
    note VARCHAR(40),
    updated_at TIMESTAMPTZ,
    attempts INTEGER,
    priority INTEGER,
    account_id VARCHAR(40),
    effective_date DATE,
    branch_code VARCHAR(40),
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    active BOOLEAN,
    customer_id VARCHAR(40),
    reason_code VARCHAR(40),
    currency VARCHAR(40),
    product_code VARCHAR(40),
    expiry_date DATE,
    channel VARCHAR(12),
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    status VARCHAR(12),
    due_date DATE,
    rate_percent NUMERIC(6,3),
    score INTEGER,
    approved_by VARCHAR(40),
    term INTEGER
);

CREATE INDEX ix_document_note ON documents.document (note);
CREATE INDEX ix_document_account_id ON documents.document (account_id);
