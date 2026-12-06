CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.price_book (
    id VARCHAR(36) PRIMARY KEY,
    rate_percent NUMERIC(6,3),
    account_id VARCHAR(40),
    note VARCHAR(40),
    channel VARCHAR(12),
    approved_by VARCHAR(40),
    external_id VARCHAR(40),
    term INTEGER,
    due_date DATE,
    effective_date DATE,
    active BOOLEAN,
    amount NUMERIC(14,2),
    reference VARCHAR(40),
    reason_code VARCHAR(40),
    expiry_date DATE,
    risk_band VARCHAR(12),
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    branch_code VARCHAR(40),
    currency VARCHAR(40),
    score INTEGER,
    product_code VARCHAR(40),
    status VARCHAR(12),
    attempts INTEGER,
    customer_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    region VARCHAR(12),
    fee_amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_price_book_account_id ON pricing.price_book (account_id);
CREATE INDEX ix_price_book_note ON pricing.price_book (note);
