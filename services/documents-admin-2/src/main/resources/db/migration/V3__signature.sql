CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.signature (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    amount NUMERIC(14,2),
    priority INTEGER,
    account_id VARCHAR(40),
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    reference VARCHAR(40),
    note VARCHAR(40),
    effective_date DATE,
    expiry_date DATE,
    product_code VARCHAR(40),
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    due_date DATE,
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    score INTEGER,
    approved_by VARCHAR(40),
    region VARCHAR(12),
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    customer_id VARCHAR(40),
    branch_code VARCHAR(40),
    external_id VARCHAR(40),
    risk_band VARCHAR(12),
    term INTEGER
);

CREATE INDEX ix_signature_account_id ON documents.signature (account_id);
CREATE INDEX ix_signature_reason_code ON documents.signature (reason_code);
