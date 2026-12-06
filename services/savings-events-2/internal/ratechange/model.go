package ratechange

import "time"

type RateChange struct {
	ID string `json:"id"`
	ApprovedBy string `json:"approvedBy"`
	CreatedAt time.Time `json:"createdAt"`
	Currency string `json:"currency"`
	ExpiryDate time.Time `json:"expiryDate"`
	AccountId string `json:"accountId"`
	Reference string `json:"reference"`
	Priority int `json:"priority"`
	Region string `json:"region"`
	BranchCode string `json:"branchCode"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ReasonCode string `json:"reasonCode"`
	Term int `json:"term"`
	Score int `json:"score"`
	ExternalId string `json:"externalId"`
	Note string `json:"note"`
	FeeAmount float64 `json:"feeAmount"`
	ProductCode string `json:"productCode"`
	UpdatedAt time.Time `json:"updatedAt"`
	Attempts int `json:"attempts"`
	Active bool `json:"active"`
	DueDate time.Time `json:"dueDate"`
	Status string `json:"status"`
	RiskBand string `json:"riskBand"`
	Channel string `json:"channel"`
	CustomerId string `json:"customerId"`
	LimitAmount float64 `json:"limitAmount"`
	Amount float64 `json:"amount"`
	RatePercent float64 `json:"ratePercent"`
}
