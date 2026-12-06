CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.reward_account (
    id VARCHAR(36) PRIMARY KEY,
    account_id VARCHAR(40),
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    product_code VARCHAR(40),
    branch_code VARCHAR(40),
    expiry_date DATE,
    attempts INTEGER,
    priority INTEGER,
    region VARCHAR(12),
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    note VARCHAR(40),
    active BOOLEAN,
    currency VARCHAR(40),
    due_date DATE,
    term INTEGER,
    effective_date DATE,
    fee_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    created_at TIMESTAMPTZ,
    score INTEGER,
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    channel VARCHAR(12),
    reference VARCHAR(40),
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_reward_account_account_id ON rewards.reward_account (account_id);
CREATE INDEX ix_reward_account_reason_code ON rewards.reward_account (reason_code);
