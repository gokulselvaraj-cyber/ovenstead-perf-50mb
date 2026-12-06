CREATE SCHEMA IF NOT EXISTS reconciliation;

CREATE TABLE reconciliation.match_group (
    id VARCHAR(36) PRIMARY KEY,
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    external_id VARCHAR(40),
    active BOOLEAN,
    score INTEGER,
    status VARCHAR(12),
    expiry_date DATE,
    attempts INTEGER,
    effective_date DATE,
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    product_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    due_date DATE,
    channel VARCHAR(12),
    note VARCHAR(40),
    region VARCHAR(12),
    priority INTEGER,
    term INTEGER,
    reason_code VARCHAR(40),
    branch_code VARCHAR(40)
);

CREATE INDEX ix_match_group_account_id ON reconciliation.match_group (account_id);
CREATE INDEX ix_match_group_customer_id ON reconciliation.match_group (customer_id);
