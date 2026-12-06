"""LiquidityPosition in the treasury domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class LiquidityPosition:
    id: str
    active: bool | None = None
    expiry_date: date | None = None
    external_id: str | None = None
    account_id: str | None = None
    reason_code: str | None = None
    customer_id: str | None = None
    risk_band: str | None = None
    approved_by: str | None = None
    region: str | None = None
    rate_percent: Decimal | None = None
    due_date: date | None = None
    amount: Decimal | None = None
    created_at: datetime | None = None
    reference: str | None = None
    updated_at: datetime | None = None
    status: str | None = None
    limit_amount: Decimal | None = None
    term: int | None = None
    fee_amount: Decimal | None = None
    attempts: int | None = None
    branch_code: str | None = None
    channel: str | None = None
    product_code: str | None = None
    priority: int | None = None
    score: int | None = None
    effective_date: date | None = None
    note: str | None = None
    currency: str | None = None
