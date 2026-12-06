"""FxTrade in the fx domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class FxTrade:
    id: str
    reference: str | None = None
    limit_amount: Decimal | None = None
    effective_date: date | None = None
    term: int | None = None
    due_date: date | None = None
    account_id: str | None = None
    approved_by: str | None = None
    status: str | None = None
    expiry_date: date | None = None
    fee_amount: Decimal | None = None
    amount: Decimal | None = None
    region: str | None = None
    product_code: str | None = None
    created_at: datetime | None = None
    rate_percent: Decimal | None = None
    updated_at: datetime | None = None
    external_id: str | None = None
    currency: str | None = None
    note: str | None = None
    attempts: int | None = None
    reason_code: str | None = None
    priority: int | None = None
    channel: str | None = None
    branch_code: str | None = None
    customer_id: str | None = None
    risk_band: str | None = None
    score: int | None = None
    active: bool | None = None
