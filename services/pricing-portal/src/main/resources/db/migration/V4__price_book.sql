CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.price_book (
    id VARCHAR(36) PRIMARY KEY,
    rate_percent NUMERIC(6,3),
    created_at TIMESTAMPTZ,
    term INTEGER,
    expiry_date DATE,
    effective_date DATE,
    product_code VARCHAR(40),
    account_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    currency VARCHAR(40),
    note VARCHAR(40),
    due_date DATE,
    fee_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    active BOOLEAN,
    status VARCHAR(12),
    external_id VARCHAR(40),
    priority INTEGER,
    updated_at TIMESTAMPTZ,
    channel VARCHAR(12),
    amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    score INTEGER,
    customer_id VARCHAR(40),
    reason_code VARCHAR(40),
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    region VARCHAR(12),
    attempts INTEGER
);

CREATE INDEX ix_price_book_expiry_date ON pricing.price_book (expiry_date);
CREATE INDEX ix_price_book_effective_date ON pricing.price_book (effective_date);
