package liquidityposition

import "time"

type LiquidityPosition struct {
	ID string `json:"id"`
	ProductCode string `json:"productCode"`
	Note string `json:"note"`
	Status string `json:"status"`
	LimitAmount float64 `json:"limitAmount"`
	CreatedAt time.Time `json:"createdAt"`
	BranchCode string `json:"branchCode"`
	Active bool `json:"active"`
	Amount float64 `json:"amount"`
	Reference string `json:"reference"`
	ApprovedBy string `json:"approvedBy"`
	Attempts int `json:"attempts"`
	ExternalId string `json:"externalId"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Score int `json:"score"`
	RatePercent float64 `json:"ratePercent"`
	UpdatedAt time.Time `json:"updatedAt"`
	Term int `json:"term"`
	AccountId string `json:"accountId"`
	FeeAmount float64 `json:"feeAmount"`
	ExpiryDate time.Time `json:"expiryDate"`
	Region string `json:"region"`
	RiskBand string `json:"riskBand"`
	CustomerId string `json:"customerId"`
	Currency string `json:"currency"`
	Priority int `json:"priority"`
	Channel string `json:"channel"`
	ReasonCode string `json:"reasonCode"`
	DueDate time.Time `json:"dueDate"`
}
