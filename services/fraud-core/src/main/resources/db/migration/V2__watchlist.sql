CREATE SCHEMA IF NOT EXISTS fraud;

CREATE TABLE fraud.watchlist (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    active BOOLEAN,
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    attempts INTEGER,
    expiry_date DATE,
    channel VARCHAR(12),
    customer_id VARCHAR(40),
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    branch_code VARCHAR(40),
    status VARCHAR(12),
    note VARCHAR(40),
    due_date DATE,
    rate_percent NUMERIC(6,3),
    region VARCHAR(12),
    term INTEGER,
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    reason_code VARCHAR(40),
    priority INTEGER,
    created_at TIMESTAMPTZ,
    product_code VARCHAR(40)
);

CREATE INDEX ix_watchlist_reference ON fraud.watchlist (reference);
CREATE INDEX ix_watchlist_approved_by ON fraud.watchlist (approved_by);
