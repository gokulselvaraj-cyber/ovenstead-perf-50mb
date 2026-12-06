package riskscore

import "time"

type RiskScore struct {
	ID string `json:"id"`
	Currency string `json:"currency"`
	BranchCode string `json:"branchCode"`
	Priority int `json:"priority"`
	LimitAmount float64 `json:"limitAmount"`
	UpdatedAt time.Time `json:"updatedAt"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Attempts int `json:"attempts"`
	Score int `json:"score"`
	Term int `json:"term"`
	Note string `json:"note"`
	ApprovedBy string `json:"approvedBy"`
	RiskBand string `json:"riskBand"`
	Active bool `json:"active"`
	Amount float64 `json:"amount"`
	Status string `json:"status"`
	Region string `json:"region"`
	Channel string `json:"channel"`
	AccountId string `json:"accountId"`
	ExpiryDate time.Time `json:"expiryDate"`
	FeeAmount float64 `json:"feeAmount"`
	Reference string `json:"reference"`
	ReasonCode string `json:"reasonCode"`
	CreatedAt time.Time `json:"createdAt"`
	DueDate time.Time `json:"dueDate"`
	ProductCode string `json:"productCode"`
	CustomerId string `json:"customerId"`
	RatePercent float64 `json:"ratePercent"`
	ExternalId string `json:"externalId"`
}
