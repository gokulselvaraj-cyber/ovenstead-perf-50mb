package arrear

import "time"

type Arrear struct {
	ID string `json:"id"`
	FeeAmount float64 `json:"feeAmount"`
	Score int `json:"score"`
	Status string `json:"status"`
	EffectiveDate time.Time `json:"effectiveDate"`
	RatePercent float64 `json:"ratePercent"`
	UpdatedAt time.Time `json:"updatedAt"`
	RiskBand string `json:"riskBand"`
	ProductCode string `json:"productCode"`
	ReasonCode string `json:"reasonCode"`
	DueDate time.Time `json:"dueDate"`
	LimitAmount float64 `json:"limitAmount"`
	ApprovedBy string `json:"approvedBy"`
	Priority int `json:"priority"`
	Note string `json:"note"`
	Amount float64 `json:"amount"`
	Active bool `json:"active"`
	Region string `json:"region"`
	Attempts int `json:"attempts"`
	CreatedAt time.Time `json:"createdAt"`
	Reference string `json:"reference"`
	BranchCode string `json:"branchCode"`
	CustomerId string `json:"customerId"`
	ExpiryDate time.Time `json:"expiryDate"`
	ExternalId string `json:"externalId"`
	Currency string `json:"currency"`
	Term int `json:"term"`
	AccountId string `json:"accountId"`
	Channel string `json:"channel"`
}
