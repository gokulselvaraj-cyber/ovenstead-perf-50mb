"""Partner in the rewards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Partner:
    id: str
    rate_percent: Decimal | None = None
    priority: int | None = None
    limit_amount: Decimal | None = None
    risk_band: str | None = None
    external_id: str | None = None
    channel: str | None = None
    product_code: str | None = None
    reference: str | None = None
    score: int | None = None
    due_date: date | None = None
    approved_by: str | None = None
    effective_date: date | None = None
    region: str | None = None
    branch_code: str | None = None
    active: bool | None = None
    account_id: str | None = None
    fee_amount: Decimal | None = None
    term: int | None = None
    reason_code: str | None = None
    attempts: int | None = None
    note: str | None = None
    updated_at: datetime | None = None
    status: str | None = None
    customer_id: str | None = None
    currency: str | None = None
    created_at: datetime | None = None
    expiry_date: date | None = None
    amount: Decimal | None = None
