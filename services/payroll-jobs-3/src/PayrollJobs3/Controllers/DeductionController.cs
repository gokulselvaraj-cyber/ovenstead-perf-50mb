using PayrollJobs3.Domain;
using PayrollJobs3.Services;
using Microsoft.AspNetCore.Mvc;

namespace PayrollJobs3.Controllers;

[ApiController]
[Route("v1/deductions")]
public class DeductionController : ControllerBase
{
    private readonly DeductionService _service = new();

    [HttpPost]
    public IActionResult Create(Deduction deduction)
    {
        var problems = _service.Validate(deduction);
        return problems.Count == 0 ? Created($"/v1/{v}s/{deduction.Id}", deduction) : UnprocessableEntity(problems);
    }
}
