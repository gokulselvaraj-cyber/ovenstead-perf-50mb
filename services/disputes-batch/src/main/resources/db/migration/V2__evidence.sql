CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.evidence (
    id VARCHAR(36) PRIMARY KEY,
    rate_percent NUMERIC(6,3),
    note VARCHAR(40),
    channel VARCHAR(12),
    expiry_date DATE,
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    score INTEGER,
    attempts INTEGER,
    account_id VARCHAR(40),
    product_code VARCHAR(40),
    branch_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    reference VARCHAR(40),
    priority INTEGER,
    customer_id VARCHAR(40),
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    created_at TIMESTAMPTZ,
    effective_date DATE,
    region VARCHAR(12),
    term INTEGER,
    due_date DATE,
    status VARCHAR(12),
    limit_amount NUMERIC(14,2),
    active BOOLEAN
);

CREATE INDEX ix_evidence_note ON disputes.evidence (note);
CREATE INDEX ix_evidence_expiry_date ON disputes.evidence (expiry_date);
