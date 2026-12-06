CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.redemption (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    active BOOLEAN,
    currency VARCHAR(40),
    channel VARCHAR(12),
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    region VARCHAR(12),
    reference VARCHAR(40),
    created_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    term INTEGER,
    status VARCHAR(12),
    effective_date DATE,
    note VARCHAR(40),
    amount NUMERIC(14,2),
    expiry_date DATE,
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    attempts INTEGER,
    risk_band VARCHAR(12),
    priority INTEGER,
    due_date DATE,
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    branch_code VARCHAR(40)
);

CREATE INDEX ix_redemption_currency ON mortgages.redemption (currency);
CREATE INDEX ix_redemption_approved_by ON mortgages.redemption (approved_by);
