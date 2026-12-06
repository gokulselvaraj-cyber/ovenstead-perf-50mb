CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.netting (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    score INTEGER,
    channel VARCHAR(12),
    note VARCHAR(40),
    region VARCHAR(12),
    priority INTEGER,
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    reference VARCHAR(40),
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    currency VARCHAR(40),
    active BOOLEAN,
    attempts INTEGER,
    external_id VARCHAR(40),
    term INTEGER,
    expiry_date DATE,
    due_date DATE,
    effective_date DATE,
    fee_amount NUMERIC(14,2),
    status VARCHAR(12),
    customer_id VARCHAR(40),
    reason_code VARCHAR(40)
);

CREATE INDEX ix_netting_note ON fx.netting (note);
CREATE INDEX ix_netting_branch_code ON fx.netting (branch_code);
