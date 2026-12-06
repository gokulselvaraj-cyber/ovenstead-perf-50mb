package alert

import "time"

type Alert struct {
	ID string `json:"id"`
	Channel string `json:"channel"`
	ExternalId string `json:"externalId"`
	UpdatedAt time.Time `json:"updatedAt"`
	RiskBand string `json:"riskBand"`
	FeeAmount float64 `json:"feeAmount"`
	ApprovedBy string `json:"approvedBy"`
	RatePercent float64 `json:"ratePercent"`
	Active bool `json:"active"`
	Amount float64 `json:"amount"`
	CreatedAt time.Time `json:"createdAt"`
	Region string `json:"region"`
	Score int `json:"score"`
	Attempts int `json:"attempts"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ExpiryDate time.Time `json:"expiryDate"`
	Currency string `json:"currency"`
	ReasonCode string `json:"reasonCode"`
	AccountId string `json:"accountId"`
	LimitAmount float64 `json:"limitAmount"`
	Note string `json:"note"`
	BranchCode string `json:"branchCode"`
	ProductCode string `json:"productCode"`
	CustomerId string `json:"customerId"`
	Priority int `json:"priority"`
	Reference string `json:"reference"`
	DueDate time.Time `json:"dueDate"`
	Term int `json:"term"`
	Status string `json:"status"`
}
