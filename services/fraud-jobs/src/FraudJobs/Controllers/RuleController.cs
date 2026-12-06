using FraudJobs.Domain;
using FraudJobs.Services;
using Microsoft.AspNetCore.Mvc;

namespace FraudJobs.Controllers;

[ApiController]
[Route("v1/rules")]
public class RuleController : ControllerBase
{
    private readonly RuleService _service = new();

    [HttpPost]
    public IActionResult Create(Rule rule)
    {
        var problems = _service.Validate(rule);
        return problems.Count == 0 ? Created($"/v1/{v}s/{rule.Id}", rule) : UnprocessableEntity(problems);
    }
}
