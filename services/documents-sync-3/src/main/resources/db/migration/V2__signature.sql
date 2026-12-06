CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.signature (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    term INTEGER,
    channel VARCHAR(12),
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    expiry_date DATE,
    product_code VARCHAR(40),
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    priority INTEGER,
    status VARCHAR(12),
    score INTEGER,
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    branch_code VARCHAR(40),
    amount NUMERIC(14,2),
    region VARCHAR(12),
    account_id VARCHAR(40),
    due_date DATE,
    active BOOLEAN,
    external_id VARCHAR(40)
);

CREATE INDEX ix_signature_currency ON documents.signature (currency);
CREATE INDEX ix_signature_effective_date ON documents.signature (effective_date);
