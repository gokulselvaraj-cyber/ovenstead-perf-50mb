using PayrollPortal.Domain;
using PayrollPortal.Services;
using Microsoft.AspNetCore.Mvc;

namespace PayrollPortal.Controllers;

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
