using SavingsOps2.Domain;
using SavingsOps2.Services;
using Microsoft.AspNetCore.Mvc;

namespace SavingsOps2.Controllers;

[ApiController]
[Route("v1/withdrawals")]
public class WithdrawalController : ControllerBase
{
    private readonly WithdrawalService _service = new();

    [HttpPost]
    public IActionResult Create(Withdrawal withdrawal)
    {
        var problems = _service.Validate(withdrawal);
        return problems.Count == 0 ? Created($"/v1/{v}s/{withdrawal.Id}", withdrawal) : UnprocessableEntity(problems);
    }
}
