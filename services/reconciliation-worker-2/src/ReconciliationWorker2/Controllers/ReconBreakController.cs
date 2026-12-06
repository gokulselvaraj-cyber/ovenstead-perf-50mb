using ReconciliationWorker2.Domain;
using ReconciliationWorker2.Services;
using Microsoft.AspNetCore.Mvc;

namespace ReconciliationWorker2.Controllers;

[ApiController]
[Route("v1/recon-breaks")]
public class ReconBreakController : ControllerBase
{
    private readonly ReconBreakService _service = new();

    [HttpPost]
    public IActionResult Create(ReconBreak reconBreak)
    {
        var problems = _service.Validate(reconBreak);
        return problems.Count == 0 ? Created($"/v1/{v}s/{reconBreak.Id}", reconBreak) : UnprocessableEntity(problems);
    }
}
