using InsuranceBatch2.Domain;
using InsuranceBatch2.Services;
using Microsoft.AspNetCore.Mvc;

namespace InsuranceBatch2.Controllers;

[ApiController]
[Route("v1/policys")]
public class PolicyController : ControllerBase
{
    private readonly PolicyService _service = new();

    [HttpPost]
    public IActionResult Create(Policy policy)
    {
        var problems = _service.Validate(policy);
        return problems.Count == 0 ? Created($"/v1/{v}s/{policy.Id}", policy) : UnprocessableEntity(problems);
    }
}
