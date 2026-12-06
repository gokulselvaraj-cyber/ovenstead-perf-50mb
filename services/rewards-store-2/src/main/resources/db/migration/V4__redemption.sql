CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.redemption (
    id VARCHAR(36) PRIMARY KEY,
    channel VARCHAR(12),
    note VARCHAR(40),
    region VARCHAR(12),
    priority INTEGER,
    attempts INTEGER,
    effective_date DATE,
    external_id VARCHAR(40),
    score INTEGER,
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    account_id VARCHAR(40),
    active BOOLEAN,
    branch_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    due_date DATE,
    status VARCHAR(12),
    product_code VARCHAR(40),
    customer_id VARCHAR(40),
    term INTEGER,
    currency VARCHAR(40),
    expiry_date DATE,
    amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2)
);

CREATE INDEX ix_redemption_note ON rewards.redemption (note);
CREATE INDEX ix_redemption_effective_date ON rewards.redemption (effective_date);
