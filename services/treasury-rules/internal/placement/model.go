package placement

import "time"

type Placement struct {
	ID string `json:"id"`
	CustomerId string `json:"customerId"`
	EffectiveDate time.Time `json:"effectiveDate"`
	CreatedAt time.Time `json:"createdAt"`
	Region string `json:"region"`
	BranchCode string `json:"branchCode"`
	ExternalId string `json:"externalId"`
	ExpiryDate time.Time `json:"expiryDate"`
	Status string `json:"status"`
	LimitAmount float64 `json:"limitAmount"`
	AccountId string `json:"accountId"`
	Reference string `json:"reference"`
	Amount float64 `json:"amount"`
	FeeAmount float64 `json:"feeAmount"`
	Channel string `json:"channel"`
	UpdatedAt time.Time `json:"updatedAt"`
	DueDate time.Time `json:"dueDate"`
	RatePercent float64 `json:"ratePercent"`
	Currency string `json:"currency"`
	Priority int `json:"priority"`
	RiskBand string `json:"riskBand"`
	ProductCode string `json:"productCode"`
	Score int `json:"score"`
	Note string `json:"note"`
	ApprovedBy string `json:"approvedBy"`
	ReasonCode string `json:"reasonCode"`
	Term int `json:"term"`
	Attempts int `json:"attempts"`
	Active bool `json:"active"`
}
