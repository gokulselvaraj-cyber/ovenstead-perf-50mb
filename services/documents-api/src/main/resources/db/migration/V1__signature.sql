CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.signature (
    id VARCHAR(36) PRIMARY KEY,
    expiry_date DATE,
    attempts INTEGER,
    active BOOLEAN,
    term INTEGER,
    external_id VARCHAR(40),
    reason_code VARCHAR(40),
    effective_date DATE,
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ,
    score INTEGER,
    approved_by VARCHAR(40),
    reference VARCHAR(40),
    note VARCHAR(40),
    account_id VARCHAR(40),
    region VARCHAR(12),
    fee_amount NUMERIC(14,2),
    status VARCHAR(12),
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    amount NUMERIC(14,2),
    currency VARCHAR(40),
    channel VARCHAR(12),
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    due_date DATE,
    customer_id VARCHAR(40)
);

CREATE INDEX ix_signature_expiry_date ON documents.signature (expiry_date);
CREATE INDEX ix_signature_external_id ON documents.signature (external_id);
