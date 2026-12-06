package arrear

import "time"

type Arrear struct {
	ID string `json:"id"`
	CustomerId string `json:"customerId"`
	UpdatedAt time.Time `json:"updatedAt"`
	Attempts int `json:"attempts"`
	AccountId string `json:"accountId"`
	BranchCode string `json:"branchCode"`
	ProductCode string `json:"productCode"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ReasonCode string `json:"reasonCode"`
	Amount float64 `json:"amount"`
	Score int `json:"score"`
	Currency string `json:"currency"`
	Channel string `json:"channel"`
	FeeAmount float64 `json:"feeAmount"`
	RatePercent float64 `json:"ratePercent"`
	Priority int `json:"priority"`
	Active bool `json:"active"`
	RiskBand string `json:"riskBand"`
	ExternalId string `json:"externalId"`
	ApprovedBy string `json:"approvedBy"`
	LimitAmount float64 `json:"limitAmount"`
	CreatedAt time.Time `json:"createdAt"`
	Reference string `json:"reference"`
	Term int `json:"term"`
	Status string `json:"status"`
	Note string `json:"note"`
	Region string `json:"region"`
	DueDate time.Time `json:"dueDate"`
	ExpiryDate time.Time `json:"expiryDate"`
}
