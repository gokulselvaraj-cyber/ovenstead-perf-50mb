package placement

import "time"

type Placement struct {
	ID string `json:"id"`
	CreatedAt time.Time `json:"createdAt"`
	EffectiveDate time.Time `json:"effectiveDate"`
	UpdatedAt time.Time `json:"updatedAt"`
	RiskBand string `json:"riskBand"`
	Term int `json:"term"`
	ProductCode string `json:"productCode"`
	ApprovedBy string `json:"approvedBy"`
	BranchCode string `json:"branchCode"`
	FeeAmount float64 `json:"feeAmount"`
	Region string `json:"region"`
	DueDate time.Time `json:"dueDate"`
	Active bool `json:"active"`
	Amount float64 `json:"amount"`
	AccountId string `json:"accountId"`
	Reference string `json:"reference"`
	ReasonCode string `json:"reasonCode"`
	ExpiryDate time.Time `json:"expiryDate"`
	Note string `json:"note"`
	CustomerId string `json:"customerId"`
	LimitAmount float64 `json:"limitAmount"`
	Currency string `json:"currency"`
	Status string `json:"status"`
	Priority int `json:"priority"`
	ExternalId string `json:"externalId"`
	Channel string `json:"channel"`
	RatePercent float64 `json:"ratePercent"`
	Score int `json:"score"`
	Attempts int `json:"attempts"`
}
