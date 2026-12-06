"""Subscription in the reporting domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Subscription:
    id: str
    score: int | None = None
    reason_code: str | None = None
    amount: Decimal | None = None
    status: str | None = None
    channel: str | None = None
    expiry_date: date | None = None
    currency: str | None = None
    active: bool | None = None
    updated_at: datetime | None = None
    fee_amount: Decimal | None = None
    external_id: str | None = None
    reference: str | None = None
    product_code: str | None = None
    created_at: datetime | None = None
    term: int | None = None
    branch_code: str | None = None
    rate_percent: Decimal | None = None
    customer_id: str | None = None
    account_id: str | None = None
    priority: int | None = None
    limit_amount: Decimal | None = None
    due_date: date | None = None
    region: str | None = None
    attempts: int | None = None
    approved_by: str | None = None
    note: str | None = None
    effective_date: date | None = None
    risk_band: str | None = None
