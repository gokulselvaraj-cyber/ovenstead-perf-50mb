CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.offer (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    active BOOLEAN,
    channel VARCHAR(12),
    rate_percent NUMERIC(6,3),
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    reference VARCHAR(40),
    currency VARCHAR(40),
    effective_date DATE,
    limit_amount NUMERIC(14,2),
    expiry_date DATE,
    customer_id VARCHAR(40),
    due_date DATE,
    region VARCHAR(12),
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    attempts INTEGER,
    term INTEGER,
    status VARCHAR(12),
    risk_band VARCHAR(12),
    note VARCHAR(40),
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    score INTEGER
);

CREATE INDEX ix_offer_external_id ON rewards.offer (external_id);
CREATE INDEX ix_offer_approved_by ON rewards.offer (approved_by);
