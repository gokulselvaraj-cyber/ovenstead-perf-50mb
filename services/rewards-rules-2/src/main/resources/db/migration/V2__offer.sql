CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.offer (
    id VARCHAR(36) PRIMARY KEY,
    rate_percent NUMERIC(6,3),
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    account_id VARCHAR(40),
    effective_date DATE,
    risk_band VARCHAR(12),
    status VARCHAR(12),
    attempts INTEGER,
    amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    channel VARCHAR(12),
    currency VARCHAR(40),
    branch_code VARCHAR(40),
    region VARCHAR(12),
    approved_by VARCHAR(40),
    expiry_date DATE,
    score INTEGER,
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    note VARCHAR(40),
    term INTEGER,
    reference VARCHAR(40),
    updated_at TIMESTAMPTZ,
    due_date DATE,
    fee_amount NUMERIC(14,2)
);

CREATE INDEX ix_offer_external_id ON rewards.offer (external_id);
CREATE INDEX ix_offer_product_code ON rewards.offer (product_code);
