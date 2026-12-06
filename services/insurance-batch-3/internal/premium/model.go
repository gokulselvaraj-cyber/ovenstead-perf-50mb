package premium

import "time"

type Premium struct {
	ID string `json:"id"`
	Channel string `json:"channel"`
	Score int `json:"score"`
	DueDate time.Time `json:"dueDate"`
	CustomerId string `json:"customerId"`
	Amount float64 `json:"amount"`
	LimitAmount float64 `json:"limitAmount"`
	ExternalId string `json:"externalId"`
	UpdatedAt time.Time `json:"updatedAt"`
	Attempts int `json:"attempts"`
	Priority int `json:"priority"`
	Region string `json:"region"`
	Note string `json:"note"`
	FeeAmount float64 `json:"feeAmount"`
	RiskBand string `json:"riskBand"`
	RatePercent float64 `json:"ratePercent"`
	Active bool `json:"active"`
	Currency string `json:"currency"`
	AccountId string `json:"accountId"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ExpiryDate time.Time `json:"expiryDate"`
	Term int `json:"term"`
	CreatedAt time.Time `json:"createdAt"`
	ReasonCode string `json:"reasonCode"`
	Reference string `json:"reference"`
	ProductCode string `json:"productCode"`
	Status string `json:"status"`
	ApprovedBy string `json:"approvedBy"`
	BranchCode string `json:"branchCode"`
}
