package ratechange

import "time"

type RateChange struct {
	ID string `json:"id"`
	Active bool `json:"active"`
	ReasonCode string `json:"reasonCode"`
	UpdatedAt time.Time `json:"updatedAt"`
	Amount float64 `json:"amount"`
	RiskBand string `json:"riskBand"`
	Currency string `json:"currency"`
	Channel string `json:"channel"`
	FeeAmount float64 `json:"feeAmount"`
	Attempts int `json:"attempts"`
	Region string `json:"region"`
	CustomerId string `json:"customerId"`
	DueDate time.Time `json:"dueDate"`
	RatePercent float64 `json:"ratePercent"`
	Term int `json:"term"`
	CreatedAt time.Time `json:"createdAt"`
	Score int `json:"score"`
	ProductCode string `json:"productCode"`
	ExternalId string `json:"externalId"`
	Note string `json:"note"`
	ApprovedBy string `json:"approvedBy"`
	Priority int `json:"priority"`
	LimitAmount float64 `json:"limitAmount"`
	Status string `json:"status"`
	ExpiryDate time.Time `json:"expiryDate"`
	BranchCode string `json:"branchCode"`
	EffectiveDate time.Time `json:"effectiveDate"`
	AccountId string `json:"accountId"`
	Reference string `json:"reference"`
}
