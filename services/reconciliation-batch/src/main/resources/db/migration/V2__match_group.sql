CREATE SCHEMA IF NOT EXISTS reconciliation;

CREATE TABLE reconciliation.match_group (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    risk_band VARCHAR(12),
    status VARCHAR(12),
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    limit_amount NUMERIC(14,2),
    term INTEGER,
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    branch_code VARCHAR(40),
    channel VARCHAR(12),
    due_date DATE,
    score INTEGER,
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    account_id VARCHAR(40),
    attempts INTEGER,
    approved_by VARCHAR(40),
    region VARCHAR(12),
    active BOOLEAN,
    external_id VARCHAR(40),
    reference VARCHAR(40),
    priority INTEGER
);

CREATE INDEX ix_match_group_customer_id ON reconciliation.match_group (customer_id);
CREATE INDEX ix_match_group_expiry_date ON reconciliation.match_group (expiry_date);
