package template

import "time"

type Template struct {
	ID string `json:"id"`
	Term int `json:"term"`
	UpdatedAt time.Time `json:"updatedAt"`
	RatePercent float64 `json:"ratePercent"`
	DueDate time.Time `json:"dueDate"`
	ExternalId string `json:"externalId"`
	BranchCode string `json:"branchCode"`
	Region string `json:"region"`
	Reference string `json:"reference"`
	ExpiryDate time.Time `json:"expiryDate"`
	Status string `json:"status"`
	AccountId string `json:"accountId"`
	Amount float64 `json:"amount"`
	LimitAmount float64 `json:"limitAmount"`
	ReasonCode string `json:"reasonCode"`
	Channel string `json:"channel"`
	Active bool `json:"active"`
	Attempts int `json:"attempts"`
	CreatedAt time.Time `json:"createdAt"`
	ProductCode string `json:"productCode"`
	Currency string `json:"currency"`
	RiskBand string `json:"riskBand"`
	Priority int `json:"priority"`
	Note string `json:"note"`
	Score int `json:"score"`
	ApprovedBy string `json:"approvedBy"`
	CustomerId string `json:"customerId"`
	FeeAmount float64 `json:"feeAmount"`
	EffectiveDate time.Time `json:"effectiveDate"`
}
