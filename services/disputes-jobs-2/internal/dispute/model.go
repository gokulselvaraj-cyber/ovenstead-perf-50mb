package dispute

import "time"

type Dispute struct {
	ID string `json:"id"`
	Status string `json:"status"`
	Priority int `json:"priority"`
	ExternalId string `json:"externalId"`
	ReasonCode string `json:"reasonCode"`
	AccountId string `json:"accountId"`
	RiskBand string `json:"riskBand"`
	BranchCode string `json:"branchCode"`
	Region string `json:"region"`
	CustomerId string `json:"customerId"`
	CreatedAt time.Time `json:"createdAt"`
	ExpiryDate time.Time `json:"expiryDate"`
	FeeAmount float64 `json:"feeAmount"`
	Active bool `json:"active"`
	Channel string `json:"channel"`
	Currency string `json:"currency"`
	EffectiveDate time.Time `json:"effectiveDate"`
	LimitAmount float64 `json:"limitAmount"`
	Term int `json:"term"`
	ProductCode string `json:"productCode"`
	ApprovedBy string `json:"approvedBy"`
	Score int `json:"score"`
	Amount float64 `json:"amount"`
	Reference string `json:"reference"`
	Attempts int `json:"attempts"`
	Note string `json:"note"`
	RatePercent float64 `json:"ratePercent"`
	UpdatedAt time.Time `json:"updatedAt"`
	DueDate time.Time `json:"dueDate"`
}
