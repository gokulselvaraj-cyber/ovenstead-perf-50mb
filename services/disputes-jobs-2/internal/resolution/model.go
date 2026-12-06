package resolution

import "time"

type Resolution struct {
	ID string `json:"id"`
	Priority int `json:"priority"`
	Region string `json:"region"`
	Note string `json:"note"`
	Channel string `json:"channel"`
	Amount float64 `json:"amount"`
	DueDate time.Time `json:"dueDate"`
	ReasonCode string `json:"reasonCode"`
	RiskBand string `json:"riskBand"`
	CustomerId string `json:"customerId"`
	ProductCode string `json:"productCode"`
	Active bool `json:"active"`
	AccountId string `json:"accountId"`
	Currency string `json:"currency"`
	FeeAmount float64 `json:"feeAmount"`
	CreatedAt time.Time `json:"createdAt"`
	Reference string `json:"reference"`
	ExpiryDate time.Time `json:"expiryDate"`
	Status string `json:"status"`
	Attempts int `json:"attempts"`
	EffectiveDate time.Time `json:"effectiveDate"`
	LimitAmount float64 `json:"limitAmount"`
	BranchCode string `json:"branchCode"`
	Term int `json:"term"`
	UpdatedAt time.Time `json:"updatedAt"`
	ApprovedBy string `json:"approvedBy"`
	Score int `json:"score"`
	RatePercent float64 `json:"ratePercent"`
	ExternalId string `json:"externalId"`
}
