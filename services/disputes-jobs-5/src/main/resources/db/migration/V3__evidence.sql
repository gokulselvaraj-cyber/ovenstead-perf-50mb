CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.evidence (
    id VARCHAR(36) PRIMARY KEY,
    expiry_date DATE,
    effective_date DATE,
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    customer_id VARCHAR(40),
    note VARCHAR(40),
    product_code VARCHAR(40),
    score INTEGER,
    attempts INTEGER,
    region VARCHAR(12),
    reason_code VARCHAR(40),
    active BOOLEAN,
    created_at TIMESTAMPTZ,
    channel VARCHAR(12),
    limit_amount NUMERIC(14,2),
    due_date DATE,
    reference VARCHAR(40),
    risk_band VARCHAR(12),
    term INTEGER,
    rate_percent NUMERIC(6,3),
    priority INTEGER,
    currency VARCHAR(40),
    external_id VARCHAR(40),
    account_id VARCHAR(40),
    amount NUMERIC(14,2)
);

CREATE INDEX ix_evidence_expiry_date ON disputes.evidence (expiry_date);
CREATE INDEX ix_evidence_effective_date ON disputes.evidence (effective_date);
