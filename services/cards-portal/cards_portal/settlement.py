"""Settlement in the cards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Settlement:
    id: str
    branch_code: str | None = None
    rate_percent: Decimal | None = None
    amount: Decimal | None = None
    product_code: str | None = None
    updated_at: datetime | None = None
    expiry_date: date | None = None
    channel: str | None = None
    attempts: int | None = None
    note: str | None = None
    risk_band: str | None = None
    customer_id: str | None = None
    reference: str | None = None
    currency: str | None = None
    active: bool | None = None
    fee_amount: Decimal | None = None
    effective_date: date | None = None
    approved_by: str | None = None
    limit_amount: Decimal | None = None
    status: str | None = None
    external_id: str | None = None
    term: int | None = None
    reason_code: str | None = None
    created_at: datetime | None = None
    region: str | None = None
    score: int | None = None
    account_id: str | None = None
    priority: int | None = None
    due_date: date | None = None
