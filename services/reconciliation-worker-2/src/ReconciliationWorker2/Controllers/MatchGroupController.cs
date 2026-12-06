using ReconciliationWorker2.Domain;
using ReconciliationWorker2.Services;
using Microsoft.AspNetCore.Mvc;

namespace ReconciliationWorker2.Controllers;

[ApiController]
[Route("v1/match-groups")]
public class MatchGroupController : ControllerBase
{
    private readonly MatchGroupService _service = new();

    [HttpPost]
    public IActionResult Create(MatchGroup matchGroup)
    {
        var problems = _service.Validate(matchGroup);
        return problems.Count == 0 ? Created($"/v1/{v}s/{matchGroup.Id}", matchGroup) : UnprocessableEntity(problems);
    }
}
