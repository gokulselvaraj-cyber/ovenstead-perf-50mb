CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.reward_account (
    id VARCHAR(36) PRIMARY KEY,
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    active BOOLEAN,
    external_id VARCHAR(40),
    currency VARCHAR(40),
    region VARCHAR(12),
    customer_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    due_date DATE,
    priority INTEGER,
    approved_by VARCHAR(40),
    account_id VARCHAR(40),
    score INTEGER,
    expiry_date DATE,
    channel VARCHAR(12),
    rate_percent NUMERIC(6,3),
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    status VARCHAR(12),
    term INTEGER,
    note VARCHAR(40),
    effective_date DATE,
    attempts INTEGER,
    limit_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    product_code VARCHAR(40)
);

CREATE INDEX ix_reward_account_external_id ON rewards.reward_account (external_id);
CREATE INDEX ix_reward_account_currency ON rewards.reward_account (currency);
