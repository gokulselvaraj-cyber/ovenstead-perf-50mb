using CardsPortal6.Domain;
using CardsPortal6.Services;
using Microsoft.AspNetCore.Mvc;

namespace CardsPortal6.Controllers;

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
