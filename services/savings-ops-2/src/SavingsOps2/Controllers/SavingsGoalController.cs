using SavingsOps2.Domain;
using SavingsOps2.Services;
using Microsoft.AspNetCore.Mvc;

namespace SavingsOps2.Controllers;

[ApiController]
[Route("v1/savings-goals")]
public class SavingsGoalController : ControllerBase
{
    private readonly SavingsGoalService _service = new();

    [HttpPost]
    public IActionResult Create(SavingsGoal savingsGoal)
    {
        var problems = _service.Validate(savingsGoal);
        return problems.Count == 0 ? Created($"/v1/{v}s/{savingsGoal.Id}", savingsGoal) : UnprocessableEntity(problems);
    }
}
