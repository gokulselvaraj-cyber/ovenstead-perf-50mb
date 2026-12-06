using InsuranceEvents.Domain;
using InsuranceEvents.Services;
using Microsoft.AspNetCore.Mvc;

namespace InsuranceEvents.Controllers;

[ApiController]
[Route("v1/claims")]
public class ClaimController : ControllerBase
{
    private readonly ClaimService _service = new();

    [HttpPost]
    public IActionResult Create(Claim claim)
    {
        var problems = _service.Validate(claim);
        return problems.Count == 0 ? Created($"/v1/{v}s/{claim.Id}", claim) : UnprocessableEntity(problems);
    }
}
