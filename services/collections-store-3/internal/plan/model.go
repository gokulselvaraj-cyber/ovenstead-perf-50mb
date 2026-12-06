package plan

import "time"

type Plan struct {
	ID string `json:"id"`
	Status string `json:"status"`
	Note string `json:"note"`
	ExpiryDate time.Time `json:"expiryDate"`
	Reference string `json:"reference"`
	RiskBand string `json:"riskBand"`
	FeeAmount float64 `json:"feeAmount"`
	Priority int `json:"priority"`
	CustomerId string `json:"customerId"`
	UpdatedAt time.Time `json:"updatedAt"`
	ApprovedBy string `json:"approvedBy"`
	AccountId string `json:"accountId"`
	Amount float64 `json:"amount"`
	Term int `json:"term"`
	Score int `json:"score"`
	RatePercent float64 `json:"ratePercent"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ExternalId string `json:"externalId"`
	Region string `json:"region"`
	ProductCode string `json:"productCode"`
	Active bool `json:"active"`
	Attempts int `json:"attempts"`
	LimitAmount float64 `json:"limitAmount"`
	DueDate time.Time `json:"dueDate"`
	ReasonCode string `json:"reasonCode"`
	Channel string `json:"channel"`
	BranchCode string `json:"branchCode"`
	Currency string `json:"currency"`
	CreatedAt time.Time `json:"createdAt"`
}
