"""FxQuote in the fx domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class FxQuote:
    id: str
    note: str | None = None
    currency: str | None = None
    amount: Decimal | None = None
    customer_id: str | None = None
    score: int | None = None
    product_code: str | None = None
    branch_code: str | None = None
    active: bool | None = None
    status: str | None = None
    reference: str | None = None
    due_date: date | None = None
    updated_at: datetime | None = None
    effective_date: date | None = None
    risk_band: str | None = None
    expiry_date: date | None = None
    fee_amount: Decimal | None = None
    rate_percent: Decimal | None = None
    attempts: int | None = None
    channel: str | None = None
    created_at: datetime | None = None
    account_id: str | None = None
    term: int | None = None
    approved_by: str | None = None
    reason_code: str | None = None
    region: str | None = None
    priority: int | None = None
    external_id: str | None = None
    limit_amount: Decimal | None = None
