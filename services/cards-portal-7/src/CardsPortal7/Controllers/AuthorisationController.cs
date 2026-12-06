using CardsPortal7.Domain;
using CardsPortal7.Services;
using Microsoft.AspNetCore.Mvc;

namespace CardsPortal7.Controllers;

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
