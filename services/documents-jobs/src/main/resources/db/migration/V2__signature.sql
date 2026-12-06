CREATE SCHEMA IF NOT EXISTS documents;

CREATE TABLE documents.signature (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    channel VARCHAR(12),
    branch_code VARCHAR(40),
    currency VARCHAR(40),
    expiry_date DATE,
    approved_by VARCHAR(40),
    external_id VARCHAR(40),
    due_date DATE,
    product_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    term INTEGER,
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    effective_date DATE,
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    attempts INTEGER,
    note VARCHAR(40),
    created_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    region VARCHAR(12),
    account_id VARCHAR(40),
    customer_id VARCHAR(40),
    score INTEGER
);

CREATE INDEX ix_signature_reason_code ON documents.signature (reason_code);
CREATE INDEX ix_signature_branch_code ON documents.signature (branch_code);
