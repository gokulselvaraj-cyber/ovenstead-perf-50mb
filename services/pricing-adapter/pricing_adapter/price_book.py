"""PriceBook in the pricing domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class PriceBook:
    id: str
    reason_code: str | None = None
    limit_amount: Decimal | None = None
    rate_percent: Decimal | None = None
    updated_at: datetime | None = None
    note: str | None = None
    risk_band: str | None = None
    created_at: datetime | None = None
    currency: str | None = None
    branch_code: str | None = None
    attempts: int | None = None
    priority: int | None = None
    approved_by: str | None = None
    region: str | None = None
    due_date: date | None = None
    status: str | None = None
    account_id: str | None = None
    fee_amount: Decimal | None = None
    active: bool | None = None
    reference: str | None = None
    external_id: str | None = None
    channel: str | None = None
    effective_date: date | None = None
    amount: Decimal | None = None
    customer_id: str | None = None
    term: int | None = None
    expiry_date: date | None = None
    product_code: str | None = None
    score: int | None = None
