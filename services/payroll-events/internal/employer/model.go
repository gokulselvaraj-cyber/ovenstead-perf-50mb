package employer

import "time"

type Employer struct {
	ID string `json:"id"`
	UpdatedAt time.Time `json:"updatedAt"`
	RatePercent float64 `json:"ratePercent"`
	ProductCode string `json:"productCode"`
	LimitAmount float64 `json:"limitAmount"`
	Status string `json:"status"`
	ReasonCode string `json:"reasonCode"`
	Active bool `json:"active"`
	Region string `json:"region"`
	ExternalId string `json:"externalId"`
	ApprovedBy string `json:"approvedBy"`
	Note string `json:"note"`
	Channel string `json:"channel"`
	DueDate time.Time `json:"dueDate"`
	Amount float64 `json:"amount"`
	Priority int `json:"priority"`
	RiskBand string `json:"riskBand"`
	Term int `json:"term"`
	BranchCode string `json:"branchCode"`
	AccountId string `json:"accountId"`
	CreatedAt time.Time `json:"createdAt"`
	Reference string `json:"reference"`
	Currency string `json:"currency"`
	ExpiryDate time.Time `json:"expiryDate"`
	CustomerId string `json:"customerId"`
	Attempts int `json:"attempts"`
	EffectiveDate time.Time `json:"effectiveDate"`
	FeeAmount float64 `json:"feeAmount"`
	Score int `json:"score"`
}
