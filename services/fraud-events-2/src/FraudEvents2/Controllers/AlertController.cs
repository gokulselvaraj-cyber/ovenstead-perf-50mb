using FraudEvents2.Domain;
using FraudEvents2.Services;
using Microsoft.AspNetCore.Mvc;

namespace FraudEvents2.Controllers;

[ApiController]
[Route("v1/alerts")]
public class AlertController : ControllerBase
{
    private readonly AlertService _service = new();

    [HttpPost]
    public IActionResult Create(Alert alert)
    {
        var problems = _service.Validate(alert);
        return problems.Count == 0 ? Created($"/v1/{v}s/{alert.Id}", alert) : UnprocessableEntity(problems);
    }
}
