package counterparty

import "time"

type Counterparty struct {
	ID string `json:"id"`
	Reference string `json:"reference"`
	Active bool `json:"active"`
	Channel string `json:"channel"`
	UpdatedAt time.Time `json:"updatedAt"`
	ApprovedBy string `json:"approvedBy"`
	RiskBand string `json:"riskBand"`
	Score int `json:"score"`
	CreatedAt time.Time `json:"createdAt"`
	Term int `json:"term"`
	LimitAmount float64 `json:"limitAmount"`
	Status string `json:"status"`
	Attempts int `json:"attempts"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Region string `json:"region"`
	RatePercent float64 `json:"ratePercent"`
	Amount float64 `json:"amount"`
	DueDate time.Time `json:"dueDate"`
	FeeAmount float64 `json:"feeAmount"`
	Currency string `json:"currency"`
	Priority int `json:"priority"`
	ReasonCode string `json:"reasonCode"`
	ExpiryDate time.Time `json:"expiryDate"`
	AccountId string `json:"accountId"`
	Note string `json:"note"`
	ExternalId string `json:"externalId"`
	ProductCode string `json:"productCode"`
	CustomerId string `json:"customerId"`
	BranchCode string `json:"branchCode"`
}
