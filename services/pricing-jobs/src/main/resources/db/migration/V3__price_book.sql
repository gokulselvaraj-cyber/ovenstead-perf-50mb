CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.price_book (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    status VARCHAR(12),
    risk_band VARCHAR(12),
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    effective_date DATE,
    approved_by VARCHAR(40),
    external_id VARCHAR(40),
    region VARCHAR(12),
    limit_amount NUMERIC(14,2),
    currency VARCHAR(40),
    expiry_date DATE,
    amount NUMERIC(14,2),
    priority INTEGER,
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    score INTEGER,
    created_at TIMESTAMPTZ,
    reference VARCHAR(40),
    rate_percent NUMERIC(6,3),
    note VARCHAR(40),
    due_date DATE,
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    active BOOLEAN,
    term INTEGER,
    channel VARCHAR(12)
);

CREATE INDEX ix_price_book_customer_id ON pricing.price_book (customer_id);
CREATE INDEX ix_price_book_effective_date ON pricing.price_book (effective_date);
