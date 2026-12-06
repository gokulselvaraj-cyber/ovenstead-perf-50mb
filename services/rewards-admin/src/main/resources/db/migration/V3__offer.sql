CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.offer (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    external_id VARCHAR(40),
    note VARCHAR(40),
    currency VARCHAR(40),
    active BOOLEAN,
    reason_code VARCHAR(40),
    branch_code VARCHAR(40),
    product_code VARCHAR(40),
    effective_date DATE,
    score INTEGER,
    term INTEGER,
    amount NUMERIC(14,2),
    priority INTEGER,
    channel VARCHAR(12),
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    approved_by VARCHAR(40),
    expiry_date DATE,
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    region VARCHAR(12),
    attempts INTEGER,
    due_date DATE
);

CREATE INDEX ix_offer_reference ON rewards.offer (reference);
CREATE INDEX ix_offer_external_id ON rewards.offer (external_id);
