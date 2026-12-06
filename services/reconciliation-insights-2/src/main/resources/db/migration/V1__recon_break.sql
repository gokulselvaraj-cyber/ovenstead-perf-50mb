CREATE SCHEMA IF NOT EXISTS reconciliation;

CREATE TABLE reconciliation.recon_break (
    id VARCHAR(36) PRIMARY KEY,
    due_date DATE,
    expiry_date DATE,
    note VARCHAR(40),
    account_id VARCHAR(40),
    score INTEGER,
    customer_id VARCHAR(40),
    effective_date DATE,
    product_code VARCHAR(40),
    external_id VARCHAR(40),
    reason_code VARCHAR(40),
    status VARCHAR(12),
    priority INTEGER,
    fee_amount NUMERIC(14,2),
    term INTEGER,
    branch_code VARCHAR(40),
    approved_by VARCHAR(40),
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    region VARCHAR(12),
    channel VARCHAR(12),
    currency VARCHAR(40),
    risk_band VARCHAR(12),
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_recon_break_due_date ON reconciliation.recon_break (due_date);
CREATE INDEX ix_recon_break_expiry_date ON reconciliation.recon_break (expiry_date);
