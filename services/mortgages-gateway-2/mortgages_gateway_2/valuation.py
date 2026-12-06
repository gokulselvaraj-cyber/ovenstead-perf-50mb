"""Valuation in the mortgages domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Valuation:
    id: str
    account_id: str | None = None
    channel: str | None = None
    attempts: int | None = None
    created_at: datetime | None = None
    limit_amount: Decimal | None = None
    customer_id: str | None = None
    expiry_date: date | None = None
    region: str | None = None
    fee_amount: Decimal | None = None
    effective_date: date | None = None
    note: str | None = None
    approved_by: str | None = None
    external_id: str | None = None
    reason_code: str | None = None
    rate_percent: Decimal | None = None
    due_date: date | None = None
    branch_code: str | None = None
    term: int | None = None
    priority: int | None = None
    score: int | None = None
    reference: str | None = None
    amount: Decimal | None = None
    updated_at: datetime | None = None
    active: bool | None = None
    product_code: str | None = None
    currency: str | None = None
    risk_band: str | None = None
    status: str | None = None
