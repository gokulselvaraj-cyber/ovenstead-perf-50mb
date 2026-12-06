package payslip

import "time"

type Payslip struct {
	ID string `json:"id"`
	Active bool `json:"active"`
	RiskBand string `json:"riskBand"`
	ExternalId string `json:"externalId"`
	Amount float64 `json:"amount"`
	BranchCode string `json:"branchCode"`
	ApprovedBy string `json:"approvedBy"`
	FeeAmount float64 `json:"feeAmount"`
	Channel string `json:"channel"`
	DueDate time.Time `json:"dueDate"`
	RatePercent float64 `json:"ratePercent"`
	Term int `json:"term"`
	Region string `json:"region"`
	Score int `json:"score"`
	ProductCode string `json:"productCode"`
	Status string `json:"status"`
	CreatedAt time.Time `json:"createdAt"`
	AccountId string `json:"accountId"`
	UpdatedAt time.Time `json:"updatedAt"`
	Note string `json:"note"`
	Currency string `json:"currency"`
	Attempts int `json:"attempts"`
	Priority int `json:"priority"`
	ExpiryDate time.Time `json:"expiryDate"`
	Reference string `json:"reference"`
	LimitAmount float64 `json:"limitAmount"`
	ReasonCode string `json:"reasonCode"`
	CustomerId string `json:"customerId"`
	EffectiveDate time.Time `json:"effectiveDate"`
}
