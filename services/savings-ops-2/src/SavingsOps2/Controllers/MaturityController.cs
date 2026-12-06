using SavingsOps2.Domain;
using SavingsOps2.Services;
using Microsoft.AspNetCore.Mvc;

namespace SavingsOps2.Controllers;

[ApiController]
[Route("v1/maturitys")]
public class MaturityController : ControllerBase
{
    private readonly MaturityService _service = new();

    [HttpPost]
    public IActionResult Create(Maturity maturity)
    {
        var problems = _service.Validate(maturity);
        return problems.Count == 0 ? Created($"/v1/{v}s/{maturity.Id}", maturity) : UnprocessableEntity(problems);
    }
}
