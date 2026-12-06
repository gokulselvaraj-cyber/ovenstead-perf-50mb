CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.document (
    id VARCHAR(36) PRIMARY KEY,
    product_code VARCHAR(40),
    reference VARCHAR(40),
    term INTEGER,
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    active BOOLEAN,
    due_date DATE,
    external_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    region VARCHAR(12),
    status VARCHAR(12),
    currency VARCHAR(40),
    amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    branch_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    priority INTEGER,
    note VARCHAR(40),
    effective_date DATE,
    approved_by VARCHAR(40),
    score INTEGER,
    expiry_date DATE,
    channel VARCHAR(12),
    account_id VARCHAR(40),
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_document_product_code ON documents.document (product_code);
CREATE INDEX ix_document_reference ON documents.document (reference);
