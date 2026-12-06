CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.signature (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    effective_date DATE,
    amount NUMERIC(14,2),
    priority INTEGER,
    approved_by VARCHAR(40),
    branch_code VARCHAR(40),
    due_date DATE,
    account_id VARCHAR(40),
    term INTEGER,
    reference VARCHAR(40),
    attempts INTEGER,
    score INTEGER,
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    region VARCHAR(12),
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    product_code VARCHAR(40),
    active BOOLEAN,
    reason_code VARCHAR(40)
);

CREATE INDEX ix_signature_currency ON documents.signature (currency);
CREATE INDEX ix_signature_effective_date ON documents.signature (effective_date);
