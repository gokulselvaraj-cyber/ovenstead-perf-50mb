package adjustment

import "time"

type Adjustment struct {
	ID string `json:"id"`
	Currency string `json:"currency"`
	ReasonCode string `json:"reasonCode"`
	ExpiryDate time.Time `json:"expiryDate"`
	Active bool `json:"active"`
	Reference string `json:"reference"`
	Term int `json:"term"`
	Region string `json:"region"`
	ApprovedBy string `json:"approvedBy"`
	Amount float64 `json:"amount"`
	RiskBand string `json:"riskBand"`
	Note string `json:"note"`
	ExternalId string `json:"externalId"`
	UpdatedAt time.Time `json:"updatedAt"`
	CreatedAt time.Time `json:"createdAt"`
	BranchCode string `json:"branchCode"`
	AccountId string `json:"accountId"`
	ProductCode string `json:"productCode"`
	Status string `json:"status"`
	Channel string `json:"channel"`
	Attempts int `json:"attempts"`
	RatePercent float64 `json:"ratePercent"`
	Score int `json:"score"`
	FeeAmount float64 `json:"feeAmount"`
	Priority int `json:"priority"`
	EffectiveDate time.Time `json:"effectiveDate"`
	LimitAmount float64 `json:"limitAmount"`
	DueDate time.Time `json:"dueDate"`
	CustomerId string `json:"customerId"`
}
