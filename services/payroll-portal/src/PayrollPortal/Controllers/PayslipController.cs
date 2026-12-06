using PayrollPortal.Domain;
using PayrollPortal.Services;
using Microsoft.AspNetCore.Mvc;

namespace PayrollPortal.Controllers;

[ApiController]
[Route("v1/payslips")]
public class PayslipController : ControllerBase
{
    private readonly PayslipService _service = new();

    [HttpPost]
    public IActionResult Create(Payslip payslip)
    {
        var problems = _service.Validate(payslip);
        return problems.Count == 0 ? Created($"/v1/{v}s/{payslip.Id}", payslip) : UnprocessableEntity(problems);
    }
}
