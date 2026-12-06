using BranchGateway.Domain;
using BranchGateway.Services;
using Microsoft.AspNetCore.Mvc;

namespace BranchGateway.Controllers;

[ApiController]
[Route("v1/cash-drawers")]
public class CashDrawerController : ControllerBase
{
    private readonly CashDrawerService _service = new();

    [HttpPost]
    public IActionResult Create(CashDrawer cashDrawer)
    {
        var problems = _service.Validate(cashDrawer);
        return problems.Count == 0 ? Created($"/v1/{v}s/{cashDrawer.Id}", cashDrawer) : UnprocessableEntity(problems);
    }
}
