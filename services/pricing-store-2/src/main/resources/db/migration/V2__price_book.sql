CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.price_book (
    id VARCHAR(36) PRIMARY KEY,
    region VARCHAR(12),
    status VARCHAR(12),
    active BOOLEAN,
    channel VARCHAR(12),
    limit_amount NUMERIC(14,2),
    score INTEGER,
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    note VARCHAR(40),
    updated_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    amount NUMERIC(14,2),
    term INTEGER,
    fee_amount NUMERIC(14,2),
    due_date DATE,
    rate_percent NUMERIC(6,3),
    customer_id VARCHAR(40),
    effective_date DATE,
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    priority INTEGER,
    attempts INTEGER,
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    created_at TIMESTAMPTZ,
    expiry_date DATE,
    external_id VARCHAR(40),
    currency VARCHAR(40)
);

CREATE INDEX ix_price_book_reference ON pricing.price_book (reference);
CREATE INDEX ix_price_book_note ON pricing.price_book (note);
