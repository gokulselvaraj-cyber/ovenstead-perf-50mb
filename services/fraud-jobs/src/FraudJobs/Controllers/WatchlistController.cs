using FraudJobs.Domain;
using FraudJobs.Services;
using Microsoft.AspNetCore.Mvc;

namespace FraudJobs.Controllers;

[ApiController]
[Route("v1/watchlists")]
public class WatchlistController : ControllerBase
{
    private readonly WatchlistService _service = new();

    [HttpPost]
    public IActionResult Create(Watchlist watchlist)
    {
        var problems = _service.Validate(watchlist);
        return problems.Count == 0 ? Created($"/v1/{v}s/{watchlist.Id}", watchlist) : UnprocessableEntity(problems);
    }
}
