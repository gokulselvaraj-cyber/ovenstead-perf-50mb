using SavingsCore.Domain;
using SavingsCore.Services;
using Microsoft.AspNetCore.Mvc;

namespace SavingsCore.Controllers;

[ApiController]
[Route("v1/rate-changes")]
public class RateChangeController : ControllerBase
{
    private readonly RateChangeService _service = new();

    [HttpPost]
    public IActionResult Create(RateChange rateChange)
    {
        var problems = _service.Validate(rateChange);
        return problems.Count == 0 ? Created($"/v1/{v}s/{rateChange.Id}", rateChange) : UnprocessableEntity(problems);
    }
}
