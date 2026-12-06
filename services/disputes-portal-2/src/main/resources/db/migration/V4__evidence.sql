CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.evidence (
    id VARCHAR(36) PRIMARY KEY,
    limit_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    risk_band VARCHAR(12),
    score INTEGER,
    reference VARCHAR(40),
    region VARCHAR(12),
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    status VARCHAR(12),
    product_code VARCHAR(40),
    branch_code VARCHAR(40),
    priority INTEGER,
    active BOOLEAN,
    effective_date DATE,
    currency VARCHAR(40),
    account_id VARCHAR(40),
    expiry_date DATE,
    term INTEGER,
    external_id VARCHAR(40),
    attempts INTEGER,
    updated_at TIMESTAMPTZ,
    note VARCHAR(40),
    due_date DATE
);

CREATE INDEX ix_evidence_customer_id ON disputes.evidence (customer_id);
CREATE INDEX ix_evidence_reference ON disputes.evidence (reference);
