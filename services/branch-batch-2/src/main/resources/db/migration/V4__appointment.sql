CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.appointment (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    score INTEGER,
    created_at TIMESTAMPTZ,
    channel VARCHAR(12),
    term INTEGER,
    risk_band VARCHAR(12),
    expiry_date DATE,
    account_id VARCHAR(40),
    amount NUMERIC(14,2),
    effective_date DATE,
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    currency VARCHAR(40),
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    due_date DATE,
    note VARCHAR(40),
    attempts INTEGER,
    updated_at TIMESTAMPTZ,
    status VARCHAR(12),
    region VARCHAR(12),
    branch_code VARCHAR(40),
    active BOOLEAN,
    priority INTEGER,
    approved_by VARCHAR(40),
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    reason_code VARCHAR(40)
);

CREATE INDEX ix_appointment_external_id ON branch.appointment (external_id);
CREATE INDEX ix_appointment_expiry_date ON branch.appointment (expiry_date);
