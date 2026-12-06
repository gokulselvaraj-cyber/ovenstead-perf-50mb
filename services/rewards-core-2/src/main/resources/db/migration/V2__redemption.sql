CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.redemption (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    created_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    priority INTEGER,
    updated_at TIMESTAMPTZ,
    note VARCHAR(40),
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    expiry_date DATE,
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    term INTEGER,
    external_id VARCHAR(40),
    account_id VARCHAR(40),
    region VARCHAR(12),
    product_code VARCHAR(40),
    active BOOLEAN,
    reference VARCHAR(40),
    fee_amount NUMERIC(14,2),
    effective_date DATE,
    due_date DATE,
    approved_by VARCHAR(40),
    status VARCHAR(12),
    reason_code VARCHAR(40),
    channel VARCHAR(12),
    score INTEGER,
    currency VARCHAR(40)
);

CREATE INDEX ix_redemption_branch_code ON rewards.redemption (branch_code);
CREATE INDEX ix_redemption_note ON rewards.redemption (note);
