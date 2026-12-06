using TreasuryBatch3.Domain;
using TreasuryBatch3.Services;
using Microsoft.AspNetCore.Mvc;

namespace TreasuryBatch3.Controllers;

[ApiController]
[Route("v1/counterpartys")]
public class CounterpartyController : ControllerBase
{
    private readonly CounterpartyService _service = new();

    [HttpPost]
    public IActionResult Create(Counterparty counterparty)
    {
        var problems = _service.Validate(counterparty);
        return problems.Count == 0 ? Created($"/v1/{v}s/{counterparty.Id}", counterparty) : UnprocessableEntity(problems);
    }
}
