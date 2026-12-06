using FxSync2.Domain;
using FxSync2.Services;
using Microsoft.AspNetCore.Mvc;

namespace FxSync2.Controllers;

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
