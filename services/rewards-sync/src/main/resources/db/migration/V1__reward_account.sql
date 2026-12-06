CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.reward_account (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    term INTEGER,
    approved_by VARCHAR(40),
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    channel VARCHAR(12),
    external_id VARCHAR(40),
    customer_id VARCHAR(40),
    risk_band VARCHAR(12),
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    due_date DATE,
    currency VARCHAR(40),
    account_id VARCHAR(40),
    note VARCHAR(40),
    active BOOLEAN,
    expiry_date DATE,
    effective_date DATE,
    score INTEGER,
    reference VARCHAR(40),
    region VARCHAR(12),
    priority INTEGER,
    branch_code VARCHAR(40),
    reason_code VARCHAR(40),
    status VARCHAR(12),
    amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_reward_account_approved_by ON rewards.reward_account (approved_by);
CREATE INDEX ix_reward_account_product_code ON rewards.reward_account (product_code);
