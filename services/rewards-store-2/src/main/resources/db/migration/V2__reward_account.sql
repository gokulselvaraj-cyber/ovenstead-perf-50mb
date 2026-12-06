CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.reward_account (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    expiry_date DATE,
    due_date DATE,
    external_id VARCHAR(40),
    attempts INTEGER,
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    effective_date DATE,
    note VARCHAR(40),
    currency VARCHAR(40),
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    score INTEGER,
    product_code VARCHAR(40),
    reason_code VARCHAR(40),
    priority INTEGER,
    term INTEGER,
    approved_by VARCHAR(40),
    region VARCHAR(12),
    updated_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    status VARCHAR(12),
    customer_id VARCHAR(40)
);

CREATE INDEX ix_reward_account_expiry_date ON rewards.reward_account (expiry_date);
CREATE INDEX ix_reward_account_due_date ON rewards.reward_account (due_date);
