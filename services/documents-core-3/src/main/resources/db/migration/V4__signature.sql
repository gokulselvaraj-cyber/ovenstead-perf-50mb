CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.signature (
    id VARCHAR(36) PRIMARY KEY,
    updated_at TIMESTAMPTZ,
    channel VARCHAR(12),
    score INTEGER,
    reference VARCHAR(40),
    approved_by VARCHAR(40),
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    priority INTEGER,
    created_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    active BOOLEAN,
    effective_date DATE,
    due_date DATE,
    risk_band VARCHAR(12),
    external_id VARCHAR(40),
    status VARCHAR(12),
    term INTEGER,
    reason_code VARCHAR(40),
    note VARCHAR(40),
    attempts INTEGER,
    expiry_date DATE,
    currency VARCHAR(40),
    product_code VARCHAR(40),
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    region VARCHAR(12),
    fee_amount NUMERIC(14,2)
);

CREATE INDEX ix_signature_reference ON documents.signature (reference);
CREATE INDEX ix_signature_approved_by ON documents.signature (approved_by);
