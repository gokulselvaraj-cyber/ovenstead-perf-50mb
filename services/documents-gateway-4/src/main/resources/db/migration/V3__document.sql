CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.document (
    id VARCHAR(36) PRIMARY KEY,
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    attempts INTEGER,
    channel VARCHAR(12),
    created_at TIMESTAMPTZ,
    priority INTEGER,
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    reason_code VARCHAR(40),
    effective_date DATE,
    product_code VARCHAR(40),
    reference VARCHAR(40),
    score INTEGER,
    region VARCHAR(12),
    term INTEGER,
    approved_by VARCHAR(40),
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    currency VARCHAR(40),
    amount NUMERIC(14,2),
    expiry_date DATE,
    note VARCHAR(40),
    due_date DATE,
    active BOOLEAN
);

CREATE INDEX ix_document_branch_code ON documents.document (branch_code);
CREATE INDEX ix_document_customer_id ON documents.document (customer_id);
