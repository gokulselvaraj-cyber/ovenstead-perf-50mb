package resolution

import "time"

type Resolution struct {
	ID string `json:"id"`
	Channel string `json:"channel"`
	BranchCode string `json:"branchCode"`
	DueDate time.Time `json:"dueDate"`
	Amount float64 `json:"amount"`
	Term int `json:"term"`
	Region string `json:"region"`
	UpdatedAt time.Time `json:"updatedAt"`
	Reference string `json:"reference"`
	ExternalId string `json:"externalId"`
	ReasonCode string `json:"reasonCode"`
	AccountId string `json:"accountId"`
	ProductCode string `json:"productCode"`
	RatePercent float64 `json:"ratePercent"`
	CustomerId string `json:"customerId"`
	RiskBand string `json:"riskBand"`
	FeeAmount float64 `json:"feeAmount"`
	Score int `json:"score"`
	Active bool `json:"active"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Status string `json:"status"`
	Note string `json:"note"`
	Currency string `json:"currency"`
	CreatedAt time.Time `json:"createdAt"`
	LimitAmount float64 `json:"limitAmount"`
	Priority int `json:"priority"`
	ExpiryDate time.Time `json:"expiryDate"`
	Attempts int `json:"attempts"`
	ApprovedBy string `json:"approvedBy"`
}
