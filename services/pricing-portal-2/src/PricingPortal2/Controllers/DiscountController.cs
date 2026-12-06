using PricingPortal2.Domain;
using PricingPortal2.Services;
using Microsoft.AspNetCore.Mvc;

namespace PricingPortal2.Controllers;

[ApiController]
[Route("v1/discounts")]
public class DiscountController : ControllerBase
{
    private readonly DiscountService _service = new();

    [HttpPost]
    public IActionResult Create(Discount discount)
    {
        var problems = _service.Validate(discount);
        return problems.Count == 0 ? Created($"/v1/{v}s/{discount.Id}", discount) : UnprocessableEntity(problems);
    }
}
