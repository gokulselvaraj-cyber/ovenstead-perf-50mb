using CardsApi3.Domain;
using CardsApi3.Services;
using Microsoft.AspNetCore.Mvc;

namespace CardsApi3.Controllers;

[ApiController]
[Route("v1/tokens")]
public class TokenController : ControllerBase
{
    private readonly TokenService _service = new();

    [HttpPost]
    public IActionResult Create(Token token)
    {
        var problems = _service.Validate(token);
        return problems.Count == 0 ? Created($"/v1/{v}s/{token.Id}", token) : UnprocessableEntity(problems);
    }
}
