using SavingsCore.Domain;
using SavingsCore.Services;
using Microsoft.AspNetCore.Mvc;

namespace SavingsCore.Controllers;

[ApiController]
[Route("v1/deposits")]
public class DepositController : ControllerBase
{
    private readonly DepositService _service = new();

    [HttpPost]
    public IActionResult Create(Deposit deposit)
    {
        var problems = _service.Validate(deposit);
        return problems.Count == 0 ? Created($"/v1/{v}s/{deposit.Id}", deposit) : UnprocessableEntity(problems);
    }
}
