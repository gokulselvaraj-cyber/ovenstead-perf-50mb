package redemption

import "time"

type Redemption struct {
	ID string `json:"id"`
	UpdatedAt time.Time `json:"updatedAt"`
	CustomerId string `json:"customerId"`
	RatePercent float64 `json:"ratePercent"`
	ProductCode string `json:"productCode"`
	Region string `json:"region"`
	Channel string `json:"channel"`
	LimitAmount float64 `json:"limitAmount"`
	ApprovedBy string `json:"approvedBy"`
	Term int `json:"term"`
	RiskBand string `json:"riskBand"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Currency string `json:"currency"`
	FeeAmount float64 `json:"feeAmount"`
	Attempts int `json:"attempts"`
	Note string `json:"note"`
	ExpiryDate time.Time `json:"expiryDate"`
	ExternalId string `json:"externalId"`
	AccountId string `json:"accountId"`
	BranchCode string `json:"branchCode"`
	Amount float64 `json:"amount"`
	Status string `json:"status"`
	Score int `json:"score"`
	ReasonCode string `json:"reasonCode"`
	Reference string `json:"reference"`
	CreatedAt time.Time `json:"createdAt"`
	DueDate time.Time `json:"dueDate"`
	Priority int `json:"priority"`
	Active bool `json:"active"`
}
