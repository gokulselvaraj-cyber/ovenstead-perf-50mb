CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.evidence (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    expiry_date DATE,
    account_id VARCHAR(40),
    product_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    status VARCHAR(12),
    approved_by VARCHAR(40),
    created_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    effective_date DATE,
    note VARCHAR(40),
    region VARCHAR(12),
    score INTEGER,
    branch_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    term INTEGER,
    rate_percent NUMERIC(6,3),
    currency VARCHAR(40),
    priority INTEGER,
    customer_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    due_date DATE,
    active BOOLEAN,
    channel VARCHAR(12),
    attempts INTEGER,
    reference VARCHAR(40)
);

CREATE INDEX ix_evidence_external_id ON disputes.evidence (external_id);
CREATE INDEX ix_evidence_expiry_date ON disputes.evidence (expiry_date);
