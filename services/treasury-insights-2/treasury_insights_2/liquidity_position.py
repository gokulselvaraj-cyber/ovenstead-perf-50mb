"""LiquidityPosition in the treasury domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class LiquidityPosition:
    id: str
    reference: str | None = None
    term: int | None = None
    status: str | None = None
    note: str | None = None
    priority: int | None = None
    account_id: str | None = None
    attempts: int | None = None
    fee_amount: Decimal | None = None
    currency: str | None = None
    channel: str | None = None
    due_date: date | None = None
    rate_percent: Decimal | None = None
    external_id: str | None = None
    product_code: str | None = None
    customer_id: str | None = None
    updated_at: datetime | None = None
    approved_by: str | None = None
    branch_code: str | None = None
    limit_amount: Decimal | None = None
    risk_band: str | None = None
    amount: Decimal | None = None
    region: str | None = None
    expiry_date: date | None = None
    created_at: datetime | None = None
    reason_code: str | None = None
    active: bool | None = None
    effective_date: date | None = None
    score: int | None = None
