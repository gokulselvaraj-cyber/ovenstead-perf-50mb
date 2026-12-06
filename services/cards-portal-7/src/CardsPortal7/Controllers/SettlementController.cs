using CardsPortal7.Domain;
using CardsPortal7.Services;
using Microsoft.AspNetCore.Mvc;

namespace CardsPortal7.Controllers;

[ApiController]
[Route("v1/settlements")]
public class SettlementController : ControllerBase
{
    private readonly SettlementService _service = new();

    [HttpPost]
    public IActionResult Create(Settlement settlement)
    {
        var problems = _service.Validate(settlement);
        return problems.Count == 0 ? Created($"/v1/{v}s/{settlement.Id}", settlement) : UnprocessableEntity(problems);
    }
}
