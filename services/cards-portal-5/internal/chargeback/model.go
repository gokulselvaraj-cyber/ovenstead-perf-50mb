package chargeback

import "time"

type Chargeback struct {
	ID string `json:"id"`
	Status string `json:"status"`
	BranchCode string `json:"branchCode"`
	Amount float64 `json:"amount"`
	CreatedAt time.Time `json:"createdAt"`
	ExternalId string `json:"externalId"`
	ApprovedBy string `json:"approvedBy"`
	AccountId string `json:"accountId"`
	Attempts int `json:"attempts"`
	ProductCode string `json:"productCode"`
	DueDate time.Time `json:"dueDate"`
	UpdatedAt time.Time `json:"updatedAt"`
	FeeAmount float64 `json:"feeAmount"`
	RiskBand string `json:"riskBand"`
	Score int `json:"score"`
	Note string `json:"note"`
	Channel string `json:"channel"`
	ReasonCode string `json:"reasonCode"`
	Priority int `json:"priority"`
	LimitAmount float64 `json:"limitAmount"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Currency string `json:"currency"`
	RatePercent float64 `json:"ratePercent"`
	Active bool `json:"active"`
	CustomerId string `json:"customerId"`
	Reference string `json:"reference"`
	Region string `json:"region"`
	ExpiryDate time.Time `json:"expiryDate"`
	Term int `json:"term"`
}
