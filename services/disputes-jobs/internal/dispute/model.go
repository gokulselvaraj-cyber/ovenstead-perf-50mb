package dispute

import "time"

type Dispute struct {
	ID string `json:"id"`
	ReasonCode string `json:"reasonCode"`
	Currency string `json:"currency"`
	Channel string `json:"channel"`
	Status string `json:"status"`
	Region string `json:"region"`
	AccountId string `json:"accountId"`
	ApprovedBy string `json:"approvedBy"`
	LimitAmount float64 `json:"limitAmount"`
	CreatedAt time.Time `json:"createdAt"`
	Note string `json:"note"`
	Score int `json:"score"`
	ProductCode string `json:"productCode"`
	UpdatedAt time.Time `json:"updatedAt"`
	ExternalId string `json:"externalId"`
	Amount float64 `json:"amount"`
	ExpiryDate time.Time `json:"expiryDate"`
	RatePercent float64 `json:"ratePercent"`
	CustomerId string `json:"customerId"`
	Attempts int `json:"attempts"`
	Term int `json:"term"`
	Reference string `json:"reference"`
	RiskBand string `json:"riskBand"`
	DueDate time.Time `json:"dueDate"`
	Active bool `json:"active"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Priority int `json:"priority"`
	BranchCode string `json:"branchCode"`
	FeeAmount float64 `json:"feeAmount"`
}
