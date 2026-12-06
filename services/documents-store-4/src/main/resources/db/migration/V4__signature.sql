CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.signature (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    effective_date DATE,
    risk_band VARCHAR(12),
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    term INTEGER,
    active BOOLEAN,
    branch_code VARCHAR(40),
    status VARCHAR(12),
    note VARCHAR(40),
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    score INTEGER,
    created_at TIMESTAMPTZ,
    region VARCHAR(12),
    due_date DATE,
    customer_id VARCHAR(40),
    attempts INTEGER,
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    channel VARCHAR(12),
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    reference VARCHAR(40),
    expiry_date DATE,
    priority INTEGER
);

CREATE INDEX ix_signature_approved_by ON documents.signature (approved_by);
CREATE INDEX ix_signature_effective_date ON documents.signature (effective_date);
