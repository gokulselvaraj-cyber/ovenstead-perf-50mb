"""FxTrade in the fx domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class FxTrade:
    id: str
    score: int | None = None
    expiry_date: date | None = None
    fee_amount: Decimal | None = None
    note: str | None = None
    risk_band: str | None = None
    customer_id: str | None = None
    created_at: datetime | None = None
    currency: str | None = None
    status: str | None = None
    reference: str | None = None
    branch_code: str | None = None
    reason_code: str | None = None
    limit_amount: Decimal | None = None
    product_code: str | None = None
    external_id: str | None = None
    priority: int | None = None
    region: str | None = None
    attempts: int | None = None
    amount: Decimal | None = None
    approved_by: str | None = None
    updated_at: datetime | None = None
    account_id: str | None = None
    term: int | None = None
    active: bool | None = None
    rate_percent: Decimal | None = None
    effective_date: date | None = None
    channel: str | None = None
    due_date: date | None = None
