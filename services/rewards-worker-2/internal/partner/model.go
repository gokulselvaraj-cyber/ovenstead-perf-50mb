package partner

import "time"

type Partner struct {
	ID string `json:"id"`
	AccountId string `json:"accountId"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ReasonCode string `json:"reasonCode"`
	ExternalId string `json:"externalId"`
	RiskBand string `json:"riskBand"`
	BranchCode string `json:"branchCode"`
	Channel string `json:"channel"`
	ProductCode string `json:"productCode"`
	Status string `json:"status"`
	LimitAmount float64 `json:"limitAmount"`
	RatePercent float64 `json:"ratePercent"`
	Amount float64 `json:"amount"`
	UpdatedAt time.Time `json:"updatedAt"`
	Score int `json:"score"`
	ExpiryDate time.Time `json:"expiryDate"`
	Region string `json:"region"`
	Attempts int `json:"attempts"`
	Active bool `json:"active"`
	CustomerId string `json:"customerId"`
	Currency string `json:"currency"`
	Term int `json:"term"`
	Note string `json:"note"`
	Reference string `json:"reference"`
	FeeAmount float64 `json:"feeAmount"`
	ApprovedBy string `json:"approvedBy"`
	CreatedAt time.Time `json:"createdAt"`
	Priority int `json:"priority"`
	DueDate time.Time `json:"dueDate"`
}
