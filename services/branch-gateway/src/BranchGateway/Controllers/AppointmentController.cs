using BranchGateway.Domain;
using BranchGateway.Services;
using Microsoft.AspNetCore.Mvc;

namespace BranchGateway.Controllers;

[ApiController]
[Route("v1/appointments")]
public class AppointmentController : ControllerBase
{
    private readonly AppointmentService _service = new();

    [HttpPost]
    public IActionResult Create(Appointment appointment)
    {
        var problems = _service.Validate(appointment);
        return problems.Count == 0 ? Created($"/v1/{v}s/{appointment.Id}", appointment) : UnprocessableEntity(problems);
    }
}
