CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.document (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    currency VARCHAR(40),
    effective_date DATE,
    risk_band VARCHAR(12),
    region VARCHAR(12),
    expiry_date DATE,
    score INTEGER,
    branch_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    reference VARCHAR(40),
    approved_by VARCHAR(40),
    account_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    due_date DATE,
    note VARCHAR(40),
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    term INTEGER,
    priority INTEGER,
    channel VARCHAR(12),
    limit_amount NUMERIC(14,2),
    active BOOLEAN,
    created_at TIMESTAMPTZ,
    reason_code VARCHAR(40)
);

CREATE INDEX ix_document_currency ON documents.document (currency);
CREATE INDEX ix_document_effective_date ON documents.document (effective_date);
