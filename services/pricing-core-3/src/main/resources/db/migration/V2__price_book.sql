CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.price_book (
    id VARCHAR(36) PRIMARY KEY,
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    approved_by VARCHAR(40),
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    expiry_date DATE,
    due_date DATE,
    account_id VARCHAR(40),
    currency VARCHAR(40),
    channel VARCHAR(12),
    note VARCHAR(40),
    attempts INTEGER,
    active BOOLEAN,
    score INTEGER,
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3),
    customer_id VARCHAR(40),
    status VARCHAR(12),
    term INTEGER,
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    priority INTEGER,
    region VARCHAR(12),
    reference VARCHAR(40),
    product_code VARCHAR(40),
    external_id VARCHAR(40),
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_price_book_effective_date ON pricing.price_book (effective_date);
CREATE INDEX ix_price_book_approved_by ON pricing.price_book (approved_by);
