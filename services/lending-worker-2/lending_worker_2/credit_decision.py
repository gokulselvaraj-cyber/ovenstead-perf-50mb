"""CreditDecision in the lending domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class CreditDecision:
    id: str
    currency: str | None = None
    fee_amount: Decimal | None = None
    due_date: date | None = None
    reason_code: str | None = None
    active: bool | None = None
    effective_date: date | None = None
    amount: Decimal | None = None
    rate_percent: Decimal | None = None
    risk_band: str | None = None
    term: int | None = None
    created_at: datetime | None = None
    attempts: int | None = None
    reference: str | None = None
    priority: int | None = None
    approved_by: str | None = None
    channel: str | None = None
    note: str | None = None
    external_id: str | None = None
    expiry_date: date | None = None
    limit_amount: Decimal | None = None
    score: int | None = None
    customer_id: str | None = None
    region: str | None = None
    updated_at: datetime | None = None
    status: str | None = None
    product_code: str | None = None
    branch_code: str | None = None
    account_id: str | None = None
