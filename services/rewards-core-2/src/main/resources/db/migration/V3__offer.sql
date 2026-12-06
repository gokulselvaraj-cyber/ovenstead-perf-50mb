CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.offer (
    id VARCHAR(36) PRIMARY KEY,
    effective_date DATE,
    account_id VARCHAR(40),
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    priority INTEGER,
    term INTEGER,
    reason_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    channel VARCHAR(12),
    active BOOLEAN,
    due_date DATE,
    rate_percent NUMERIC(6,3),
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    note VARCHAR(40),
    region VARCHAR(12),
    currency VARCHAR(40),
    score INTEGER,
    customer_id VARCHAR(40),
    product_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    expiry_date DATE,
    status VARCHAR(12),
    attempts INTEGER,
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_offer_effective_date ON rewards.offer (effective_date);
CREATE INDEX ix_offer_account_id ON rewards.offer (account_id);
