CREATE SCHEMA IF NOT EXISTS reconciliation;

CREATE TABLE reconciliation.recon_break (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    reference VARCHAR(40),
    priority INTEGER,
    effective_date DATE,
    status VARCHAR(12),
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    rate_percent NUMERIC(6,3),
    due_date DATE,
    risk_band VARCHAR(12),
    active BOOLEAN,
    note VARCHAR(40),
    channel VARCHAR(12),
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    score INTEGER,
    attempts INTEGER,
    account_id VARCHAR(40),
    approved_by VARCHAR(40),
    customer_id VARCHAR(40),
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    branch_code VARCHAR(40),
    currency VARCHAR(40),
    expiry_date DATE,
    reason_code VARCHAR(40),
    created_at TIMESTAMPTZ
);

CREATE INDEX ix_recon_break_reference ON reconciliation.recon_break (reference);
CREATE INDEX ix_recon_break_effective_date ON reconciliation.recon_break (effective_date);
