using FxInsights3.Domain;
using FxInsights3.Services;
using Microsoft.AspNetCore.Mvc;

namespace FxInsights3.Controllers;

[ApiController]
[Route("v1/currency-pairs")]
public class CurrencyPairController : ControllerBase
{
    private readonly CurrencyPairService _service = new();

    [HttpPost]
    public IActionResult Create(CurrencyPair currencyPair)
    {
        var problems = _service.Validate(currencyPair);
        return problems.Count == 0 ? Created($"/v1/{v}s/{currencyPair.Id}", currencyPair) : UnprocessableEntity(problems);
    }
}
