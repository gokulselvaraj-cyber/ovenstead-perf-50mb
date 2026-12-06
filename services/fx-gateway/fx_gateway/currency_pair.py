"""CurrencyPair in the fx domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class CurrencyPair:
    id: str
    approved_by: str | None = None
    score: int | None = None
    fee_amount: Decimal | None = None
    currency: str | None = None
    priority: int | None = None
    active: bool | None = None
    note: str | None = None
    reference: str | None = None
    branch_code: str | None = None
    risk_band: str | None = None
    limit_amount: Decimal | None = None
    external_id: str | None = None
    amount: Decimal | None = None
    effective_date: date | None = None
    channel: str | None = None
    expiry_date: date | None = None
    reason_code: str | None = None
    account_id: str | None = None
    created_at: datetime | None = None
    product_code: str | None = None
    attempts: int | None = None
    updated_at: datetime | None = None
    term: int | None = None
    status: str | None = None
    region: str | None = None
    rate_percent: Decimal | None = None
    due_date: date | None = None
    customer_id: str | None = None
