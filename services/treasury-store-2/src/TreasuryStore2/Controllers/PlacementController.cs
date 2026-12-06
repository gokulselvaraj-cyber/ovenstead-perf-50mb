using TreasuryStore2.Domain;
using TreasuryStore2.Services;
using Microsoft.AspNetCore.Mvc;

namespace TreasuryStore2.Controllers;

[ApiController]
[Route("v1/placements")]
public class PlacementController : ControllerBase
{
    private readonly PlacementService _service = new();

    [HttpPost]
    public IActionResult Create(Placement placement)
    {
        var problems = _service.Validate(placement);
        return problems.Count == 0 ? Created($"/v1/{v}s/{placement.Id}", placement) : UnprocessableEntity(problems);
    }
}
