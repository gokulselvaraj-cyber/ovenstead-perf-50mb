"""Repayment in the lending domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Repayment:
    id: str
    currency: str | None = None
    limit_amount: Decimal | None = None
    customer_id: str | None = None
    reason_code: str | None = None
    term: int | None = None
    expiry_date: date | None = None
    priority: int | None = None
    note: str | None = None
    fee_amount: Decimal | None = None
    status: str | None = None
    attempts: int | None = None
    due_date: date | None = None
    channel: str | None = None
    reference: str | None = None
    score: int | None = None
    effective_date: date | None = None
    product_code: str | None = None
    region: str | None = None
    branch_code: str | None = None
    updated_at: datetime | None = None
    approved_by: str | None = None
    amount: Decimal | None = None
    risk_band: str | None = None
    external_id: str | None = None
    account_id: str | None = None
    active: bool | None = None
    created_at: datetime | None = None
    rate_percent: Decimal | None = None
