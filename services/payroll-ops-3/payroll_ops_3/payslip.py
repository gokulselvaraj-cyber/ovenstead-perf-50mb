"""Payslip in the payroll domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Payslip:
    id: str
    branch_code: str | None = None
    reference: str | None = None
    product_code: str | None = None
    score: int | None = None
    customer_id: str | None = None
    limit_amount: Decimal | None = None
    note: str | None = None
    channel: str | None = None
    reason_code: str | None = None
    term: int | None = None
    amount: Decimal | None = None
    active: bool | None = None
    due_date: date | None = None
    updated_at: datetime | None = None
    approved_by: str | None = None
    status: str | None = None
    external_id: str | None = None
    risk_band: str | None = None
    created_at: datetime | None = None
    currency: str | None = None
    effective_date: date | None = None
    priority: int | None = None
    region: str | None = None
    attempts: int | None = None
    expiry_date: date | None = None
    account_id: str | None = None
    rate_percent: Decimal | None = None
    fee_amount: Decimal | None = None
