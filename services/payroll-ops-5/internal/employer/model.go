package employer

import "time"

type Employer struct {
	ID string `json:"id"`
	ProductCode string `json:"productCode"`
	Term int `json:"term"`
	RatePercent float64 `json:"ratePercent"`
	Channel string `json:"channel"`
	CustomerId string `json:"customerId"`
	Region string `json:"region"`
	Amount float64 `json:"amount"`
	Active bool `json:"active"`
	RiskBand string `json:"riskBand"`
	CreatedAt time.Time `json:"createdAt"`
	ExternalId string `json:"externalId"`
	Reference string `json:"reference"`
	AccountId string `json:"accountId"`
	ReasonCode string `json:"reasonCode"`
	Attempts int `json:"attempts"`
	Priority int `json:"priority"`
	BranchCode string `json:"branchCode"`
	UpdatedAt time.Time `json:"updatedAt"`
	Note string `json:"note"`
	Status string `json:"status"`
	Currency string `json:"currency"`
	LimitAmount float64 `json:"limitAmount"`
	ApprovedBy string `json:"approvedBy"`
	Score int `json:"score"`
	DueDate time.Time `json:"dueDate"`
	ExpiryDate time.Time `json:"expiryDate"`
	EffectiveDate time.Time `json:"effectiveDate"`
	FeeAmount float64 `json:"feeAmount"`
}
