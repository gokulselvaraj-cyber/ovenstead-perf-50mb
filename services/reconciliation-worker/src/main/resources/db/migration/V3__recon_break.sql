CREATE SCHEMA IF NOT EXISTS reconciliation;

CREATE TABLE reconciliation.recon_break (
    id VARCHAR(36) PRIMARY KEY,
    expiry_date DATE,
    reason_code VARCHAR(40),
    due_date DATE,
    rate_percent NUMERIC(6,3),
    region VARCHAR(12),
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    term INTEGER,
    priority INTEGER,
    score INTEGER,
    status VARCHAR(12),
    customer_id VARCHAR(40),
    attempts INTEGER,
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    effective_date DATE,
    reference VARCHAR(40),
    active BOOLEAN,
    account_id VARCHAR(40),
    channel VARCHAR(12),
    branch_code VARCHAR(40),
    note VARCHAR(40),
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_recon_break_expiry_date ON reconciliation.recon_break (expiry_date);
CREATE INDEX ix_recon_break_reason_code ON reconciliation.recon_break (reason_code);
