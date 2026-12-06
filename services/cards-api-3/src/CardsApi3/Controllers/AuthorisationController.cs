using CardsApi3.Domain;
using CardsApi3.Services;
using Microsoft.AspNetCore.Mvc;

namespace CardsApi3.Controllers;

[ApiController]
[Route("v1/authorisations")]
public class AuthorisationController : ControllerBase
{
    private readonly AuthorisationService _service = new();

    [HttpPost]
    public IActionResult Create(Authorisation authorisation)
    {
        var problems = _service.Validate(authorisation);
        return problems.Count == 0 ? Created($"/v1/{v}s/{authorisation.Id}", authorisation) : UnprocessableEntity(problems);
    }
}
