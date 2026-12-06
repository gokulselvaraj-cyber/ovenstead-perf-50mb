"""Deduction in the payroll domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Deduction:
    id: str
    reason_code: str | None = None
    note: str | None = None
    active: bool | None = None
    external_id: str | None = None
    effective_date: date | None = None
    expiry_date: date | None = None
    product_code: str | None = None
    status: str | None = None
    rate_percent: Decimal | None = None
    branch_code: str | None = None
    risk_band: str | None = None
    currency: str | None = None
    created_at: datetime | None = None
    fee_amount: Decimal | None = None
    region: str | None = None
    term: int | None = None
    score: int | None = None
    customer_id: str | None = None
    limit_amount: Decimal | None = None
    due_date: date | None = None
    reference: str | None = None
    attempts: int | None = None
    account_id: str | None = None
    channel: str | None = None
    amount: Decimal | None = None
    updated_at: datetime | None = None
    priority: int | None = None
    approved_by: str | None = None
