"""MatchGroup in the reconciliation domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class MatchGroup:
    id: str
    branch_code: str | None = None
    reason_code: str | None = None
    updated_at: datetime | None = None
    region: str | None = None
    product_code: str | None = None
    account_id: str | None = None
    created_at: datetime | None = None
    status: str | None = None
    active: bool | None = None
    note: str | None = None
    currency: str | None = None
    effective_date: date | None = None
    external_id: str | None = None
    rate_percent: Decimal | None = None
    priority: int | None = None
    amount: Decimal | None = None
    risk_band: str | None = None
    fee_amount: Decimal | None = None
    due_date: date | None = None
    approved_by: str | None = None
    limit_amount: Decimal | None = None
    score: int | None = None
    attempts: int | None = None
    customer_id: str | None = None
    channel: str | None = None
    expiry_date: date | None = None
    term: int | None = None
    reference: str | None = None
