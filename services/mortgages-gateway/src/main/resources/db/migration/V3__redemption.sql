CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.redemption (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    note VARCHAR(40),
    customer_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    active BOOLEAN,
    attempts INTEGER,
    branch_code VARCHAR(40),
    approved_by VARCHAR(40),
    risk_band VARCHAR(12),
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    due_date DATE,
    reference VARCHAR(40),
    expiry_date DATE,
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    region VARCHAR(12),
    amount NUMERIC(14,2),
    external_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    priority INTEGER,
    score INTEGER,
    channel VARCHAR(12),
    created_at TIMESTAMPTZ,
    status VARCHAR(12),
    term INTEGER
);

CREATE INDEX ix_redemption_currency ON mortgages.redemption (currency);
CREATE INDEX ix_redemption_reason_code ON mortgages.redemption (reason_code);
