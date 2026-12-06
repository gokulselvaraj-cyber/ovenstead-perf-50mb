CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.price_book (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    attempts INTEGER,
    reason_code VARCHAR(40),
    active BOOLEAN,
    region VARCHAR(12),
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    channel VARCHAR(12),
    product_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    due_date DATE,
    risk_band VARCHAR(12),
    score INTEGER,
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    note VARCHAR(40),
    amount NUMERIC(14,2),
    expiry_date DATE,
    approved_by VARCHAR(40),
    priority INTEGER,
    effective_date DATE,
    status VARCHAR(12),
    account_id VARCHAR(40),
    term INTEGER,
    currency VARCHAR(40)
);

CREATE INDEX ix_price_book_customer_id ON pricing.price_book (customer_id);
CREATE INDEX ix_price_book_reference ON pricing.price_book (reference);
