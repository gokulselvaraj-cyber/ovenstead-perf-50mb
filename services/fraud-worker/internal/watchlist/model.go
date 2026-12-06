package watchlist

import "time"

type Watchlist struct {
	ID string `json:"id"`
	Priority int `json:"priority"`
	Attempts int `json:"attempts"`
	Note string `json:"note"`
	LimitAmount float64 `json:"limitAmount"`
	ProductCode string `json:"productCode"`
	CustomerId string `json:"customerId"`
	AccountId string `json:"accountId"`
	ApprovedBy string `json:"approvedBy"`
	Amount float64 `json:"amount"`
	DueDate time.Time `json:"dueDate"`
	Region string `json:"region"`
	Currency string `json:"currency"`
	RatePercent float64 `json:"ratePercent"`
	CreatedAt time.Time `json:"createdAt"`
	EffectiveDate time.Time `json:"effectiveDate"`
	FeeAmount float64 `json:"feeAmount"`
	Channel string `json:"channel"`
	Term int `json:"term"`
	Active bool `json:"active"`
	Reference string `json:"reference"`
	Status string `json:"status"`
	ReasonCode string `json:"reasonCode"`
	ExpiryDate time.Time `json:"expiryDate"`
	Score int `json:"score"`
	RiskBand string `json:"riskBand"`
	UpdatedAt time.Time `json:"updatedAt"`
	ExternalId string `json:"externalId"`
	BranchCode string `json:"branchCode"`
}
