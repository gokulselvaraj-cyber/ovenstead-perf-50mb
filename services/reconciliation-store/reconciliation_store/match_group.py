"""MatchGroup in the reconciliation domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class MatchGroup:
    id: str
    effective_date: date | None = None
    external_id: str | None = None
    active: bool | None = None
    rate_percent: Decimal | None = None
    term: int | None = None
    product_code: str | None = None
    note: str | None = None
    due_date: date | None = None
    reason_code: str | None = None
    limit_amount: Decimal | None = None
    account_id: str | None = None
    status: str | None = None
    updated_at: datetime | None = None
    amount: Decimal | None = None
    score: int | None = None
    fee_amount: Decimal | None = None
    currency: str | None = None
    approved_by: str | None = None
    created_at: datetime | None = None
    priority: int | None = None
    attempts: int | None = None
    risk_band: str | None = None
    channel: str | None = None
    reference: str | None = None
    branch_code: str | None = None
    customer_id: str | None = None
    region: str | None = None
    expiry_date: date | None = None
