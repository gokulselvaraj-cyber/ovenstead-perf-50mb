"""CashForecast in the treasury domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class CashForecast:
    id: str
    effective_date: date | None = None
    updated_at: datetime | None = None
    status: str | None = None
    limit_amount: Decimal | None = None
    product_code: str | None = None
    fee_amount: Decimal | None = None
    score: int | None = None
    customer_id: str | None = None
    risk_band: str | None = None
    reference: str | None = None
    priority: int | None = None
    account_id: str | None = None
    due_date: date | None = None
    branch_code: str | None = None
    expiry_date: date | None = None
    currency: str | None = None
    created_at: datetime | None = None
    approved_by: str | None = None
    attempts: int | None = None
    rate_percent: Decimal | None = None
    note: str | None = None
    amount: Decimal | None = None
    channel: str | None = None
    region: str | None = None
    active: bool | None = None
    reason_code: str | None = None
    external_id: str | None = None
    term: int | None = None
