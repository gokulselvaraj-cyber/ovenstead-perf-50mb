using CardsInsights3.Domain;
using CardsInsights3.Services;
using Microsoft.AspNetCore.Mvc;

namespace CardsInsights3.Controllers;

[ApiController]
[Route("v1/chargebacks")]
public class ChargebackController : ControllerBase
{
    private readonly ChargebackService _service = new();

    [HttpPost]
    public IActionResult Create(Chargeback chargeback)
    {
        var problems = _service.Validate(chargeback);
        return problems.Count == 0 ? Created($"/v1/{v}s/{chargeback.Id}", chargeback) : UnprocessableEntity(problems);
    }
}
