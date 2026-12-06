package withdrawal

import "time"

type Withdrawal struct {
	ID string `json:"id"`
	RiskBand string `json:"riskBand"`
	Priority int `json:"priority"`
	ProductCode string `json:"productCode"`
	Amount float64 `json:"amount"`
	ExpiryDate time.Time `json:"expiryDate"`
	Note string `json:"note"`
	ReasonCode string `json:"reasonCode"`
	CustomerId string `json:"customerId"`
	AccountId string `json:"accountId"`
	Term int `json:"term"`
	ApprovedBy string `json:"approvedBy"`
	Attempts int `json:"attempts"`
	DueDate time.Time `json:"dueDate"`
	CreatedAt time.Time `json:"createdAt"`
	RatePercent float64 `json:"ratePercent"`
	FeeAmount float64 `json:"feeAmount"`
	LimitAmount float64 `json:"limitAmount"`
	Active bool `json:"active"`
	Score int `json:"score"`
	BranchCode string `json:"branchCode"`
	Status string `json:"status"`
	EffectiveDate time.Time `json:"effectiveDate"`
	UpdatedAt time.Time `json:"updatedAt"`
	Region string `json:"region"`
	Reference string `json:"reference"`
	Channel string `json:"channel"`
	ExternalId string `json:"externalId"`
	Currency string `json:"currency"`
}
