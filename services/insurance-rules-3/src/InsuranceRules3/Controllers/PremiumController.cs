using InsuranceRules3.Domain;
using InsuranceRules3.Services;
using Microsoft.AspNetCore.Mvc;

namespace InsuranceRules3.Controllers;

[ApiController]
[Route("v1/premiums")]
public class PremiumController : ControllerBase
{
    private readonly PremiumService _service = new();

    [HttpPost]
    public IActionResult Create(Premium premium)
    {
        var problems = _service.Validate(premium);
        return problems.Count == 0 ? Created($"/v1/{v}s/{premium.Id}", premium) : UnprocessableEntity(problems);
    }
}
