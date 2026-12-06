package drawdown

import "time"

type Drawdown struct {
	ID string `json:"id"`
	RiskBand string `json:"riskBand"`
	Amount float64 `json:"amount"`
	FeeAmount float64 `json:"feeAmount"`
	Reference string `json:"reference"`
	Status string `json:"status"`
	Score int `json:"score"`
	ExpiryDate time.Time `json:"expiryDate"`
	ExternalId string `json:"externalId"`
	ReasonCode string `json:"reasonCode"`
	LimitAmount float64 `json:"limitAmount"`
	Note string `json:"note"`
	Attempts int `json:"attempts"`
	Channel string `json:"channel"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Currency string `json:"currency"`
	Active bool `json:"active"`
	CreatedAt time.Time `json:"createdAt"`
	AccountId string `json:"accountId"`
	Region string `json:"region"`
	ApprovedBy string `json:"approvedBy"`
	DueDate time.Time `json:"dueDate"`
	BranchCode string `json:"branchCode"`
	Priority int `json:"priority"`
	RatePercent float64 `json:"ratePercent"`
	CustomerId string `json:"customerId"`
	Term int `json:"term"`
	UpdatedAt time.Time `json:"updatedAt"`
	ProductCode string `json:"productCode"`
}
