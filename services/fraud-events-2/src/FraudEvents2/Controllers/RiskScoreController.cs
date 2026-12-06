using FraudEvents2.Domain;
using FraudEvents2.Services;
using Microsoft.AspNetCore.Mvc;

namespace FraudEvents2.Controllers;

[ApiController]
[Route("v1/risk-scores")]
public class RiskScoreController : ControllerBase
{
    private readonly RiskScoreService _service = new();

    [HttpPost]
    public IActionResult Create(RiskScore riskScore)
    {
        var problems = _service.Validate(riskScore);
        return problems.Count == 0 ? Created($"/v1/{v}s/{riskScore.Id}", riskScore) : UnprocessableEntity(problems);
    }
}
