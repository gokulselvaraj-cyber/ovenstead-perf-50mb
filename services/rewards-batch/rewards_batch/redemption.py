"""Redemption in the rewards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Redemption:
    id: str
    score: int | None = None
    reference: str | None = None
    active: bool | None = None
    branch_code: str | None = None
    due_date: date | None = None
    customer_id: str | None = None
    limit_amount: Decimal | None = None
    reason_code: str | None = None
    external_id: str | None = None
    region: str | None = None
    attempts: int | None = None
    status: str | None = None
    updated_at: datetime | None = None
    created_at: datetime | None = None
    fee_amount: Decimal | None = None
    account_id: str | None = None
    rate_percent: Decimal | None = None
    risk_band: str | None = None
    priority: int | None = None
    term: int | None = None
    amount: Decimal | None = None
    approved_by: str | None = None
    channel: str | None = None
    note: str | None = None
    effective_date: date | None = None
    expiry_date: date | None = None
    currency: str | None = None
    product_code: str | None = None
