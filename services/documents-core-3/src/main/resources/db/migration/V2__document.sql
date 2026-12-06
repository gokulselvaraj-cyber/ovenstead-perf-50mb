CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.document (
    id VARCHAR(36) PRIMARY KEY,
    due_date DATE,
    created_at TIMESTAMPTZ,
    reference VARCHAR(40),
    reason_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    risk_band VARCHAR(12),
    active BOOLEAN,
    branch_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    priority INTEGER,
    amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    expiry_date DATE,
    external_id VARCHAR(40),
    attempts INTEGER,
    region VARCHAR(12),
    customer_id VARCHAR(40),
    currency VARCHAR(40),
    account_id VARCHAR(40),
    effective_date DATE,
    approved_by VARCHAR(40),
    status VARCHAR(12),
    note VARCHAR(40),
    product_code VARCHAR(40),
    channel VARCHAR(12),
    term INTEGER,
    score INTEGER,
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_document_due_date ON documents.document (due_date);
CREATE INDEX ix_document_reference ON documents.document (reference);
