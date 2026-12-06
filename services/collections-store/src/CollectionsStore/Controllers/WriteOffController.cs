using CollectionsStore.Domain;
using CollectionsStore.Services;
using Microsoft.AspNetCore.Mvc;

namespace CollectionsStore.Controllers;

[ApiController]
[Route("v1/write-offs")]
public class WriteOffController : ControllerBase
{
    private readonly WriteOffService _service = new();

    [HttpPost]
    public IActionResult Create(WriteOff writeOff)
    {
        var problems = _service.Validate(writeOff);
        return problems.Count == 0 ? Created($"/v1/{v}s/{writeOff.Id}", writeOff) : UnprocessableEntity(problems);
    }
}
