package contactattempt

import "time"

type ContactAttempt struct {
	ID string `json:"id"`
	Region string `json:"region"`
	ExternalId string `json:"externalId"`
	Term int `json:"term"`
	Status string `json:"status"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ProductCode string `json:"productCode"`
	Reference string `json:"reference"`
	RiskBand string `json:"riskBand"`
	ReasonCode string `json:"reasonCode"`
	ApprovedBy string `json:"approvedBy"`
	RatePercent float64 `json:"ratePercent"`
	Currency string `json:"currency"`
	CreatedAt time.Time `json:"createdAt"`
	Note string `json:"note"`
	Attempts int `json:"attempts"`
	CustomerId string `json:"customerId"`
	ExpiryDate time.Time `json:"expiryDate"`
	AccountId string `json:"accountId"`
	BranchCode string `json:"branchCode"`
	Active bool `json:"active"`
	Priority int `json:"priority"`
	DueDate time.Time `json:"dueDate"`
	Score int `json:"score"`
	LimitAmount float64 `json:"limitAmount"`
	UpdatedAt time.Time `json:"updatedAt"`
	FeeAmount float64 `json:"feeAmount"`
	Amount float64 `json:"amount"`
	Channel string `json:"channel"`
}
