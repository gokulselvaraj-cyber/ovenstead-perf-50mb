package arrangement

import "time"

type Arrangement struct {
	ID string `json:"id"`
	Note string `json:"note"`
	FeeAmount float64 `json:"feeAmount"`
	Reference string `json:"reference"`
	Priority int `json:"priority"`
	UpdatedAt time.Time `json:"updatedAt"`
	ProductCode string `json:"productCode"`
	Attempts int `json:"attempts"`
	Active bool `json:"active"`
	Channel string `json:"channel"`
	DueDate time.Time `json:"dueDate"`
	RatePercent float64 `json:"ratePercent"`
	AccountId string `json:"accountId"`
	ExpiryDate time.Time `json:"expiryDate"`
	ApprovedBy string `json:"approvedBy"`
	CustomerId string `json:"customerId"`
	Region string `json:"region"`
	CreatedAt time.Time `json:"createdAt"`
	BranchCode string `json:"branchCode"`
	ExternalId string `json:"externalId"`
	Term int `json:"term"`
	RiskBand string `json:"riskBand"`
	LimitAmount float64 `json:"limitAmount"`
	Currency string `json:"currency"`
	Score int `json:"score"`
	Amount float64 `json:"amount"`
	Status string `json:"status"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ReasonCode string `json:"reasonCode"`
}
