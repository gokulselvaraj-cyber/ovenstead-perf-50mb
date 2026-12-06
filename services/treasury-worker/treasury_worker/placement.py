"""Placement in the treasury domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Placement:
    id: str
    rate_percent: Decimal | None = None
    region: str | None = None
    reference: str | None = None
    customer_id: str | None = None
    expiry_date: date | None = None
    account_id: str | None = None
    external_id: str | None = None
    branch_code: str | None = None
    note: str | None = None
    limit_amount: Decimal | None = None
    approved_by: str | None = None
    risk_band: str | None = None
    fee_amount: Decimal | None = None
    product_code: str | None = None
    status: str | None = None
    attempts: int | None = None
    channel: str | None = None
    amount: Decimal | None = None
    active: bool | None = None
    reason_code: str | None = None
    currency: str | None = None
    updated_at: datetime | None = None
    term: int | None = None
    score: int | None = None
    priority: int | None = None
    due_date: date | None = None
    created_at: datetime | None = None
    effective_date: date | None = None
