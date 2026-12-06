CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.evidence (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    fee_amount NUMERIC(14,2),
    region VARCHAR(12),
    note VARCHAR(40),
    amount NUMERIC(14,2),
    channel VARCHAR(12),
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    effective_date DATE,
    reason_code VARCHAR(40),
    score INTEGER,
    term INTEGER,
    rate_percent NUMERIC(6,3),
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    due_date DATE,
    attempts INTEGER,
    active BOOLEAN,
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    external_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    priority INTEGER,
    expiry_date DATE
);

CREATE INDEX ix_evidence_reference ON disputes.evidence (reference);
CREATE INDEX ix_evidence_note ON disputes.evidence (note);
