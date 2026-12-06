package arrangement

import "time"

type Arrangement struct {
	ID string `json:"id"`
	AccountId string `json:"accountId"`
	DueDate time.Time `json:"dueDate"`
	Amount float64 `json:"amount"`
	RiskBand string `json:"riskBand"`
	UpdatedAt time.Time `json:"updatedAt"`
	Region string `json:"region"`
	LimitAmount float64 `json:"limitAmount"`
	Reference string `json:"reference"`
	ProductCode string `json:"productCode"`
	Channel string `json:"channel"`
	Attempts int `json:"attempts"`
	RatePercent float64 `json:"ratePercent"`
	ExpiryDate time.Time `json:"expiryDate"`
	FeeAmount float64 `json:"feeAmount"`
	BranchCode string `json:"branchCode"`
	CreatedAt time.Time `json:"createdAt"`
	CustomerId string `json:"customerId"`
	ReasonCode string `json:"reasonCode"`
	ApprovedBy string `json:"approvedBy"`
	ExternalId string `json:"externalId"`
	Status string `json:"status"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Priority int `json:"priority"`
	Term int `json:"term"`
	Active bool `json:"active"`
	Score int `json:"score"`
	Note string `json:"note"`
	Currency string `json:"currency"`
}
