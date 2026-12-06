"""CurrencyPair in the fx domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class CurrencyPair:
    id: str
    status: str | None = None
    priority: int | None = None
    term: int | None = None
    created_at: datetime | None = None
    attempts: int | None = None
    account_id: str | None = None
    limit_amount: Decimal | None = None
    rate_percent: Decimal | None = None
    risk_band: str | None = None
    customer_id: str | None = None
    expiry_date: date | None = None
    reason_code: str | None = None
    currency: str | None = None
    region: str | None = None
    external_id: str | None = None
    product_code: str | None = None
    due_date: date | None = None
    reference: str | None = None
    approved_by: str | None = None
    active: bool | None = None
    note: str | None = None
    fee_amount: Decimal | None = None
    branch_code: str | None = None
    channel: str | None = None
    updated_at: datetime | None = None
    amount: Decimal | None = None
    effective_date: date | None = None
    score: int | None = None
