package writeoff

import "time"

type WriteOff struct {
	ID string `json:"id"`
	Reference string `json:"reference"`
	FeeAmount float64 `json:"feeAmount"`
	Channel string `json:"channel"`
	ReasonCode string `json:"reasonCode"`
	Attempts int `json:"attempts"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ExpiryDate time.Time `json:"expiryDate"`
	RatePercent float64 `json:"ratePercent"`
	BranchCode string `json:"branchCode"`
	ExternalId string `json:"externalId"`
	ProductCode string `json:"productCode"`
	LimitAmount float64 `json:"limitAmount"`
	Term int `json:"term"`
	AccountId string `json:"accountId"`
	Priority int `json:"priority"`
	Currency string `json:"currency"`
	Amount float64 `json:"amount"`
	Status string `json:"status"`
	RiskBand string `json:"riskBand"`
	Active bool `json:"active"`
	Note string `json:"note"`
	Region string `json:"region"`
	ApprovedBy string `json:"approvedBy"`
	CustomerId string `json:"customerId"`
	Score int `json:"score"`
	UpdatedAt time.Time `json:"updatedAt"`
	DueDate time.Time `json:"dueDate"`
	CreatedAt time.Time `json:"createdAt"`
}
