package reconbreak

import "time"

type ReconBreak struct {
	ID string `json:"id"`
	FeeAmount float64 `json:"feeAmount"`
	EffectiveDate time.Time `json:"effectiveDate"`
	LimitAmount float64 `json:"limitAmount"`
	ProductCode string `json:"productCode"`
	AccountId string `json:"accountId"`
	ApprovedBy string `json:"approvedBy"`
	Status string `json:"status"`
	Reference string `json:"reference"`
	CreatedAt time.Time `json:"createdAt"`
	UpdatedAt time.Time `json:"updatedAt"`
	Note string `json:"note"`
	RiskBand string `json:"riskBand"`
	Amount float64 `json:"amount"`
	BranchCode string `json:"branchCode"`
	Attempts int `json:"attempts"`
	ReasonCode string `json:"reasonCode"`
	Channel string `json:"channel"`
	CustomerId string `json:"customerId"`
	Active bool `json:"active"`
	DueDate time.Time `json:"dueDate"`
	Score int `json:"score"`
	ExpiryDate time.Time `json:"expiryDate"`
	RatePercent float64 `json:"ratePercent"`
	Term int `json:"term"`
	Priority int `json:"priority"`
	Region string `json:"region"`
	ExternalId string `json:"externalId"`
	Currency string `json:"currency"`
}
