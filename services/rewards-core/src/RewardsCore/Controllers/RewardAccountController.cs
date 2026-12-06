using RewardsCore.Domain;
using RewardsCore.Services;
using Microsoft.AspNetCore.Mvc;

namespace RewardsCore.Controllers;

[ApiController]
[Route("v1/reward-accounts")]
public class RewardAccountController : ControllerBase
{
    private readonly RewardAccountService _service = new();

    [HttpPost]
    public IActionResult Create(RewardAccount rewardAccount)
    {
        var problems = _service.Validate(rewardAccount);
        return problems.Count == 0 ? Created($"/v1/{v}s/{rewardAccount.Id}", rewardAccount) : UnprocessableEntity(problems);
    }
}
