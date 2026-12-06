using TreasuryBatch3.Domain;
using TreasuryBatch3.Services;
using Microsoft.AspNetCore.Mvc;

namespace TreasuryBatch3.Controllers;

[ApiController]
[Route("v1/cash-forecasts")]
public class CashForecastController : ControllerBase
{
    private readonly CashForecastService _service = new();

    [HttpPost]
    public IActionResult Create(CashForecast cashForecast)
    {
        var problems = _service.Validate(cashForecast);
        return problems.Count == 0 ? Created($"/v1/{v}s/{cashForecast.Id}", cashForecast) : UnprocessableEntity(problems);
    }
}
