CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.price_book (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    due_date DATE,
    score INTEGER,
    limit_amount NUMERIC(14,2),
    reference VARCHAR(40),
    active BOOLEAN,
    priority INTEGER,
    note VARCHAR(40),
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    branch_code VARCHAR(40),
    status VARCHAR(12),
    risk_band VARCHAR(12),
    term INTEGER,
    customer_id VARCHAR(40),
    effective_date DATE,
    created_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    amount NUMERIC(14,2),
    external_id VARCHAR(40),
    attempts INTEGER,
    region VARCHAR(12),
    expiry_date DATE,
    channel VARCHAR(12)
);

CREATE INDEX ix_price_book_currency ON pricing.price_book (currency);
CREATE INDEX ix_price_book_product_code ON pricing.price_book (product_code);
