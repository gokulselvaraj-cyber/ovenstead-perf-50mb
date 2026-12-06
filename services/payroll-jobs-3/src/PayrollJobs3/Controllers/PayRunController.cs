using PayrollJobs3.Domain;
using PayrollJobs3.Services;
using Microsoft.AspNetCore.Mvc;

namespace PayrollJobs3.Controllers;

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
