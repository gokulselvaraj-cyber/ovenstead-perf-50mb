CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.evidence (
    id VARCHAR(36) PRIMARY KEY,
    priority INTEGER,
    branch_code VARCHAR(40),
    effective_date DATE,
    account_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    fee_amount NUMERIC(14,2),
    region VARCHAR(12),
    currency VARCHAR(40),
    attempts INTEGER,
    limit_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    external_id VARCHAR(40),
    customer_id VARCHAR(40),
    active BOOLEAN,
    status VARCHAR(12),
    score INTEGER,
    channel VARCHAR(12),
    created_at TIMESTAMPTZ,
    reference VARCHAR(40),
    due_date DATE,
    risk_band VARCHAR(12),
    term INTEGER,
    product_code VARCHAR(40),
    note VARCHAR(40),
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    expiry_date DATE
);

CREATE INDEX ix_evidence_branch_code ON disputes.evidence (branch_code);
CREATE INDEX ix_evidence_effective_date ON disputes.evidence (effective_date);
