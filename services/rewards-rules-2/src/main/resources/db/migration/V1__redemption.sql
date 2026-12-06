CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.redemption (
    id VARCHAR(36) PRIMARY KEY,
    reason_code VARCHAR(40),
    score INTEGER,
    region VARCHAR(12),
    product_code VARCHAR(40),
    expiry_date DATE,
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    created_at TIMESTAMPTZ,
    status VARCHAR(12),
    due_date DATE,
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    note VARCHAR(40),
    external_id VARCHAR(40),
    branch_code VARCHAR(40),
    effective_date DATE,
    active BOOLEAN,
    customer_id VARCHAR(40),
    channel VARCHAR(12),
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    account_id VARCHAR(40),
    currency VARCHAR(40),
    approved_by VARCHAR(40),
    term INTEGER,
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2)
);

CREATE INDEX ix_redemption_reason_code ON rewards.redemption (reason_code);
CREATE INDEX ix_redemption_product_code ON rewards.redemption (product_code);
