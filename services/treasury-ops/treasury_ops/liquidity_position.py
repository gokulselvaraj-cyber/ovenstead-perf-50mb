"""LiquidityPosition in the treasury domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class LiquidityPosition:
    id: str
    score: int | None = None
    active: bool | None = None
    expiry_date: date | None = None
    branch_code: str | None = None
    customer_id: str | None = None
    channel: str | None = None
    risk_band: str | None = None
    approved_by: str | None = None
    rate_percent: Decimal | None = None
    status: str | None = None
    fee_amount: Decimal | None = None
    created_at: datetime | None = None
    updated_at: datetime | None = None
    amount: Decimal | None = None
    term: int | None = None
    reason_code: str | None = None
    priority: int | None = None
    region: str | None = None
    due_date: date | None = None
    reference: str | None = None
    currency: str | None = None
    account_id: str | None = None
    attempts: int | None = None
    note: str | None = None
    external_id: str | None = None
    limit_amount: Decimal | None = None
    product_code: str | None = None
    effective_date: date | None = None
