CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.document (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    risk_band VARCHAR(12),
    status VARCHAR(12),
    effective_date DATE,
    branch_code VARCHAR(40),
    product_code VARCHAR(40),
    priority INTEGER,
    note VARCHAR(40),
    created_at TIMESTAMPTZ,
    region VARCHAR(12),
    currency VARCHAR(40),
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    attempts INTEGER,
    score INTEGER,
    fee_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    due_date DATE,
    expiry_date DATE,
    channel VARCHAR(12),
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    active BOOLEAN,
    reference VARCHAR(40),
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_document_effective_date ON documents.document (effective_date);
CREATE INDEX ix_document_branch_code ON documents.document (branch_code);
