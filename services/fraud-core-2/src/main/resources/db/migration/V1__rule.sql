CREATE SCHEMA IF NOT EXISTS fraud;

CREATE TABLE fraud.rule (
    id VARCHAR(36) PRIMARY KEY,
    branch_code VARCHAR(40),
    expiry_date DATE,
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    score INTEGER,
    fee_amount NUMERIC(14,2),
    note VARCHAR(40),
    reason_code VARCHAR(40),
    term INTEGER,
    region VARCHAR(12),
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    due_date DATE,
    priority INTEGER,
    attempts INTEGER,
    reference VARCHAR(40),
    account_id VARCHAR(40),
    channel VARCHAR(12),
    active BOOLEAN,
    external_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    effective_date DATE,
    amount NUMERIC(14,2),
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    approved_by VARCHAR(40)
);

CREATE INDEX ix_rule_branch_code ON fraud.rule (branch_code);
CREATE INDEX ix_rule_expiry_date ON fraud.rule (expiry_date);
