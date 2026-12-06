CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.redemption (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    approved_by VARCHAR(40),
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    term INTEGER,
    priority INTEGER,
    updated_at TIMESTAMPTZ,
    attempts INTEGER,
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    reason_code VARCHAR(40),
    channel VARCHAR(12),
    customer_id VARCHAR(40),
    note VARCHAR(40),
    amount NUMERIC(14,2),
    currency VARCHAR(40),
    effective_date DATE,
    active BOOLEAN,
    expiry_date DATE,
    score INTEGER,
    due_date DATE,
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    region VARCHAR(12),
    created_at TIMESTAMPTZ
);

CREATE INDEX ix_redemption_approved_by ON mortgages.redemption (approved_by);
CREATE INDEX ix_redemption_account_id ON mortgages.redemption (account_id);
