CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.price_book (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    attempts INTEGER,
    limit_amount NUMERIC(14,2),
    reference VARCHAR(40),
    customer_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    status VARCHAR(12),
    currency VARCHAR(40),
    priority INTEGER,
    external_id VARCHAR(40),
    risk_band VARCHAR(12),
    note VARCHAR(40),
    active BOOLEAN,
    product_code VARCHAR(40),
    region VARCHAR(12),
    term INTEGER,
    effective_date DATE,
    score INTEGER,
    rate_percent NUMERIC(6,3),
    due_date DATE,
    fee_amount NUMERIC(14,2),
    channel VARCHAR(12),
    account_id VARCHAR(40),
    amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ
);

CREATE INDEX ix_price_book_approved_by ON pricing.price_book (approved_by);
CREATE INDEX ix_price_book_reference ON pricing.price_book (reference);
