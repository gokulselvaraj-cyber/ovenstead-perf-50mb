CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.price_book (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    customer_id VARCHAR(40),
    expiry_date DATE,
    priority INTEGER,
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    term INTEGER,
    limit_amount NUMERIC(14,2),
    due_date DATE,
    account_id VARCHAR(40),
    approved_by VARCHAR(40),
    score INTEGER,
    channel VARCHAR(12),
    note VARCHAR(40),
    currency VARCHAR(40),
    status VARCHAR(12),
    external_id VARCHAR(40),
    branch_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    active BOOLEAN,
    product_code VARCHAR(40),
    effective_date DATE,
    region VARCHAR(12),
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_price_book_customer_id ON pricing.price_book (customer_id);
CREATE INDEX ix_price_book_expiry_date ON pricing.price_book (expiry_date);
