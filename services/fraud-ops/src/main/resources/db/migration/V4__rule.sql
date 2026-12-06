CREATE SCHEMA IF NOT EXISTS fraud;

CREATE TABLE fraud.rule (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    effective_date DATE,
    external_id VARCHAR(40),
    priority INTEGER,
    term INTEGER,
    reference VARCHAR(40),
    status VARCHAR(12),
    score INTEGER,
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    channel VARCHAR(12),
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    expiry_date DATE,
    region VARCHAR(12),
    currency VARCHAR(40),
    due_date DATE,
    note VARCHAR(40),
    risk_band VARCHAR(12),
    customer_id VARCHAR(40),
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    active BOOLEAN
);

CREATE INDEX ix_rule_effective_date ON fraud.rule (effective_date);
CREATE INDEX ix_rule_external_id ON fraud.rule (external_id);
