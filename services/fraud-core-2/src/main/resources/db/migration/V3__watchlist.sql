CREATE SCHEMA IF NOT EXISTS fraud;

CREATE TABLE fraud.watchlist (
    id VARCHAR(36) PRIMARY KEY,
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    channel VARCHAR(12),
    attempts INTEGER,
    effective_date DATE,
    external_id VARCHAR(40),
    score INTEGER,
    account_id VARCHAR(40),
    note VARCHAR(40),
    rate_percent NUMERIC(6,3),
    customer_id VARCHAR(40),
    active BOOLEAN,
    due_date DATE,
    fee_amount NUMERIC(14,2),
    region VARCHAR(12),
    amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    expiry_date DATE,
    branch_code VARCHAR(40),
    currency VARCHAR(40),
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    term INTEGER,
    priority INTEGER,
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40)
);

CREATE INDEX ix_watchlist_product_code ON fraud.watchlist (product_code);
CREATE INDEX ix_watchlist_effective_date ON fraud.watchlist (effective_date);
