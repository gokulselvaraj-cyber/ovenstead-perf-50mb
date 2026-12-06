using FxInsights3.Domain;
using FxInsights3.Services;
using Microsoft.AspNetCore.Mvc;

namespace FxInsights3.Controllers;

[ApiController]
[Route("v1/confirmations")]
public class ConfirmationController : ControllerBase
{
    private readonly ConfirmationService _service = new();

    [HttpPost]
    public IActionResult Create(Confirmation confirmation)
    {
        var problems = _service.Validate(confirmation);
        return problems.Count == 0 ? Created($"/v1/{v}s/{confirmation.Id}", confirmation) : UnprocessableEntity(problems);
    }
}
