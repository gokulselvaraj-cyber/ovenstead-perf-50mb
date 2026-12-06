"""Tariff in the pricing domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Tariff:
    id: str
    expiry_date: date | None = None
    approved_by: str | None = None
    attempts: int | None = None
    updated_at: datetime | None = None
    created_at: datetime | None = None
    priority: int | None = None
    product_code: str | None = None
    active: bool | None = None
    branch_code: str | None = None
    status: str | None = None
    region: str | None = None
    customer_id: str | None = None
    fee_amount: Decimal | None = None
    effective_date: date | None = None
    due_date: date | None = None
    limit_amount: Decimal | None = None
    risk_band: str | None = None
    note: str | None = None
    account_id: str | None = None
    currency: str | None = None
    score: int | None = None
    external_id: str | None = None
    channel: str | None = None
    reference: str | None = None
    amount: Decimal | None = None
    rate_percent: Decimal | None = None
    term: int | None = None
    reason_code: str | None = None
