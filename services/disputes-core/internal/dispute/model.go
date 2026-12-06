package dispute

import "time"

type Dispute struct {
	ID string `json:"id"`
	Reference string `json:"reference"`
	LimitAmount float64 `json:"limitAmount"`
	Currency string `json:"currency"`
	Amount float64 `json:"amount"`
	RatePercent float64 `json:"ratePercent"`
	Score int `json:"score"`
	BranchCode string `json:"branchCode"`
	Attempts int `json:"attempts"`
	CustomerId string `json:"customerId"`
	ReasonCode string `json:"reasonCode"`
	ProductCode string `json:"productCode"`
	Region string `json:"region"`
	Status string `json:"status"`
	Term int `json:"term"`
	EffectiveDate time.Time `json:"effectiveDate"`
	AccountId string `json:"accountId"`
	ExternalId string `json:"externalId"`
	RiskBand string `json:"riskBand"`
	Channel string `json:"channel"`
	ApprovedBy string `json:"approvedBy"`
	ExpiryDate time.Time `json:"expiryDate"`
	Note string `json:"note"`
	DueDate time.Time `json:"dueDate"`
	CreatedAt time.Time `json:"createdAt"`
	Active bool `json:"active"`
	FeeAmount float64 `json:"feeAmount"`
	Priority int `json:"priority"`
	UpdatedAt time.Time `json:"updatedAt"`
}
