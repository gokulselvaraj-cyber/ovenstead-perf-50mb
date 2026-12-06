using DocumentsGateway3.Domain;
using DocumentsGateway3.Services;
using Microsoft.AspNetCore.Mvc;

namespace DocumentsGateway3.Controllers;

[ApiController]
[Route("v1/retention-rules")]
public class RetentionRuleController : ControllerBase
{
    private readonly RetentionRuleService _service = new();

    [HttpPost]
    public IActionResult Create(RetentionRule retentionRule)
    {
        var problems = _service.Validate(retentionRule);
        return problems.Count == 0 ? Created($"/v1/{v}s/{retentionRule.Id}", retentionRule) : UnprocessableEntity(problems);
    }
}
