CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.redemption (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    account_id VARCHAR(40),
    customer_id VARCHAR(40),
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    active BOOLEAN,
    term INTEGER,
    product_code VARCHAR(40),
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    priority INTEGER,
    due_date DATE,
    rate_percent NUMERIC(6,3),
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    region VARCHAR(12),
    risk_band VARCHAR(12),
    limit_amount NUMERIC(14,2),
    channel VARCHAR(12),
    created_at TIMESTAMPTZ,
    reference VARCHAR(40),
    note VARCHAR(40),
    approved_by VARCHAR(40),
    attempts INTEGER,
    external_id VARCHAR(40),
    effective_date DATE,
    branch_code VARCHAR(40),
    score INTEGER
);

CREATE INDEX ix_redemption_account_id ON rewards.redemption (account_id);
CREATE INDEX ix_redemption_customer_id ON rewards.redemption (customer_id);
