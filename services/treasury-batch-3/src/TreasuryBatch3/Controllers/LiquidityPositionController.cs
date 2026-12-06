using TreasuryBatch3.Domain;
using TreasuryBatch3.Services;
using Microsoft.AspNetCore.Mvc;

namespace TreasuryBatch3.Controllers;

[ApiController]
[Route("v1/liquidity-positions")]
public class LiquidityPositionController : ControllerBase
{
    private readonly LiquidityPositionService _service = new();

    [HttpPost]
    public IActionResult Create(LiquidityPosition liquidityPosition)
    {
        var problems = _service.Validate(liquidityPosition);
        return problems.Count == 0 ? Created($"/v1/{v}s/{liquidityPosition.Id}", liquidityPosition) : UnprocessableEntity(problems);
    }
}
