using ReconciliationWorker2.Domain;
using ReconciliationWorker2.Services;
using Microsoft.AspNetCore.Mvc;

namespace ReconciliationWorker2.Controllers;

[ApiController]
[Route("v1/control-totals")]
public class ControlTotalController : ControllerBase
{
    private readonly ControlTotalService _service = new();

    [HttpPost]
    public IActionResult Create(ControlTotal controlTotal)
    {
        var problems = _service.Validate(controlTotal);
        return problems.Count == 0 ? Created($"/v1/{v}s/{controlTotal.Id}", controlTotal) : UnprocessableEntity(problems);
    }
}
