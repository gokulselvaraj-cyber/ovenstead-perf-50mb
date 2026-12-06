package riskscore

import "time"

type RiskScore struct {
	ID string `json:"id"`
	ReasonCode string `json:"reasonCode"`
	Term int `json:"term"`
	Reference string `json:"reference"`
	ExpiryDate time.Time `json:"expiryDate"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Channel string `json:"channel"`
	Active bool `json:"active"`
	ApprovedBy string `json:"approvedBy"`
	UpdatedAt time.Time `json:"updatedAt"`
	Note string `json:"note"`
	BranchCode string `json:"branchCode"`
	LimitAmount float64 `json:"limitAmount"`
	CreatedAt time.Time `json:"createdAt"`
	Score int `json:"score"`
	CustomerId string `json:"customerId"`
	FeeAmount float64 `json:"feeAmount"`
	Currency string `json:"currency"`
	AccountId string `json:"accountId"`
	Attempts int `json:"attempts"`
	Region string `json:"region"`
	RatePercent float64 `json:"ratePercent"`
	RiskBand string `json:"riskBand"`
	DueDate time.Time `json:"dueDate"`
	ProductCode string `json:"productCode"`
	ExternalId string `json:"externalId"`
	Priority int `json:"priority"`
	Amount float64 `json:"amount"`
	Status string `json:"status"`
}
