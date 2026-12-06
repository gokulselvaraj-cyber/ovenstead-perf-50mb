package contactattempt

import "time"

type ContactAttempt struct {
	ID string `json:"id"`
	Term int `json:"term"`
	Active bool `json:"active"`
	FeeAmount float64 `json:"feeAmount"`
	ApprovedBy string `json:"approvedBy"`
	Reference string `json:"reference"`
	CreatedAt time.Time `json:"createdAt"`
	Amount float64 `json:"amount"`
	ExpiryDate time.Time `json:"expiryDate"`
	BranchCode string `json:"branchCode"`
	UpdatedAt time.Time `json:"updatedAt"`
	CustomerId string `json:"customerId"`
	Status string `json:"status"`
	LimitAmount float64 `json:"limitAmount"`
	Score int `json:"score"`
	Region string `json:"region"`
	RatePercent float64 `json:"ratePercent"`
	RiskBand string `json:"riskBand"`
	ReasonCode string `json:"reasonCode"`
	Currency string `json:"currency"`
	Channel string `json:"channel"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ProductCode string `json:"productCode"`
	Note string `json:"note"`
	ExternalId string `json:"externalId"`
	Priority int `json:"priority"`
	Attempts int `json:"attempts"`
	AccountId string `json:"accountId"`
	DueDate time.Time `json:"dueDate"`
}
