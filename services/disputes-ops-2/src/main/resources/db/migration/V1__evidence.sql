CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.evidence (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    attempts INTEGER,
    reason_code VARCHAR(40),
    risk_band VARCHAR(12),
    approved_by VARCHAR(40),
    note VARCHAR(40),
    priority INTEGER,
    due_date DATE,
    product_code VARCHAR(40),
    channel VARCHAR(12),
    created_at TIMESTAMPTZ,
    reference VARCHAR(40),
    external_id VARCHAR(40),
    active BOOLEAN,
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    score INTEGER,
    customer_id VARCHAR(40),
    account_id VARCHAR(40),
    region VARCHAR(12),
    limit_amount NUMERIC(14,2),
    status VARCHAR(12),
    branch_code VARCHAR(40),
    term INTEGER,
    effective_date DATE,
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2)
);

CREATE INDEX ix_evidence_currency ON disputes.evidence (currency);
CREATE INDEX ix_evidence_reason_code ON disputes.evidence (reason_code);
