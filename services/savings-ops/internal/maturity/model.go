package maturity

import "time"

type Maturity struct {
	ID string `json:"id"`
	Term int `json:"term"`
	Status string `json:"status"`
	Region string `json:"region"`
	Channel string `json:"channel"`
	Currency string `json:"currency"`
	ApprovedBy string `json:"approvedBy"`
	Amount float64 `json:"amount"`
	AccountId string `json:"accountId"`
	LimitAmount float64 `json:"limitAmount"`
	Reference string `json:"reference"`
	UpdatedAt time.Time `json:"updatedAt"`
	DueDate time.Time `json:"dueDate"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Active bool `json:"active"`
	FeeAmount float64 `json:"feeAmount"`
	BranchCode string `json:"branchCode"`
	CustomerId string `json:"customerId"`
	ReasonCode string `json:"reasonCode"`
	RatePercent float64 `json:"ratePercent"`
	ProductCode string `json:"productCode"`
	Note string `json:"note"`
	RiskBand string `json:"riskBand"`
	Attempts int `json:"attempts"`
	ExternalId string `json:"externalId"`
	CreatedAt time.Time `json:"createdAt"`
	Score int `json:"score"`
	ExpiryDate time.Time `json:"expiryDate"`
	Priority int `json:"priority"`
}
