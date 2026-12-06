CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.signature (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    due_date DATE,
    account_id VARCHAR(40),
    amount NUMERIC(14,2),
    reference VARCHAR(40),
    active BOOLEAN,
    created_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    priority INTEGER,
    attempts INTEGER,
    customer_id VARCHAR(40),
    effective_date DATE,
    status VARCHAR(12),
    term INTEGER,
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    channel VARCHAR(12),
    external_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    branch_code VARCHAR(40),
    note VARCHAR(40),
    score INTEGER,
    product_code VARCHAR(40),
    region VARCHAR(12)
);

CREATE INDEX ix_signature_approved_by ON documents.signature (approved_by);
CREATE INDEX ix_signature_currency ON documents.signature (currency);
