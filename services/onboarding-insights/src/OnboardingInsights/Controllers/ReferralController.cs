using OnboardingInsights.Domain;
using OnboardingInsights.Services;
using Microsoft.AspNetCore.Mvc;

namespace OnboardingInsights.Controllers;

[ApiController]
[Route("v1/referrals")]
public class ReferralController : ControllerBase
{
    private readonly ReferralService _service = new();

    [HttpPost]
    public IActionResult Create(Referral referral)
    {
        var problems = _service.Validate(referral);
        return problems.Count == 0 ? Created($"/v1/{v}s/{referral.Id}", referral) : UnprocessableEntity(problems);
    }
}
