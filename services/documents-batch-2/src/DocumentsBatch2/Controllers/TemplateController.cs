using DocumentsBatch2.Domain;
using DocumentsBatch2.Services;
using Microsoft.AspNetCore.Mvc;

namespace DocumentsBatch2.Controllers;

[ApiController]
[Route("v1/templates")]
public class TemplateController : ControllerBase
{
    private readonly TemplateService _service = new();

    [HttpPost]
    public IActionResult Create(Template template)
    {
        var problems = _service.Validate(template);
        return problems.Count == 0 ? Created($"/v1/{v}s/{template.Id}", template) : UnprocessableEntity(problems);
    }
}
