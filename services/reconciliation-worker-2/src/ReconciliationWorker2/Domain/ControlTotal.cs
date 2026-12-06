namespace ReconciliationWorker2.Domain;

public class ControlTotal
{
    public string Id { get; set; } = "";

    public DateTimeOffset? UpdatedAt { get; set; }

    public decimal? LimitAmount { get; set; }

    public string ExternalId { get; set; }

    public DateTimeOffset? CreatedAt { get; set; }

    public string Region { get; set; }

    public string RiskBand { get; set; }

    public int? Term { get; set; }

    public int? Priority { get; set; }

    public DateOnly? ExpiryDate { get; set; }

    public string Note { get; set; }

    public string ProductCode { get; set; }

    public string Channel { get; set; }

    public bool? Active { get; set; }

    public string ApprovedBy { get; set; }

    public decimal? RatePercent { get; set; }

    public string BranchCode { get; set; }

    public string Status { get; set; }

    public string ReasonCode { get; set; }

    public decimal? Amount { get; set; }

    public string CustomerId { get; set; }

    public string AccountId { get; set; }

    public decimal? FeeAmount { get; set; }

    public int? Score { get; set; }

    public string Reference { get; set; }

    public int? Attempts { get; set; }

    public DateOnly? EffectiveDate { get; set; }

    public DateOnly? DueDate { get; set; }

    public string Currency { get; set; }
}
