CREATE SCHEMA IF NOT EXISTS fraud;

CREATE TABLE fraud.watchlist (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    reason_code VARCHAR(40),
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    region VARCHAR(12),
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    reference VARCHAR(40),
    created_at TIMESTAMPTZ,
    term INTEGER,
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    product_code VARCHAR(40),
    external_id VARCHAR(40),
    channel VARCHAR(12),
    branch_code VARCHAR(40),
    currency VARCHAR(40),
    active BOOLEAN,
    risk_band VARCHAR(12),
    amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    due_date DATE,
    score INTEGER,
    attempts INTEGER,
    expiry_date DATE,
    note VARCHAR(40)
);

CREATE INDEX ix_watchlist_account_id ON fraud.watchlist (account_id);
CREATE INDEX ix_watchlist_reason_code ON fraud.watchlist (reason_code);
