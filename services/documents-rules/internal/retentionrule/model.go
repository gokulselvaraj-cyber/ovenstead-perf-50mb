package retentionrule

import "time"

type RetentionRule struct {
	ID string `json:"id"`
	DueDate time.Time `json:"dueDate"`
	FeeAmount float64 `json:"feeAmount"`
	Channel string `json:"channel"`
	Attempts int `json:"attempts"`
	ApprovedBy string `json:"approvedBy"`
	Priority int `json:"priority"`
	RiskBand string `json:"riskBand"`
	UpdatedAt time.Time `json:"updatedAt"`
	LimitAmount float64 `json:"limitAmount"`
	Score int `json:"score"`
	ExpiryDate time.Time `json:"expiryDate"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Term int `json:"term"`
	RatePercent float64 `json:"ratePercent"`
	CreatedAt time.Time `json:"createdAt"`
	ProductCode string `json:"productCode"`
	Note string `json:"note"`
	ExternalId string `json:"externalId"`
	Active bool `json:"active"`
	Status string `json:"status"`
	Currency string `json:"currency"`
	AccountId string `json:"accountId"`
	CustomerId string `json:"customerId"`
	Reference string `json:"reference"`
	Region string `json:"region"`
	BranchCode string `json:"branchCode"`
	Amount float64 `json:"amount"`
	ReasonCode string `json:"reasonCode"`
}
