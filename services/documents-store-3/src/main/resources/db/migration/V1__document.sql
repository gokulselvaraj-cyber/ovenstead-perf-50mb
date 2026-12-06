CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.document (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    product_code VARCHAR(40),
    expiry_date DATE,
    rate_percent NUMERIC(6,3),
    customer_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    priority INTEGER,
    note VARCHAR(40),
    channel VARCHAR(12),
    limit_amount NUMERIC(14,2),
    due_date DATE,
    approved_by VARCHAR(40),
    reference VARCHAR(40),
    term INTEGER,
    external_id VARCHAR(40),
    currency VARCHAR(40),
    branch_code VARCHAR(40),
    reason_code VARCHAR(40),
    effective_date DATE,
    region VARCHAR(12),
    score INTEGER,
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    active BOOLEAN,
    attempts INTEGER,
    fee_amount NUMERIC(14,2)
);

CREATE INDEX ix_document_product_code ON documents.document (product_code);
CREATE INDEX ix_document_expiry_date ON documents.document (expiry_date);
