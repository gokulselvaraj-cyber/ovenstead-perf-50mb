using BranchGateway.Domain;
using BranchGateway.Services;
using Microsoft.AspNetCore.Mvc;

namespace BranchGateway.Controllers;

[ApiController]
[Route("v1/branchs")]
public class BranchController : ControllerBase
{
    private readonly BranchService _service = new();

    [HttpPost]
    public IActionResult Create(Branch branch)
    {
        var problems = _service.Validate(branch);
        return problems.Count == 0 ? Created($"/v1/{v}s/{branch.Id}", branch) : UnprocessableEntity(problems);
    }
}
