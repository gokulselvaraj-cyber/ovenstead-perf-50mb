package dispute

import "time"

type Dispute struct {
	ID string `json:"id"`
	ApprovedBy string `json:"approvedBy"`
	CustomerId string `json:"customerId"`
	Term int `json:"term"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Priority int `json:"priority"`
	LimitAmount float64 `json:"limitAmount"`
	UpdatedAt time.Time `json:"updatedAt"`
	Reference string `json:"reference"`
	Region string `json:"region"`
	Note string `json:"note"`
	Status string `json:"status"`
	Amount float64 `json:"amount"`
	RatePercent float64 `json:"ratePercent"`
	RiskBand string `json:"riskBand"`
	Currency string `json:"currency"`
	CreatedAt time.Time `json:"createdAt"`
	AccountId string `json:"accountId"`
	ProductCode string `json:"productCode"`
	FeeAmount float64 `json:"feeAmount"`
	Score int `json:"score"`
	ReasonCode string `json:"reasonCode"`
	BranchCode string `json:"branchCode"`
	Active bool `json:"active"`
	DueDate time.Time `json:"dueDate"`
	ExternalId string `json:"externalId"`
	Attempts int `json:"attempts"`
	Channel string `json:"channel"`
	ExpiryDate time.Time `json:"expiryDate"`
}
