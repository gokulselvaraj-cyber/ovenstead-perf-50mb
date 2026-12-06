CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.price_book (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    score INTEGER,
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    limit_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    expiry_date DATE,
    product_code VARCHAR(40),
    term INTEGER,
    note VARCHAR(40),
    status VARCHAR(12),
    region VARCHAR(12),
    priority INTEGER,
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    active BOOLEAN,
    effective_date DATE,
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    channel VARCHAR(12),
    currency VARCHAR(40),
    due_date DATE,
    customer_id VARCHAR(40),
    attempts INTEGER
);

CREATE INDEX ix_price_book_account_id ON pricing.price_book (account_id);
CREATE INDEX ix_price_book_external_id ON pricing.price_book (external_id);
