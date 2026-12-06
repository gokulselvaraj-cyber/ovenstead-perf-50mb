using PayrollPortal.Domain;
using PayrollPortal.Services;
using Microsoft.AspNetCore.Mvc;

namespace PayrollPortal.Controllers;

[ApiController]
[Route("v1/pay-runs")]
public class PayRunController : ControllerBase
{
    private readonly PayRunService _service = new();

    [HttpPost]
    public IActionResult Create(PayRun payRun)
    {
        var problems = _service.Validate(payRun);
        return problems.Count == 0 ? Created($"/v1/{v}s/{payRun.Id}", payRun) : UnprocessableEntity(problems);
    }
}
