CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.offer (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    limit_amount NUMERIC(14,2),
    currency VARCHAR(40),
    active BOOLEAN,
    status VARCHAR(12),
    due_date DATE,
    priority INTEGER,
    reference VARCHAR(40),
    fee_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    created_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    effective_date DATE,
    account_id VARCHAR(40),
    channel VARCHAR(12),
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    region VARCHAR(12),
    rate_percent NUMERIC(6,3),
    term INTEGER,
    external_id VARCHAR(40),
    expiry_date DATE,
    score INTEGER,
    attempts INTEGER,
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    branch_code VARCHAR(40),
    customer_id VARCHAR(40)
);

CREATE INDEX ix_offer_note ON rewards.offer (note);
CREATE INDEX ix_offer_currency ON rewards.offer (currency);
