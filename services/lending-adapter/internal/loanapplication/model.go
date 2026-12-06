package loanapplication

import "time"

type LoanApplication struct {
	ID string `json:"id"`
	Status string `json:"status"`
	ReasonCode string `json:"reasonCode"`
	RatePercent float64 `json:"ratePercent"`
	AccountId string `json:"accountId"`
	Priority int `json:"priority"`
	FeeAmount float64 `json:"feeAmount"`
	LimitAmount float64 `json:"limitAmount"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Amount float64 `json:"amount"`
	Region string `json:"region"`
	Attempts int `json:"attempts"`
	Term int `json:"term"`
	UpdatedAt time.Time `json:"updatedAt"`
	Active bool `json:"active"`
	CustomerId string `json:"customerId"`
	ExternalId string `json:"externalId"`
	BranchCode string `json:"branchCode"`
	Score int `json:"score"`
	Currency string `json:"currency"`
	ApprovedBy string `json:"approvedBy"`
	Reference string `json:"reference"`
	DueDate time.Time `json:"dueDate"`
	RiskBand string `json:"riskBand"`
	Channel string `json:"channel"`
	ProductCode string `json:"productCode"`
	ExpiryDate time.Time `json:"expiryDate"`
	CreatedAt time.Time `json:"createdAt"`
	Note string `json:"note"`
}
