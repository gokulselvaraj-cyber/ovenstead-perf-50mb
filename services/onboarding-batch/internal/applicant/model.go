package applicant

import "time"

type Applicant struct {
	ID string `json:"id"`
	RatePercent float64 `json:"ratePercent"`
	Priority int `json:"priority"`
	Active bool `json:"active"`
	Status string `json:"status"`
	Note string `json:"note"`
	Region string `json:"region"`
	RiskBand string `json:"riskBand"`
	Reference string `json:"reference"`
	ExternalId string `json:"externalId"`
	Term int `json:"term"`
	DueDate time.Time `json:"dueDate"`
	Amount float64 `json:"amount"`
	CustomerId string `json:"customerId"`
	CreatedAt time.Time `json:"createdAt"`
	BranchCode string `json:"branchCode"`
	AccountId string `json:"accountId"`
	Currency string `json:"currency"`
	UpdatedAt time.Time `json:"updatedAt"`
	ExpiryDate time.Time `json:"expiryDate"`
	ApprovedBy string `json:"approvedBy"`
	LimitAmount float64 `json:"limitAmount"`
	Score int `json:"score"`
	ProductCode string `json:"productCode"`
	Attempts int `json:"attempts"`
	ReasonCode string `json:"reasonCode"`
	EffectiveDate time.Time `json:"effectiveDate"`
	FeeAmount float64 `json:"feeAmount"`
	Channel string `json:"channel"`
}
