using InsuranceCore2.Domain;
using InsuranceCore2.Services;
using Microsoft.AspNetCore.Mvc;

namespace InsuranceCore2.Controllers;

[ApiController]
[Route("v1/beneficiarys")]
public class BeneficiaryController : ControllerBase
{
    private readonly BeneficiaryService _service = new();

    [HttpPost]
    public IActionResult Create(Beneficiary beneficiary)
    {
        var problems = _service.Validate(beneficiary);
        return problems.Count == 0 ? Created($"/v1/{v}s/{beneficiary.Id}", beneficiary) : UnprocessableEntity(problems);
    }
}
