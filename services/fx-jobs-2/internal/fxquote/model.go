package fxquote

import "time"

type FxQuote struct {
	ID string `json:"id"`
	Attempts int `json:"attempts"`
	Note string `json:"note"`
	BranchCode string `json:"branchCode"`
	Priority int `json:"priority"`
	LimitAmount float64 `json:"limitAmount"`
	Channel string `json:"channel"`
	Reference string `json:"reference"`
	ProductCode string `json:"productCode"`
	Term int `json:"term"`
	Active bool `json:"active"`
	Score int `json:"score"`
	RiskBand string `json:"riskBand"`
	AccountId string `json:"accountId"`
	UpdatedAt time.Time `json:"updatedAt"`
	ReasonCode string `json:"reasonCode"`
	DueDate time.Time `json:"dueDate"`
	Region string `json:"region"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Status string `json:"status"`
	ExternalId string `json:"externalId"`
	FeeAmount float64 `json:"feeAmount"`
	Currency string `json:"currency"`
	ApprovedBy string `json:"approvedBy"`
	ExpiryDate time.Time `json:"expiryDate"`
	CustomerId string `json:"customerId"`
	Amount float64 `json:"amount"`
	RatePercent float64 `json:"ratePercent"`
	CreatedAt time.Time `json:"createdAt"`
}
