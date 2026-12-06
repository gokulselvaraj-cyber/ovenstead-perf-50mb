using FraudWorker4.Domain;
using FraudWorker4.Services;
using Microsoft.AspNetCore.Mvc;

namespace FraudWorker4.Controllers;

[ApiController]
[Route("v1/case-files")]
public class CaseFileController : ControllerBase
{
    private readonly CaseFileService _service = new();

    [HttpPost]
    public IActionResult Create(CaseFile caseFile)
    {
        var problems = _service.Validate(caseFile);
        return problems.Count == 0 ? Created($"/v1/{v}s/{caseFile.Id}", caseFile) : UnprocessableEntity(problems);
    }
}
