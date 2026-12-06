using OnboardingInsights.Domain;
using OnboardingInsights.Services;
using Microsoft.AspNetCore.Mvc;

namespace OnboardingInsights.Controllers;

[ApiController]
[Route("v1/invitations")]
public class InvitationController : ControllerBase
{
    private readonly InvitationService _service = new();

    [HttpPost]
    public IActionResult Create(Invitation invitation)
    {
        var problems = _service.Validate(invitation);
        return problems.Count == 0 ? Created($"/v1/{v}s/{invitation.Id}", invitation) : UnprocessableEntity(problems);
    }
}
