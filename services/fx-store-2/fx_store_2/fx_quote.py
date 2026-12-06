"""FxQuote in the fx domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class FxQuote:
    id: str
    product_code: str | None = None
    account_id: str | None = None
    amount: Decimal | None = None
    term: int | None = None
    created_at: datetime | None = None
    branch_code: str | None = None
    active: bool | None = None
    reference: str | None = None
    currency: str | None = None
    external_id: str | None = None
    effective_date: date | None = None
    fee_amount: Decimal | None = None
    expiry_date: date | None = None
    status: str | None = None
    region: str | None = None
    limit_amount: Decimal | None = None
    priority: int | None = None
    rate_percent: Decimal | None = None
    customer_id: str | None = None
    approved_by: str | None = None
    risk_band: str | None = None
    updated_at: datetime | None = None
    note: str | None = None
    score: int | None = None
    due_date: date | None = None
    attempts: int | None = None
    channel: str | None = None
    reason_code: str | None = None
