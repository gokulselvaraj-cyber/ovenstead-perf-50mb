package partner

import "time"

type Partner struct {
	ID string `json:"id"`
	FeeAmount float64 `json:"feeAmount"`
	Status string `json:"status"`
	Note string `json:"note"`
	ProductCode string `json:"productCode"`
	Score int `json:"score"`
	Region string `json:"region"`
	RatePercent float64 `json:"ratePercent"`
	Active bool `json:"active"`
	Channel string `json:"channel"`
	ExternalId string `json:"externalId"`
	Reference string `json:"reference"`
	Attempts int `json:"attempts"`
	BranchCode string `json:"branchCode"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Currency string `json:"currency"`
	CreatedAt time.Time `json:"createdAt"`
	Amount float64 `json:"amount"`
	AccountId string `json:"accountId"`
	Priority int `json:"priority"`
	RiskBand string `json:"riskBand"`
	Term int `json:"term"`
	DueDate time.Time `json:"dueDate"`
	LimitAmount float64 `json:"limitAmount"`
	ReasonCode string `json:"reasonCode"`
	ApprovedBy string `json:"approvedBy"`
	ExpiryDate time.Time `json:"expiryDate"`
	UpdatedAt time.Time `json:"updatedAt"`
	CustomerId string `json:"customerId"`
}
