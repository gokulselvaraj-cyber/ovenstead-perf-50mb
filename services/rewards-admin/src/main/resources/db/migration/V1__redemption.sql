CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.redemption (
    id VARCHAR(36) PRIMARY KEY,
    risk_band VARCHAR(12),
    updated_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    status VARCHAR(12),
    account_id VARCHAR(40),
    priority INTEGER,
    amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    attempts INTEGER,
    score INTEGER,
    effective_date DATE,
    channel VARCHAR(12),
    due_date DATE,
    created_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    term INTEGER,
    reference VARCHAR(40),
    customer_id VARCHAR(40),
    expiry_date DATE,
    region VARCHAR(12),
    active BOOLEAN,
    rate_percent NUMERIC(6,3),
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    note VARCHAR(40)
);

CREATE INDEX ix_redemption_product_code ON rewards.redemption (product_code);
CREATE INDEX ix_redemption_account_id ON rewards.redemption (account_id);
