"""AddressProof in the onboarding domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class AddressProof:
    id: str
    risk_band: str | None = None
    rate_percent: Decimal | None = None
    product_code: str | None = None
    status: str | None = None
    customer_id: str | None = None
    external_id: str | None = None
    priority: int | None = None
    channel: str | None = None
    updated_at: datetime | None = None
    note: str | None = None
    account_id: str | None = None
    due_date: date | None = None
    branch_code: str | None = None
    expiry_date: date | None = None
    term: int | None = None
    active: bool | None = None
    effective_date: date | None = None
    region: str | None = None
    amount: Decimal | None = None
    currency: str | None = None
    reason_code: str | None = None
    limit_amount: Decimal | None = None
    score: int | None = None
    created_at: datetime | None = None
    reference: str | None = None
    attempts: int | None = None
    approved_by: str | None = None
    fee_amount: Decimal | None = None
