package evidence

import "time"

type Evidence struct {
	ID string `json:"id"`
	BranchCode string `json:"branchCode"`
	Currency string `json:"currency"`
	ApprovedBy string `json:"approvedBy"`
	ExpiryDate time.Time `json:"expiryDate"`
	RatePercent float64 `json:"ratePercent"`
	Attempts int `json:"attempts"`
	ExternalId string `json:"externalId"`
	CreatedAt time.Time `json:"createdAt"`
	Note string `json:"note"`
	Priority int `json:"priority"`
	DueDate time.Time `json:"dueDate"`
	Amount float64 `json:"amount"`
	Score int `json:"score"`
	Active bool `json:"active"`
	Term int `json:"term"`
	AccountId string `json:"accountId"`
	CustomerId string `json:"customerId"`
	Region string `json:"region"`
	LimitAmount float64 `json:"limitAmount"`
	UpdatedAt time.Time `json:"updatedAt"`
	Status string `json:"status"`
	Reference string `json:"reference"`
	ProductCode string `json:"productCode"`
	RiskBand string `json:"riskBand"`
	ReasonCode string `json:"reasonCode"`
	FeeAmount float64 `json:"feeAmount"`
	Channel string `json:"channel"`
	EffectiveDate time.Time `json:"effectiveDate"`
}
