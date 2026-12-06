package counterparty

import "time"

type Counterparty struct {
	ID string `json:"id"`
	ExpiryDate time.Time `json:"expiryDate"`
	FeeAmount float64 `json:"feeAmount"`
	UpdatedAt time.Time `json:"updatedAt"`
	DueDate time.Time `json:"dueDate"`
	RiskBand string `json:"riskBand"`
	Region string `json:"region"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Active bool `json:"active"`
	RatePercent float64 `json:"ratePercent"`
	CreatedAt time.Time `json:"createdAt"`
	Term int `json:"term"`
	LimitAmount float64 `json:"limitAmount"`
	CustomerId string `json:"customerId"`
	Priority int `json:"priority"`
	Channel string `json:"channel"`
	Note string `json:"note"`
	AccountId string `json:"accountId"`
	ApprovedBy string `json:"approvedBy"`
	Currency string `json:"currency"`
	Status string `json:"status"`
	ReasonCode string `json:"reasonCode"`
	Score int `json:"score"`
	ExternalId string `json:"externalId"`
	Attempts int `json:"attempts"`
	BranchCode string `json:"branchCode"`
	ProductCode string `json:"productCode"`
	Amount float64 `json:"amount"`
	Reference string `json:"reference"`
}
