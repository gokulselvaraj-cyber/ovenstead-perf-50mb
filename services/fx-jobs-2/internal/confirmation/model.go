package confirmation

import "time"

type Confirmation struct {
	ID string `json:"id"`
	LimitAmount float64 `json:"limitAmount"`
	Currency string `json:"currency"`
	ExternalId string `json:"externalId"`
	Score int `json:"score"`
	RatePercent float64 `json:"ratePercent"`
	ApprovedBy string `json:"approvedBy"`
	DueDate time.Time `json:"dueDate"`
	RiskBand string `json:"riskBand"`
	Amount float64 `json:"amount"`
	AccountId string `json:"accountId"`
	BranchCode string `json:"branchCode"`
	ReasonCode string `json:"reasonCode"`
	ProductCode string `json:"productCode"`
	Priority int `json:"priority"`
	CustomerId string `json:"customerId"`
	Attempts int `json:"attempts"`
	Active bool `json:"active"`
	Note string `json:"note"`
	Term int `json:"term"`
	Channel string `json:"channel"`
	CreatedAt time.Time `json:"createdAt"`
	ExpiryDate time.Time `json:"expiryDate"`
	FeeAmount float64 `json:"feeAmount"`
	Status string `json:"status"`
	UpdatedAt time.Time `json:"updatedAt"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Reference string `json:"reference"`
	Region string `json:"region"`
}
