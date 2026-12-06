CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.evidence (
    id VARCHAR(36) PRIMARY KEY,
    account_id VARCHAR(40),
    reference VARCHAR(40),
    active BOOLEAN,
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    score INTEGER,
    product_code VARCHAR(40),
    amount NUMERIC(14,2),
    attempts INTEGER,
    external_id VARCHAR(40),
    currency VARCHAR(40),
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    priority INTEGER,
    customer_id VARCHAR(40),
    due_date DATE,
    region VARCHAR(12),
    term INTEGER,
    approved_by VARCHAR(40),
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    expiry_date DATE,
    effective_date DATE,
    status VARCHAR(12),
    reason_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    channel VARCHAR(12),
    note VARCHAR(40)
);

CREATE INDEX ix_evidence_account_id ON disputes.evidence (account_id);
CREATE INDEX ix_evidence_reference ON disputes.evidence (reference);
