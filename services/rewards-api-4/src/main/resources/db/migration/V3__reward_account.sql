CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.reward_account (
    id VARCHAR(36) PRIMARY KEY,
    rate_percent NUMERIC(6,3),
    amount NUMERIC(14,2),
    note VARCHAR(40),
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    effective_date DATE,
    score INTEGER,
    currency VARCHAR(40),
    channel VARCHAR(12),
    customer_id VARCHAR(40),
    attempts INTEGER,
    external_id VARCHAR(40),
    status VARCHAR(12),
    account_id VARCHAR(40),
    approved_by VARCHAR(40),
    term INTEGER,
    priority INTEGER,
    due_date DATE,
    product_code VARCHAR(40),
    risk_band VARCHAR(12),
    active BOOLEAN,
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    branch_code VARCHAR(40),
    region VARCHAR(12),
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2)
);

CREATE INDEX ix_reward_account_note ON rewards.reward_account (note);
CREATE INDEX ix_reward_account_expiry_date ON rewards.reward_account (expiry_date);
