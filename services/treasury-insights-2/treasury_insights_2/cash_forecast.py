"""CashForecast in the treasury domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class CashForecast:
    id: str
    product_code: str | None = None
    amount: Decimal | None = None
    external_id: str | None = None
    attempts: int | None = None
    region: str | None = None
    approved_by: str | None = None
    limit_amount: Decimal | None = None
    branch_code: str | None = None
    risk_band: str | None = None
    term: int | None = None
    created_at: datetime | None = None
    reference: str | None = None
    expiry_date: date | None = None
    active: bool | None = None
    note: str | None = None
    fee_amount: Decimal | None = None
    effective_date: date | None = None
    channel: str | None = None
    status: str | None = None
    currency: str | None = None
    score: int | None = None
    due_date: date | None = None
    updated_at: datetime | None = None
    rate_percent: Decimal | None = None
    priority: int | None = None
    reason_code: str | None = None
    account_id: str | None = None
    customer_id: str | None = None
