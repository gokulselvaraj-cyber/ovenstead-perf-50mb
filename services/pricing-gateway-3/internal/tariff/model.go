package tariff

import "time"

type Tariff struct {
	ID string `json:"id"`
	CustomerId string `json:"customerId"`
	Priority int `json:"priority"`
	CreatedAt time.Time `json:"createdAt"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Reference string `json:"reference"`
	FeeAmount float64 `json:"feeAmount"`
	LimitAmount float64 `json:"limitAmount"`
	RiskBand string `json:"riskBand"`
	DueDate time.Time `json:"dueDate"`
	Channel string `json:"channel"`
	Note string `json:"note"`
	Amount float64 `json:"amount"`
	AccountId string `json:"accountId"`
	ExpiryDate time.Time `json:"expiryDate"`
	RatePercent float64 `json:"ratePercent"`
	ProductCode string `json:"productCode"`
	Attempts int `json:"attempts"`
	Region string `json:"region"`
	ExternalId string `json:"externalId"`
	BranchCode string `json:"branchCode"`
	Term int `json:"term"`
	ReasonCode string `json:"reasonCode"`
	Currency string `json:"currency"`
	UpdatedAt time.Time `json:"updatedAt"`
	ApprovedBy string `json:"approvedBy"`
	Active bool `json:"active"`
	Score int `json:"score"`
	Status string `json:"status"`
}
