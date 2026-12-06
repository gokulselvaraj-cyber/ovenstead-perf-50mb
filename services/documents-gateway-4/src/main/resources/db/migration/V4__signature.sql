CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.signature (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    reference VARCHAR(40),
    currency VARCHAR(40),
    term INTEGER,
    score INTEGER,
    approved_by VARCHAR(40),
    risk_band VARCHAR(12),
    reason_code VARCHAR(40),
    attempts INTEGER,
    branch_code VARCHAR(40),
    channel VARCHAR(12),
    region VARCHAR(12),
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    fee_amount NUMERIC(14,2),
    due_date DATE,
    active BOOLEAN,
    note VARCHAR(40),
    account_id VARCHAR(40),
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    created_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    effective_date DATE,
    expiry_date DATE,
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_signature_reference ON documents.signature (reference);
CREATE INDEX ix_signature_currency ON documents.signature (currency);
