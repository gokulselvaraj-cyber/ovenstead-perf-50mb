"""Drawdown in the lending domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Drawdown:
    id: str
    channel: str | None = None
    limit_amount: Decimal | None = None
    note: str | None = None
    reference: str | None = None
    customer_id: str | None = None
    effective_date: date | None = None
    score: int | None = None
    created_at: datetime | None = None
    approved_by: str | None = None
    product_code: str | None = None
    branch_code: str | None = None
    rate_percent: Decimal | None = None
    amount: Decimal | None = None
    currency: str | None = None
    account_id: str | None = None
    status: str | None = None
    active: bool | None = None
    reason_code: str | None = None
    priority: int | None = None
    region: str | None = None
    due_date: date | None = None
    expiry_date: date | None = None
    attempts: int | None = None
    fee_amount: Decimal | None = None
    updated_at: datetime | None = None
    term: int | None = None
    risk_band: str | None = None
    external_id: str | None = None
