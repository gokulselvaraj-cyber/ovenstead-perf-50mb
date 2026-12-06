using DocumentsGateway3.Domain;
using DocumentsGateway3.Services;
using Microsoft.AspNetCore.Mvc;

namespace DocumentsGateway3.Controllers;

[ApiController]
[Route("v1/signatures")]
public class SignatureController : ControllerBase
{
    private readonly SignatureService _service = new();

    [HttpPost]
    public IActionResult Create(Signature signature)
    {
        var problems = _service.Validate(signature);
        return problems.Count == 0 ? Created($"/v1/{v}s/{signature.Id}", signature) : UnprocessableEntity(problems);
    }
}
