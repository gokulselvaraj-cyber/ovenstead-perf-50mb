using CollectionsJobs3.Domain;
using CollectionsJobs3.Services;
using Microsoft.AspNetCore.Mvc;

namespace CollectionsJobs3.Controllers;

[ApiController]
[Route("v1/arrears")]
public class ArrearController : ControllerBase
{
    private readonly ArrearService _service = new();

    [HttpPost]
    public IActionResult Create(Arrear arrear)
    {
        var problems = _service.Validate(arrear);
        return problems.Count == 0 ? Created($"/v1/{v}s/{arrear.Id}", arrear) : UnprocessableEntity(problems);
    }
}
