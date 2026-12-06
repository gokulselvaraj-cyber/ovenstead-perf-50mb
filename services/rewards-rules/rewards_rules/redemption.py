"""Redemption in the rewards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Redemption:
    id: str
    priority: int | None = None
    reason_code: str | None = None
    reference: str | None = None
    updated_at: datetime | None = None
    region: str | None = None
    customer_id: str | None = None
    created_at: datetime | None = None
    risk_band: str | None = None
    active: bool | None = None
    effective_date: date | None = None
    account_id: str | None = None
    limit_amount: Decimal | None = None
    status: str | None = None
    term: int | None = None
    attempts: int | None = None
    amount: Decimal | None = None
    score: int | None = None
    product_code: str | None = None
    expiry_date: date | None = None
    note: str | None = None
    channel: str | None = None
    approved_by: str | None = None
    external_id: str | None = None
    rate_percent: Decimal | None = None
    due_date: date | None = None
    currency: str | None = None
    fee_amount: Decimal | None = None
    branch_code: str | None = None
