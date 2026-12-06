package payslip

import "time"

type Payslip struct {
	ID string `json:"id"`
	Channel string `json:"channel"`
	Priority int `json:"priority"`
	ExternalId string `json:"externalId"`
	ApprovedBy string `json:"approvedBy"`
	Region string `json:"region"`
	Active bool `json:"active"`
	DueDate time.Time `json:"dueDate"`
	FeeAmount float64 `json:"feeAmount"`
	AccountId string `json:"accountId"`
	Status string `json:"status"`
	Amount float64 `json:"amount"`
	RatePercent float64 `json:"ratePercent"`
	CustomerId string `json:"customerId"`
	ExpiryDate time.Time `json:"expiryDate"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Attempts int `json:"attempts"`
	Score int `json:"score"`
	BranchCode string `json:"branchCode"`
	UpdatedAt time.Time `json:"updatedAt"`
	Term int `json:"term"`
	Note string `json:"note"`
	Reference string `json:"reference"`
	Currency string `json:"currency"`
	RiskBand string `json:"riskBand"`
	ReasonCode string `json:"reasonCode"`
	CreatedAt time.Time `json:"createdAt"`
	LimitAmount float64 `json:"limitAmount"`
	ProductCode string `json:"productCode"`
}
