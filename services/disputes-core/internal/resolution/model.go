package resolution

import "time"

type Resolution struct {
	ID string `json:"id"`
	RatePercent float64 `json:"ratePercent"`
	Channel string `json:"channel"`
	Reference string `json:"reference"`
	BranchCode string `json:"branchCode"`
	Region string `json:"region"`
	AccountId string `json:"accountId"`
	LimitAmount float64 `json:"limitAmount"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ExternalId string `json:"externalId"`
	CreatedAt time.Time `json:"createdAt"`
	Active bool `json:"active"`
	ApprovedBy string `json:"approvedBy"`
	Priority int `json:"priority"`
	Status string `json:"status"`
	ProductCode string `json:"productCode"`
	ReasonCode string `json:"reasonCode"`
	UpdatedAt time.Time `json:"updatedAt"`
	DueDate time.Time `json:"dueDate"`
	Term int `json:"term"`
	Note string `json:"note"`
	Amount float64 `json:"amount"`
	CustomerId string `json:"customerId"`
	FeeAmount float64 `json:"feeAmount"`
	RiskBand string `json:"riskBand"`
	Currency string `json:"currency"`
	ExpiryDate time.Time `json:"expiryDate"`
	Score int `json:"score"`
	Attempts int `json:"attempts"`
}
