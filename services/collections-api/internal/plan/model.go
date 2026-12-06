package plan

import "time"

type Plan struct {
	ID string `json:"id"`
	Active bool `json:"active"`
	CreatedAt time.Time `json:"createdAt"`
	Currency string `json:"currency"`
	Score int `json:"score"`
	Amount float64 `json:"amount"`
	Priority int `json:"priority"`
	Region string `json:"region"`
	AccountId string `json:"accountId"`
	Attempts int `json:"attempts"`
	ExternalId string `json:"externalId"`
	FeeAmount float64 `json:"feeAmount"`
	Status string `json:"status"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ProductCode string `json:"productCode"`
	CustomerId string `json:"customerId"`
	Reference string `json:"reference"`
	LimitAmount float64 `json:"limitAmount"`
	ReasonCode string `json:"reasonCode"`
	UpdatedAt time.Time `json:"updatedAt"`
	BranchCode string `json:"branchCode"`
	ExpiryDate time.Time `json:"expiryDate"`
	Channel string `json:"channel"`
	Term int `json:"term"`
	ApprovedBy string `json:"approvedBy"`
	DueDate time.Time `json:"dueDate"`
	RatePercent float64 `json:"ratePercent"`
	RiskBand string `json:"riskBand"`
	Note string `json:"note"`
}
