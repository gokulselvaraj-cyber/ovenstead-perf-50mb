package contactattempt

import "time"

type ContactAttempt struct {
	ID string `json:"id"`
	RiskBand string `json:"riskBand"`
	CustomerId string `json:"customerId"`
	Reference string `json:"reference"`
	Region string `json:"region"`
	ExpiryDate time.Time `json:"expiryDate"`
	BranchCode string `json:"branchCode"`
	AccountId string `json:"accountId"`
	ExternalId string `json:"externalId"`
	ReasonCode string `json:"reasonCode"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Channel string `json:"channel"`
	DueDate time.Time `json:"dueDate"`
	RatePercent float64 `json:"ratePercent"`
	Active bool `json:"active"`
	Priority int `json:"priority"`
	Amount float64 `json:"amount"`
	UpdatedAt time.Time `json:"updatedAt"`
	ApprovedBy string `json:"approvedBy"`
	Currency string `json:"currency"`
	LimitAmount float64 `json:"limitAmount"`
	FeeAmount float64 `json:"feeAmount"`
	Attempts int `json:"attempts"`
	CreatedAt time.Time `json:"createdAt"`
	Score int `json:"score"`
	Term int `json:"term"`
	ProductCode string `json:"productCode"`
	Note string `json:"note"`
	Status string `json:"status"`
}
