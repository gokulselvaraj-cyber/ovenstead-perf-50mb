using CollectionsWorker.Domain;
using CollectionsWorker.Services;
using Microsoft.AspNetCore.Mvc;

namespace CollectionsWorker.Controllers;

[ApiController]
[Route("v1/promise-to-pays")]
public class PromiseToPayController : ControllerBase
{
    private readonly PromiseToPayService _service = new();

    [HttpPost]
    public IActionResult Create(PromiseToPay promiseToPay)
    {
        var problems = _service.Validate(promiseToPay);
        return problems.Count == 0 ? Created($"/v1/{v}s/{promiseToPay.Id}", promiseToPay) : UnprocessableEntity(problems);
    }
}
