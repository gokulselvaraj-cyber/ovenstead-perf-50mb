package dispute

import "time"

type Dispute struct {
	ID string `json:"id"`
	RiskBand string `json:"riskBand"`
	RatePercent float64 `json:"ratePercent"`
	CustomerId string `json:"customerId"`
	Channel string `json:"channel"`
	Priority int `json:"priority"`
	ReasonCode string `json:"reasonCode"`
	Term int `json:"term"`
	AccountId string `json:"accountId"`
	ProductCode string `json:"productCode"`
	BranchCode string `json:"branchCode"`
	UpdatedAt time.Time `json:"updatedAt"`
	Active bool `json:"active"`
	ApprovedBy string `json:"approvedBy"`
	LimitAmount float64 `json:"limitAmount"`
	Region string `json:"region"`
	Score int `json:"score"`
	FeeAmount float64 `json:"feeAmount"`
	DueDate time.Time `json:"dueDate"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Reference string `json:"reference"`
	ExpiryDate time.Time `json:"expiryDate"`
	Status string `json:"status"`
	Note string `json:"note"`
	CreatedAt time.Time `json:"createdAt"`
	ExternalId string `json:"externalId"`
	Currency string `json:"currency"`
	Amount float64 `json:"amount"`
	Attempts int `json:"attempts"`
}
