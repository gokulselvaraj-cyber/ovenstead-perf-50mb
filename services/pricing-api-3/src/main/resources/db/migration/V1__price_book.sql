CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.price_book (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    updated_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    due_date DATE,
    status VARCHAR(12),
    score INTEGER,
    reference VARCHAR(40),
    approved_by VARCHAR(40),
    note VARCHAR(40),
    risk_band VARCHAR(12),
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    region VARCHAR(12),
    reason_code VARCHAR(40),
    amount NUMERIC(14,2),
    active BOOLEAN,
    effective_date DATE,
    created_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    currency VARCHAR(40),
    expiry_date DATE,
    channel VARCHAR(12),
    priority INTEGER,
    attempts INTEGER,
    account_id VARCHAR(40)
);

CREATE INDEX ix_price_book_customer_id ON pricing.price_book (customer_id);
CREATE INDEX ix_price_book_due_date ON pricing.price_book (due_date);
