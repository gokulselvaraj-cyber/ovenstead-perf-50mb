using LendingInsights.Domain;
using LendingInsights.Services;
using Microsoft.AspNetCore.Mvc;

namespace LendingInsights.Controllers;

[ApiController]
[Route("v1/collaterals")]
public class CollateralController : ControllerBase
{
    private readonly CollateralService _service = new();

    [HttpPost]
    public IActionResult Create(Collateral collateral)
    {
        var problems = _service.Validate(collateral);
        return problems.Count == 0 ? Created($"/v1/{v}s/{collateral.Id}", collateral) : UnprocessableEntity(problems);
    }
}
