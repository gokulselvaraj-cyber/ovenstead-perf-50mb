CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.signature (
    id VARCHAR(36) PRIMARY KEY,
    priority INTEGER,
    active BOOLEAN,
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    status VARCHAR(12),
    attempts INTEGER,
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    channel VARCHAR(12),
    limit_amount NUMERIC(14,2),
    term INTEGER,
    branch_code VARCHAR(40),
    customer_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    due_date DATE,
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    reason_code VARCHAR(40),
    expiry_date DATE,
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    score INTEGER,
    external_id VARCHAR(40),
    region VARCHAR(12),
    effective_date DATE,
    approved_by VARCHAR(40),
    account_id VARCHAR(40),
    note VARCHAR(40)
);

CREATE INDEX ix_signature_currency ON documents.signature (currency);
CREATE INDEX ix_signature_branch_code ON documents.signature (branch_code);
