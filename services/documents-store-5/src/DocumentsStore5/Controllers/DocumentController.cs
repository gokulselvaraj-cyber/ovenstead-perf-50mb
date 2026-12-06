using DocumentsStore5.Domain;
using DocumentsStore5.Services;
using Microsoft.AspNetCore.Mvc;

namespace DocumentsStore5.Controllers;

[ApiController]
[Route("v1/documents")]
public class DocumentController : ControllerBase
{
    private readonly DocumentService _service = new();

    [HttpPost]
    public IActionResult Create(Document document)
    {
        var problems = _service.Validate(document);
        return problems.Count == 0 ? Created($"/v1/{v}s/{document.Id}", document) : UnprocessableEntity(problems);
    }
}
