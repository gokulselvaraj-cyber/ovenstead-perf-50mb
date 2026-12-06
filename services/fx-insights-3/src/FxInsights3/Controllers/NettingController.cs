using FxInsights3.Domain;
using FxInsights3.Services;
using Microsoft.AspNetCore.Mvc;

namespace FxInsights3.Controllers;

[ApiController]
[Route("v1/nettings")]
public class NettingController : ControllerBase
{
    private readonly NettingService _service = new();

    [HttpPost]
    public IActionResult Create(Netting netting)
    {
        var problems = _service.Validate(netting);
        return problems.Count == 0 ? Created($"/v1/{v}s/{netting.Id}", netting) : UnprocessableEntity(problems);
    }
}
