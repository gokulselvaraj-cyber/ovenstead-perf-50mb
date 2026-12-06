using CardsPortal6.Domain;
using CardsPortal6.Services;
using Microsoft.AspNetCore.Mvc;

namespace CardsPortal6.Controllers;

[ApiController]
[Route("v1/card-limits")]
public class CardLimitController : ControllerBase
{
    private readonly CardLimitService _service = new();

    [HttpPost]
    public IActionResult Create(CardLimit cardLimit)
    {
        var problems = _service.Validate(cardLimit);
        return problems.Count == 0 ? Created($"/v1/{v}s/{cardLimit.Id}", cardLimit) : UnprocessableEntity(problems);
    }
}
