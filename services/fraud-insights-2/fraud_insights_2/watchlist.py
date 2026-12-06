"""Watchlist in the fraud domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Watchlist:
    id: str
    risk_band: str | None = None
    effective_date: date | None = None
    channel: str | None = None
    limit_amount: Decimal | None = None
    approved_by: str | None = None
    created_at: datetime | None = None
    due_date: date | None = None
    updated_at: datetime | None = None
    fee_amount: Decimal | None = None
    branch_code: str | None = None
    rate_percent: Decimal | None = None
    currency: str | None = None
    account_id: str | None = None
    product_code: str | None = None
    score: int | None = None
    active: bool | None = None
    reference: str | None = None
    external_id: str | None = None
    term: int | None = None
    attempts: int | None = None
    priority: int | None = None
    note: str | None = None
    status: str | None = None
    customer_id: str | None = None
    reason_code: str | None = None
    amount: Decimal | None = None
    region: str | None = None
    expiry_date: date | None = None
