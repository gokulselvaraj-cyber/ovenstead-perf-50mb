CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.offer (
    id VARCHAR(36) PRIMARY KEY,
    limit_amount NUMERIC(14,2),
    expiry_date DATE,
    external_id VARCHAR(40),
    reason_code VARCHAR(40),
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    risk_band VARCHAR(12),
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    product_code VARCHAR(40),
    region VARCHAR(12),
    effective_date DATE,
    status VARCHAR(12),
    due_date DATE,
    attempts INTEGER,
    approved_by VARCHAR(40),
    active BOOLEAN,
    note VARCHAR(40),
    account_id VARCHAR(40),
    channel VARCHAR(12),
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    term INTEGER,
    amount NUMERIC(14,2),
    priority INTEGER,
    score INTEGER,
    reference VARCHAR(40)
);

CREATE INDEX ix_offer_expiry_date ON rewards.offer (expiry_date);
CREATE INDEX ix_offer_external_id ON rewards.offer (external_id);
