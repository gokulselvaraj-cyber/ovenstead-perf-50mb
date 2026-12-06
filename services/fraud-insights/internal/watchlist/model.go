package watchlist

import "time"

type Watchlist struct {
	ID string `json:"id"`
	Reference string `json:"reference"`
	RiskBand string `json:"riskBand"`
	LimitAmount float64 `json:"limitAmount"`
	Status string `json:"status"`
	Attempts int `json:"attempts"`
	CustomerId string `json:"customerId"`
	CreatedAt time.Time `json:"createdAt"`
	Channel string `json:"channel"`
	Note string `json:"note"`
	RatePercent float64 `json:"ratePercent"`
	ExpiryDate time.Time `json:"expiryDate"`
	BranchCode string `json:"branchCode"`
	EffectiveDate time.Time `json:"effectiveDate"`
	AccountId string `json:"accountId"`
	Currency string `json:"currency"`
	Amount float64 `json:"amount"`
	ExternalId string `json:"externalId"`
	DueDate time.Time `json:"dueDate"`
	ReasonCode string `json:"reasonCode"`
	Active bool `json:"active"`
	Score int `json:"score"`
	UpdatedAt time.Time `json:"updatedAt"`
	ApprovedBy string `json:"approvedBy"`
	Region string `json:"region"`
	ProductCode string `json:"productCode"`
	Term int `json:"term"`
	Priority int `json:"priority"`
	FeeAmount float64 `json:"feeAmount"`
}
