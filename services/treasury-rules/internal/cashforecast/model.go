package cashforecast

import "time"

type CashForecast struct {
	ID string `json:"id"`
	Reference string `json:"reference"`
	Channel string `json:"channel"`
	FeeAmount float64 `json:"feeAmount"`
	Attempts int `json:"attempts"`
	Note string `json:"note"`
	ProductCode string `json:"productCode"`
	Status string `json:"status"`
	RatePercent float64 `json:"ratePercent"`
	Currency string `json:"currency"`
	CreatedAt time.Time `json:"createdAt"`
	ExpiryDate time.Time `json:"expiryDate"`
	AccountId string `json:"accountId"`
	ExternalId string `json:"externalId"`
	LimitAmount float64 `json:"limitAmount"`
	Term int `json:"term"`
	UpdatedAt time.Time `json:"updatedAt"`
	CustomerId string `json:"customerId"`
	Active bool `json:"active"`
	ReasonCode string `json:"reasonCode"`
	BranchCode string `json:"branchCode"`
	DueDate time.Time `json:"dueDate"`
	RiskBand string `json:"riskBand"`
	Score int `json:"score"`
	Region string `json:"region"`
	Priority int `json:"priority"`
	Amount float64 `json:"amount"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ApprovedBy string `json:"approvedBy"`
}
