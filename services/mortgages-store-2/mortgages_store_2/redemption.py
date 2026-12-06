"""Redemption in the mortgages domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Redemption:
    id: str
    limit_amount: Decimal | None = None
    approved_by: str | None = None
    channel: str | None = None
    effective_date: date | None = None
    score: int | None = None
    status: str | None = None
    created_at: datetime | None = None
    term: int | None = None
    priority: int | None = None
    attempts: int | None = None
    currency: str | None = None
    customer_id: str | None = None
    account_id: str | None = None
    note: str | None = None
    due_date: date | None = None
    branch_code: str | None = None
    amount: Decimal | None = None
    updated_at: datetime | None = None
    risk_band: str | None = None
    active: bool | None = None
    rate_percent: Decimal | None = None
    product_code: str | None = None
    external_id: str | None = None
    region: str | None = None
    reason_code: str | None = None
    expiry_date: date | None = None
    fee_amount: Decimal | None = None
    reference: str | None = None
