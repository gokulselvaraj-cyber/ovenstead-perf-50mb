using BranchGateway.Domain;
using BranchGateway.Services;
using Microsoft.AspNetCore.Mvc;

namespace BranchGateway.Controllers;

[ApiController]
[Route("v1/queues")]
public class QueueController : ControllerBase
{
    private readonly QueueService _service = new();

    [HttpPost]
    public IActionResult Create(Queue queue)
    {
        var problems = _service.Validate(queue);
        return problems.Count == 0 ? Created($"/v1/{v}s/{queue.Id}", queue) : UnprocessableEntity(problems);
    }
}
