CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.price_book (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    priority INTEGER,
    attempts INTEGER,
    risk_band VARCHAR(12),
    customer_id VARCHAR(40),
    reference VARCHAR(40),
    rate_percent NUMERIC(6,3),
    active BOOLEAN,
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    note VARCHAR(40),
    amount NUMERIC(14,2),
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ,
    expiry_date DATE,
    branch_code VARCHAR(40),
    channel VARCHAR(12),
    product_code VARCHAR(40),
    status VARCHAR(12),
    region VARCHAR(12),
    term INTEGER,
    limit_amount NUMERIC(14,2),
    due_date DATE,
    score INTEGER,
    effective_date DATE,
    account_id VARCHAR(40)
);

CREATE INDEX ix_price_book_currency ON pricing.price_book (currency);
CREATE INDEX ix_price_book_customer_id ON pricing.price_book (customer_id);
