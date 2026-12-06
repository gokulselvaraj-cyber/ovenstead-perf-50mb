using CollectionsStore.Domain;
using CollectionsStore.Services;
using Microsoft.AspNetCore.Mvc;

namespace CollectionsStore.Controllers;

[ApiController]
[Route("v1/plans")]
public class PlanController : ControllerBase
{
    private readonly PlanService _service = new();

    [HttpPost]
    public IActionResult Create(Plan plan)
    {
        var problems = _service.Validate(plan);
        return problems.Count == 0 ? Created($"/v1/{v}s/{plan.Id}", plan) : UnprocessableEntity(problems);
    }
}
