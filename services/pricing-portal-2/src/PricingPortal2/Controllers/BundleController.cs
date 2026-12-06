using PricingPortal2.Domain;
using PricingPortal2.Services;
using Microsoft.AspNetCore.Mvc;

namespace PricingPortal2.Controllers;

[ApiController]
[Route("v1/bundles")]
public class BundleController : ControllerBase
{
    private readonly BundleService _service = new();

    [HttpPost]
    public IActionResult Create(Bundle bundle)
    {
        var problems = _service.Validate(bundle);
        return problems.Count == 0 ? Created($"/v1/{v}s/{bundle.Id}", bundle) : UnprocessableEntity(problems);
    }
}
