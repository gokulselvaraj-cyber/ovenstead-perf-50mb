CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.signature (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    priority INTEGER,
    risk_band VARCHAR(12),
    active BOOLEAN,
    reason_code VARCHAR(40),
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    effective_date DATE,
    approved_by VARCHAR(40),
    limit_amount NUMERIC(14,2),
    status VARCHAR(12),
    expiry_date DATE,
    customer_id VARCHAR(40),
    product_code VARCHAR(40),
    region VARCHAR(12),
    due_date DATE,
    updated_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    attempts INTEGER,
    currency VARCHAR(40),
    created_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    term INTEGER,
    channel VARCHAR(12),
    note VARCHAR(40)
);

CREATE INDEX ix_signature_reason_code ON documents.signature (reason_code);
CREATE INDEX ix_signature_reference ON documents.signature (reference);
