package collateral

import "time"

type Collateral struct {
	ID string `json:"id"`
	Attempts int `json:"attempts"`
	Status string `json:"status"`
	Priority int `json:"priority"`
	Term int `json:"term"`
	UpdatedAt time.Time `json:"updatedAt"`
	Score int `json:"score"`
	Reference string `json:"reference"`
	DueDate time.Time `json:"dueDate"`
	RatePercent float64 `json:"ratePercent"`
	EffectiveDate time.Time `json:"effectiveDate"`
	CustomerId string `json:"customerId"`
	ApprovedBy string `json:"approvedBy"`
	LimitAmount float64 `json:"limitAmount"`
	BranchCode string `json:"branchCode"`
	Active bool `json:"active"`
	Currency string `json:"currency"`
	AccountId string `json:"accountId"`
	RiskBand string `json:"riskBand"`
	ProductCode string `json:"productCode"`
	FeeAmount float64 `json:"feeAmount"`
	Channel string `json:"channel"`
	ExpiryDate time.Time `json:"expiryDate"`
	Amount float64 `json:"amount"`
	ReasonCode string `json:"reasonCode"`
	Region string `json:"region"`
	CreatedAt time.Time `json:"createdAt"`
	Note string `json:"note"`
	ExternalId string `json:"externalId"`
}
