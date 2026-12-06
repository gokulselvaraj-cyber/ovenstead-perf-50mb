package rule

import "time"

type Rule struct {
	ID string `json:"id"`
	CustomerId string `json:"customerId"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ExternalId string `json:"externalId"`
	Active bool `json:"active"`
	Region string `json:"region"`
	AccountId string `json:"accountId"`
	FeeAmount float64 `json:"feeAmount"`
	Currency string `json:"currency"`
	Term int `json:"term"`
	ReasonCode string `json:"reasonCode"`
	Note string `json:"note"`
	Reference string `json:"reference"`
	ApprovedBy string `json:"approvedBy"`
	DueDate time.Time `json:"dueDate"`
	Channel string `json:"channel"`
	Amount float64 `json:"amount"`
	Attempts int `json:"attempts"`
	RatePercent float64 `json:"ratePercent"`
	UpdatedAt time.Time `json:"updatedAt"`
	BranchCode string `json:"branchCode"`
	CreatedAt time.Time `json:"createdAt"`
	Priority int `json:"priority"`
	ProductCode string `json:"productCode"`
	Score int `json:"score"`
	LimitAmount float64 `json:"limitAmount"`
	ExpiryDate time.Time `json:"expiryDate"`
	Status string `json:"status"`
	RiskBand string `json:"riskBand"`
}
