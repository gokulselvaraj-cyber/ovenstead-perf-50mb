using CardsPortal7.Domain;
using CardsPortal7.Services;
using Microsoft.AspNetCore.Mvc;

namespace CardsPortal7.Controllers;

[ApiController]
[Route("v1/card-accounts")]
public class CardAccountController : ControllerBase
{
    private readonly CardAccountService _service = new();

    [HttpPost]
    public IActionResult Create(CardAccount cardAccount)
    {
        var problems = _service.Validate(cardAccount);
        return problems.Count == 0 ? Created($"/v1/{v}s/{cardAccount.Id}", cardAccount) : UnprocessableEntity(problems);
    }
}
