CREATE SCHEMA IF NOT EXISTS reconciliation;

CREATE TABLE reconciliation.match_group (
    id VARCHAR(36) PRIMARY KEY,
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    due_date DATE,
    expiry_date DATE,
    channel VARCHAR(12),
    reference VARCHAR(40),
    created_at TIMESTAMPTZ,
    effective_date DATE,
    amount NUMERIC(14,2),
    region VARCHAR(12),
    score INTEGER,
    customer_id VARCHAR(40),
    branch_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    status VARCHAR(12),
    term INTEGER,
    attempts INTEGER,
    account_id VARCHAR(40),
    active BOOLEAN,
    priority INTEGER,
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    note VARCHAR(40)
);

CREATE INDEX ix_match_group_reason_code ON reconciliation.match_group (reason_code);
CREATE INDEX ix_match_group_approved_by ON reconciliation.match_group (approved_by);
