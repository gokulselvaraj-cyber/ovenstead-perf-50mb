using CardsPortal7.Domain;
using CardsPortal7.Services;
using Microsoft.AspNetCore.Mvc;

namespace CardsPortal7.Controllers;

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
