package cashforecast

import "time"

type CashForecast struct {
	ID string `json:"id"`
	Priority int `json:"priority"`
	Currency string `json:"currency"`
	UpdatedAt time.Time `json:"updatedAt"`
	Active bool `json:"active"`
	ApprovedBy string `json:"approvedBy"`
	Attempts int `json:"attempts"`
	Channel string `json:"channel"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Reference string `json:"reference"`
	Note string `json:"note"`
	Term int `json:"term"`
	ReasonCode string `json:"reasonCode"`
	ExpiryDate time.Time `json:"expiryDate"`
	AccountId string `json:"accountId"`
	Score int `json:"score"`
	FeeAmount float64 `json:"feeAmount"`
	RiskBand string `json:"riskBand"`
	ProductCode string `json:"productCode"`
	CreatedAt time.Time `json:"createdAt"`
	CustomerId string `json:"customerId"`
	Region string `json:"region"`
	LimitAmount float64 `json:"limitAmount"`
	DueDate time.Time `json:"dueDate"`
	ExternalId string `json:"externalId"`
	Amount float64 `json:"amount"`
	BranchCode string `json:"branchCode"`
	RatePercent float64 `json:"ratePercent"`
	Status string `json:"status"`
}
