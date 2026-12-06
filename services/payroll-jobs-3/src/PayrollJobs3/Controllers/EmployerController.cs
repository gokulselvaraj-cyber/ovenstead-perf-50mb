using PayrollJobs3.Domain;
using PayrollJobs3.Services;
using Microsoft.AspNetCore.Mvc;

namespace PayrollJobs3.Controllers;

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
