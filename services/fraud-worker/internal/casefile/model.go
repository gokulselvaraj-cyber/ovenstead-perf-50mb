package casefile

import "time"

type CaseFile struct {
	ID string `json:"id"`
	Note string `json:"note"`
	RatePercent float64 `json:"ratePercent"`
	Score int `json:"score"`
	Term int `json:"term"`
	BranchCode string `json:"branchCode"`
	ExpiryDate time.Time `json:"expiryDate"`
	Reference string `json:"reference"`
	Channel string `json:"channel"`
	CustomerId string `json:"customerId"`
	ExternalId string `json:"externalId"`
	Priority int `json:"priority"`
	Active bool `json:"active"`
	Region string `json:"region"`
	UpdatedAt time.Time `json:"updatedAt"`
	AccountId string `json:"accountId"`
	LimitAmount float64 `json:"limitAmount"`
	DueDate time.Time `json:"dueDate"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Amount float64 `json:"amount"`
	RiskBand string `json:"riskBand"`
	Attempts int `json:"attempts"`
	ProductCode string `json:"productCode"`
	Currency string `json:"currency"`
	FeeAmount float64 `json:"feeAmount"`
	Status string `json:"status"`
	CreatedAt time.Time `json:"createdAt"`
	ReasonCode string `json:"reasonCode"`
	ApprovedBy string `json:"approvedBy"`
}
