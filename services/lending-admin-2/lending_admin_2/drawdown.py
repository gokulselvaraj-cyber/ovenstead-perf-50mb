"""Drawdown in the lending domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Drawdown:
    id: str
    rate_percent: Decimal | None = None
    approved_by: str | None = None
    attempts: int | None = None
    account_id: str | None = None
    customer_id: str | None = None
    risk_band: str | None = None
    channel: str | None = None
    note: str | None = None
    created_at: datetime | None = None
    limit_amount: Decimal | None = None
    product_code: str | None = None
    reason_code: str | None = None
    due_date: date | None = None
    fee_amount: Decimal | None = None
    status: str | None = None
    reference: str | None = None
    updated_at: datetime | None = None
    external_id: str | None = None
    expiry_date: date | None = None
    currency: str | None = None
    score: int | None = None
    branch_code: str | None = None
    active: bool | None = None
    amount: Decimal | None = None
    region: str | None = None
    effective_date: date | None = None
    priority: int | None = None
    term: int | None = None
