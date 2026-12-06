CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.signature (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    fee_amount NUMERIC(14,2),
    score INTEGER,
    external_id VARCHAR(40),
    channel VARCHAR(12),
    active BOOLEAN,
    region VARCHAR(12),
    due_date DATE,
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    account_id VARCHAR(40),
    currency VARCHAR(40),
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    note VARCHAR(40),
    attempts INTEGER,
    risk_band VARCHAR(12),
    amount NUMERIC(14,2),
    priority INTEGER,
    approved_by VARCHAR(40),
    status VARCHAR(12),
    expiry_date DATE,
    effective_date DATE
);

CREATE INDEX ix_signature_external_id ON documents.signature (external_id);
CREATE INDEX ix_signature_due_date ON documents.signature (due_date);
