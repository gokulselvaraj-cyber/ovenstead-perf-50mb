package employer

import "time"

type Employer struct {
	ID string `json:"id"`
	CreatedAt time.Time `json:"createdAt"`
	ExpiryDate time.Time `json:"expiryDate"`
	AccountId string `json:"accountId"`
	DueDate time.Time `json:"dueDate"`
	Note string `json:"note"`
	ApprovedBy string `json:"approvedBy"`
	Active bool `json:"active"`
	RiskBand string `json:"riskBand"`
	Amount float64 `json:"amount"`
	Status string `json:"status"`
	RatePercent float64 `json:"ratePercent"`
	Priority int `json:"priority"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ReasonCode string `json:"reasonCode"`
	Attempts int `json:"attempts"`
	Currency string `json:"currency"`
	UpdatedAt time.Time `json:"updatedAt"`
	Channel string `json:"channel"`
	Term int `json:"term"`
	BranchCode string `json:"branchCode"`
	ProductCode string `json:"productCode"`
	FeeAmount float64 `json:"feeAmount"`
	Score int `json:"score"`
	CustomerId string `json:"customerId"`
	ExternalId string `json:"externalId"`
	Region string `json:"region"`
	Reference string `json:"reference"`
	LimitAmount float64 `json:"limitAmount"`
}
