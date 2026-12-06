using PricingPortal2.Domain;
using PricingPortal2.Services;
using Microsoft.AspNetCore.Mvc;

namespace PricingPortal2.Controllers;

[ApiController]
[Route("v1/price-books")]
public class PriceBookController : ControllerBase
{
    private readonly PriceBookService _service = new();

    [HttpPost]
    public IActionResult Create(PriceBook priceBook)
    {
        var problems = _service.Validate(priceBook);
        return problems.Count == 0 ? Created($"/v1/{v}s/{priceBook.Id}", priceBook) : UnprocessableEntity(problems);
    }
}
