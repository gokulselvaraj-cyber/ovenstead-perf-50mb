package resolution

import "time"

type Resolution struct {
	ID string `json:"id"`
	Region string `json:"region"`
	Amount float64 `json:"amount"`
	Channel string `json:"channel"`
	Note string `json:"note"`
	Reference string `json:"reference"`
	EffectiveDate time.Time `json:"effectiveDate"`
	CreatedAt time.Time `json:"createdAt"`
	RiskBand string `json:"riskBand"`
	AccountId string `json:"accountId"`
	DueDate time.Time `json:"dueDate"`
	RatePercent float64 `json:"ratePercent"`
	UpdatedAt time.Time `json:"updatedAt"`
	Status string `json:"status"`
	Term int `json:"term"`
	ProductCode string `json:"productCode"`
	ExpiryDate time.Time `json:"expiryDate"`
	BranchCode string `json:"branchCode"`
	Currency string `json:"currency"`
	FeeAmount float64 `json:"feeAmount"`
	ApprovedBy string `json:"approvedBy"`
	Priority int `json:"priority"`
	ExternalId string `json:"externalId"`
	LimitAmount float64 `json:"limitAmount"`
	CustomerId string `json:"customerId"`
	Active bool `json:"active"`
	Score int `json:"score"`
	ReasonCode string `json:"reasonCode"`
	Attempts int `json:"attempts"`
}
