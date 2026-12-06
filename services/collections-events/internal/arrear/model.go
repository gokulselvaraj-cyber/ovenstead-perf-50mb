package arrear

import "time"

type Arrear struct {
	ID string `json:"id"`
	Amount float64 `json:"amount"`
	Score int `json:"score"`
	Status string `json:"status"`
	Priority int `json:"priority"`
	CreatedAt time.Time `json:"createdAt"`
	AccountId string `json:"accountId"`
	Term int `json:"term"`
	RatePercent float64 `json:"ratePercent"`
	CustomerId string `json:"customerId"`
	ExpiryDate time.Time `json:"expiryDate"`
	EffectiveDate time.Time `json:"effectiveDate"`
	UpdatedAt time.Time `json:"updatedAt"`
	Currency string `json:"currency"`
	BranchCode string `json:"branchCode"`
	ExternalId string `json:"externalId"`
	Region string `json:"region"`
	Attempts int `json:"attempts"`
	Active bool `json:"active"`
	RiskBand string `json:"riskBand"`
	Reference string `json:"reference"`
	Channel string `json:"channel"`
	ReasonCode string `json:"reasonCode"`
	FeeAmount float64 `json:"feeAmount"`
	ApprovedBy string `json:"approvedBy"`
	Note string `json:"note"`
	ProductCode string `json:"productCode"`
	LimitAmount float64 `json:"limitAmount"`
	DueDate time.Time `json:"dueDate"`
}
