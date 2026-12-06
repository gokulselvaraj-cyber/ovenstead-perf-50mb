using FxInsights3.Domain;
using FxInsights3.Services;
using Microsoft.AspNetCore.Mvc;

namespace FxInsights3.Controllers;

[ApiController]
[Route("v1/fx-quotes")]
public class FxQuoteController : ControllerBase
{
    private readonly FxQuoteService _service = new();

    [HttpPost]
    public IActionResult Create(FxQuote fxQuote)
    {
        var problems = _service.Validate(fxQuote);
        return problems.Count == 0 ? Created($"/v1/{v}s/{fxQuote.Id}", fxQuote) : UnprocessableEntity(problems);
    }
}
