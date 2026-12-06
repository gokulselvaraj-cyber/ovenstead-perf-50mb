using CardsPortal6.Domain;
using CardsPortal6.Services;
using Microsoft.AspNetCore.Mvc;

namespace CardsPortal6.Controllers;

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
