using ReconciliationWorker2.Domain;
using ReconciliationWorker2.Services;
using Microsoft.AspNetCore.Mvc;

namespace ReconciliationWorker2.Controllers;

[ApiController]
[Route("v1/adjustments")]
public class AdjustmentController : ControllerBase
{
    private readonly AdjustmentService _service = new();

    [HttpPost]
    public IActionResult Create(Adjustment adjustment)
    {
        var problems = _service.Validate(adjustment);
        return problems.Count == 0 ? Created($"/v1/{v}s/{adjustment.Id}", adjustment) : UnprocessableEntity(problems);
    }
}
