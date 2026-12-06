using LendingInsights.Domain;
using LendingInsights.Services;
using Microsoft.AspNetCore.Mvc;

namespace LendingInsights.Controllers;

[ApiController]
[Route("v1/repayments")]
public class RepaymentController : ControllerBase
{
    private readonly RepaymentService _service = new();

    [HttpPost]
    public IActionResult Create(Repayment repayment)
    {
        var problems = _service.Validate(repayment);
        return problems.Count == 0 ? Created($"/v1/{v}s/{repayment.Id}", repayment) : UnprocessableEntity(problems);
    }
}
