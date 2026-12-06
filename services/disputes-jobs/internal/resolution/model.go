package resolution

import "time"

type Resolution struct {
	ID string `json:"id"`
	AccountId string `json:"accountId"`
	Term int `json:"term"`
	Attempts int `json:"attempts"`
	DueDate time.Time `json:"dueDate"`
	Priority int `json:"priority"`
	ApprovedBy string `json:"approvedBy"`
	FeeAmount float64 `json:"feeAmount"`
	CreatedAt time.Time `json:"createdAt"`
	CustomerId string `json:"customerId"`
	ExpiryDate time.Time `json:"expiryDate"`
	Channel string `json:"channel"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ProductCode string `json:"productCode"`
	Reference string `json:"reference"`
	ExternalId string `json:"externalId"`
	Region string `json:"region"`
	Currency string `json:"currency"`
	Amount float64 `json:"amount"`
	Score int `json:"score"`
	Status string `json:"status"`
	ReasonCode string `json:"reasonCode"`
	LimitAmount float64 `json:"limitAmount"`
	UpdatedAt time.Time `json:"updatedAt"`
	Active bool `json:"active"`
	RatePercent float64 `json:"ratePercent"`
	BranchCode string `json:"branchCode"`
	Note string `json:"note"`
	RiskBand string `json:"riskBand"`
}
