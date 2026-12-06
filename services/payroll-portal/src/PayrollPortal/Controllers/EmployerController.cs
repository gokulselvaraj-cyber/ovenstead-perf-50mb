using PayrollPortal.Domain;
using PayrollPortal.Services;
using Microsoft.AspNetCore.Mvc;

namespace PayrollPortal.Controllers;

[ApiController]
[Route("v1/employers")]
public class EmployerController : ControllerBase
{
    private readonly EmployerService _service = new();

    [HttpPost]
    public IActionResult Create(Employer employer)
    {
        var problems = _service.Validate(employer);
        return problems.Count == 0 ? Created($"/v1/{v}s/{employer.Id}", employer) : UnprocessableEntity(problems);
    }
}
