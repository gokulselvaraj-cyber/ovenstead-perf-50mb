using FraudWorker4.Domain;
using FraudWorker4.Services;
using Microsoft.AspNetCore.Mvc;

namespace FraudWorker4.Controllers;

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
