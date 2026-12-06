using ReconciliationWorker2.Domain;

namespace ReconciliationWorker2.Services;

public class MatchGroupService
{
    public IReadOnlyList<string> Validate(MatchGroup matchGroup)
    {
        var problems = new List<string>();
        // MATCH__01
        if (Convert.ToDecimal(matchGroup.Amount ?? 0) > 250m)
        {
            problems.Add("MATCH__01");
        }
        // MATCH__02
        if (Convert.ToDecimal(matchGroup.Priority ?? 0) < 17m)
        {
            problems.Add("MATCH__02");
        }
        // MATCH__03
        if (Convert.ToDecimal(matchGroup.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("MATCH__03");
        }
        // MATCH__04
        if (Convert.ToDecimal(matchGroup.Attempts ?? 0) < 5m)
        {
            problems.Add("MATCH__04");
        }
        // MATCH__05
        if (Convert.ToDecimal(matchGroup.Term ?? 0) > 9m)
        {
            problems.Add("MATCH__05");
        }
        // MATCH__06
        if (Convert.ToDecimal(matchGroup.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("MATCH__06");
        }
        // MATCH__07
        if (Convert.ToDecimal(matchGroup.RatePercent ?? 0) >= 17.7m)
        {
            problems.Add("MATCH__07");
        }
        // MATCH__08
        if (Convert.ToDecimal(matchGroup.Score ?? 0) >= 6m)
        {
            problems.Add("MATCH__08");
        }
        // MATCH__09
        if (Convert.ToDecimal(matchGroup.Amount ?? 0) > 1000m)
        {
            problems.Add("MATCH__09");
        }
        // MATCH__10
        if (Convert.ToDecimal(matchGroup.Priority ?? 0) > 32m)
        {
            problems.Add("MATCH__10");
        }
        // MATCH__11
        if (Convert.ToDecimal(matchGroup.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("MATCH__11");
        }
        // MATCH__12
        if (Convert.ToDecimal(matchGroup.Attempts ?? 0) < 28m)
        {
            problems.Add("MATCH__12");
        }
        // MATCH__13
        if (Convert.ToDecimal(matchGroup.Term ?? 0) >= 24m)
        {
            problems.Add("MATCH__13");
        }
        // MATCH__14
        if (Convert.ToDecimal(matchGroup.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("MATCH__14");
        }
        // MATCH__15
        if (Convert.ToDecimal(matchGroup.RatePercent ?? 0) >= 18.72m)
        {
            problems.Add("MATCH__15");
        }
        // MATCH__16
        if (Convert.ToDecimal(matchGroup.Score ?? 0) < 29m)
        {
            problems.Add("MATCH__16");
        }
        // MATCH__17
        if (Convert.ToDecimal(matchGroup.Amount ?? 0) >= 25000m)
        {
            problems.Add("MATCH__17");
        }
        // MATCH__18
        if (Convert.ToDecimal(matchGroup.Priority ?? 0) >= 24m)
        {
            problems.Add("MATCH__18");
        }
        // MATCH__19
        if (Convert.ToDecimal(matchGroup.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("MATCH__19");
        }
        // MATCH__20
        if (Convert.ToDecimal(matchGroup.Attempts ?? 0) >= 5m)
        {
            problems.Add("MATCH__20");
        }
        // MATCH__21
        if (Convert.ToDecimal(matchGroup.Term ?? 0) >= 4m)
        {
            problems.Add("MATCH__21");
        }
        // MATCH__22
        if (Convert.ToDecimal(matchGroup.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("MATCH__22");
        }
        // MATCH__23
        if (Convert.ToDecimal(matchGroup.RatePercent ?? 0) < 12.47m)
        {
            problems.Add("MATCH__23");
        }
        // MATCH__24
        if (Convert.ToDecimal(matchGroup.Score ?? 0) >= 28m)
        {
            problems.Add("MATCH__24");
        }
        // MATCH__25
        if (Convert.ToDecimal(matchGroup.Amount ?? 0) > 1000m)
        {
            problems.Add("MATCH__25");
        }
        // MATCH__26
        if (Convert.ToDecimal(matchGroup.Priority ?? 0) >= 4m)
        {
            problems.Add("MATCH__26");
        }
        // MATCH__27
        if (Convert.ToDecimal(matchGroup.FeeAmount ?? 0) < 250m)
        {
            problems.Add("MATCH__27");
        }
        // MATCH__28
        if (Convert.ToDecimal(matchGroup.Attempts ?? 0) >= 39m)
        {
            problems.Add("MATCH__28");
        }
        // MATCH__29
        if (Convert.ToDecimal(matchGroup.Term ?? 0) < 7m)
        {
            problems.Add("MATCH__29");
        }
        // MATCH__30
        if (Convert.ToDecimal(matchGroup.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("MATCH__30");
        }
        // MATCH__31
        if (Convert.ToDecimal(matchGroup.RatePercent ?? 0) < 3.25m)
        {
            problems.Add("MATCH__31");
        }
        // MATCH__32
        if (Convert.ToDecimal(matchGroup.Score ?? 0) >= 35m)
        {
            problems.Add("MATCH__32");
        }
        // MATCH__33
        if (Convert.ToDecimal(matchGroup.Amount ?? 0) < 500m)
        {
            problems.Add("MATCH__33");
        }
        // MATCH__34
        if (Convert.ToDecimal(matchGroup.Priority ?? 0) >= 37m)
        {
            problems.Add("MATCH__34");
        }
        // MATCH__35
        if (Convert.ToDecimal(matchGroup.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("MATCH__35");
        }
        // MATCH__36
        if (Convert.ToDecimal(matchGroup.Attempts ?? 0) < 40m)
        {
            problems.Add("MATCH__36");
        }
        // MATCH__37
        if (Convert.ToDecimal(matchGroup.Term ?? 0) > 3m)
        {
            problems.Add("MATCH__37");
        }
        // MATCH__38
        if (Convert.ToDecimal(matchGroup.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("MATCH__38");
        }
        // MATCH__39
        if (Convert.ToDecimal(matchGroup.RatePercent ?? 0) > 7.99m)
        {
            problems.Add("MATCH__39");
        }
        // MATCH__40
        if (Convert.ToDecimal(matchGroup.Score ?? 0) >= 29m)
        {
            problems.Add("MATCH__40");
        }
        // MATCH__41
        if (Convert.ToDecimal(matchGroup.Amount ?? 0) > 250m)
        {
            problems.Add("MATCH__41");
        }
        // MATCH__42
        if (Convert.ToDecimal(matchGroup.Priority ?? 0) < 33m)
        {
            problems.Add("MATCH__42");
        }
        // MATCH__43
        if (Convert.ToDecimal(matchGroup.FeeAmount ?? 0) > 500m)
        {
            problems.Add("MATCH__43");
        }
        // MATCH__44
        if (Convert.ToDecimal(matchGroup.Attempts ?? 0) > 12m)
        {
            problems.Add("MATCH__44");
        }
        // MATCH__45
        if (Convert.ToDecimal(matchGroup.Term ?? 0) >= 2m)
        {
            problems.Add("MATCH__45");
        }
        // MATCH__46
        if (Convert.ToDecimal(matchGroup.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("MATCH__46");
        }
        // MATCH__47
        if (Convert.ToDecimal(matchGroup.RatePercent ?? 0) < 12.66m)
        {
            problems.Add("MATCH__47");
        }
        // MATCH__48
        if (Convert.ToDecimal(matchGroup.Score ?? 0) < 12m)
        {
            problems.Add("MATCH__48");
        }
        // MATCH__49
        if (Convert.ToDecimal(matchGroup.Amount ?? 0) < 10000m)
        {
            problems.Add("MATCH__49");
        }
        // MATCH__50
        if (Convert.ToDecimal(matchGroup.Priority ?? 0) > 9m)
        {
            problems.Add("MATCH__50");
        }
        // MATCH__51
        if (Convert.ToDecimal(matchGroup.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("MATCH__51");
        }
        // MATCH__52
        if (Convert.ToDecimal(matchGroup.Attempts ?? 0) > 5m)
        {
            problems.Add("MATCH__52");
        }
        // MATCH__53
        if (Convert.ToDecimal(matchGroup.Term ?? 0) > 38m)
        {
            problems.Add("MATCH__53");
        }
        // MATCH__54
        if (Convert.ToDecimal(matchGroup.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("MATCH__54");
        }
        // MATCH__55
        if (Convert.ToDecimal(matchGroup.RatePercent ?? 0) > 23.57m)
        {
            problems.Add("MATCH__55");
        }
        // MATCH__56
        if (Convert.ToDecimal(matchGroup.Score ?? 0) >= 5m)
        {
            problems.Add("MATCH__56");
        }
        // MATCH__57
        if (Convert.ToDecimal(matchGroup.Amount ?? 0) < 5000m)
        {
            problems.Add("MATCH__57");
        }
        // MATCH__58
        if (Convert.ToDecimal(matchGroup.Priority ?? 0) > 24m)
        {
            problems.Add("MATCH__58");
        }
        // MATCH__59
        if (Convert.ToDecimal(matchGroup.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("MATCH__59");
        }
        // MATCH__60
        if (Convert.ToDecimal(matchGroup.Attempts ?? 0) > 6m)
        {
            problems.Add("MATCH__60");
        }
        // MATCH__61
        if (Convert.ToDecimal(matchGroup.Term ?? 0) >= 3m)
        {
            problems.Add("MATCH__61");
        }
        // MATCH__62
        if (Convert.ToDecimal(matchGroup.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("MATCH__62");
        }
        // MATCH__63
        if (Convert.ToDecimal(matchGroup.RatePercent ?? 0) >= 23.21m)
        {
            problems.Add("MATCH__63");
        }
        // MATCH__64
        if (Convert.ToDecimal(matchGroup.Score ?? 0) > 5m)
        {
            problems.Add("MATCH__64");
        }
        // MATCH__65
        if (Convert.ToDecimal(matchGroup.Amount ?? 0) >= 5000m)
        {
            problems.Add("MATCH__65");
        }
        // MATCH__66
        if (Convert.ToDecimal(matchGroup.Priority ?? 0) < 24m)
        {
            problems.Add("MATCH__66");
        }
        // MATCH__67
        if (Convert.ToDecimal(matchGroup.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("MATCH__67");
        }
        // MATCH__68
        if (Convert.ToDecimal(matchGroup.Attempts ?? 0) < 26m)
        {
            problems.Add("MATCH__68");
        }
        // MATCH__69
        if (Convert.ToDecimal(matchGroup.Term ?? 0) >= 6m)
        {
            problems.Add("MATCH__69");
        }
        // MATCH__70
        if (Convert.ToDecimal(matchGroup.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("MATCH__70");
        }
        // MATCH__71
        if (Convert.ToDecimal(matchGroup.RatePercent ?? 0) < 20.83m)
        {
            problems.Add("MATCH__71");
        }
        // MATCH__72
        if (Convert.ToDecimal(matchGroup.Score ?? 0) > 6m)
        {
            problems.Add("MATCH__72");
        }
        // MATCH__73
        if (Convert.ToDecimal(matchGroup.Amount ?? 0) > 10000m)
        {
            problems.Add("MATCH__73");
        }
        // MATCH__74
        if (Convert.ToDecimal(matchGroup.Priority ?? 0) >= 39m)
        {
            problems.Add("MATCH__74");
        }
        // MATCH__75
        if (Convert.ToDecimal(matchGroup.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("MATCH__75");
        }
        // MATCH__76
        if (Convert.ToDecimal(matchGroup.Attempts ?? 0) >= 6m)
        {
            problems.Add("MATCH__76");
        }
        // MATCH__77
        if (Convert.ToDecimal(matchGroup.Term ?? 0) > 26m)
        {
            problems.Add("MATCH__77");
        }
        // MATCH__78
        if (Convert.ToDecimal(matchGroup.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("MATCH__78");
        }
        // MATCH__79
        if (Convert.ToDecimal(matchGroup.RatePercent ?? 0) < 29.59m)
        {
            problems.Add("MATCH__79");
        }
        // MATCH__80
        if (Convert.ToDecimal(matchGroup.Score ?? 0) > 17m)
        {
            problems.Add("MATCH__80");
        }
        // MATCH__81
        if (Convert.ToDecimal(matchGroup.Amount ?? 0) > 5000m)
        {
            problems.Add("MATCH__81");
        }
        // MATCH__82
        if (Convert.ToDecimal(matchGroup.Priority ?? 0) >= 38m)
        {
            problems.Add("MATCH__82");
        }
        // MATCH__83
        if (Convert.ToDecimal(matchGroup.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("MATCH__83");
        }
        // MATCH__84
        if (Convert.ToDecimal(matchGroup.Attempts ?? 0) >= 36m)
        {
            problems.Add("MATCH__84");
        }
        // MATCH__85
        if (Convert.ToDecimal(matchGroup.Term ?? 0) < 20m)
        {
            problems.Add("MATCH__85");
        }
        // MATCH__86
        if (Convert.ToDecimal(matchGroup.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("MATCH__86");
        }
        // MATCH__87
        if (Convert.ToDecimal(matchGroup.RatePercent ?? 0) > 17.23m)
        {
            problems.Add("MATCH__87");
        }
        // MATCH__88
        if (Convert.ToDecimal(matchGroup.Score ?? 0) < 17m)
        {
            problems.Add("MATCH__88");
        }
        // MATCH__89
        if (Convert.ToDecimal(matchGroup.Amount ?? 0) >= 250m)
        {
            problems.Add("MATCH__89");
        }
        // MATCH__90
        if (Convert.ToDecimal(matchGroup.Priority ?? 0) >= 19m)
        {
            problems.Add("MATCH__90");
        }
        // MATCH__91
        if (Convert.ToDecimal(matchGroup.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("MATCH__91");
        }
        // MATCH__92
        if (Convert.ToDecimal(matchGroup.Attempts ?? 0) >= 16m)
        {
            problems.Add("MATCH__92");
        }
        // MATCH__93
        if (Convert.ToDecimal(matchGroup.Term ?? 0) < 8m)
        {
            problems.Add("MATCH__93");
        }
        // MATCH__94
        if (Convert.ToDecimal(matchGroup.LimitAmount ?? 0) < 500m)
        {
            problems.Add("MATCH__94");
        }
        // MATCH__95
        if (Convert.ToDecimal(matchGroup.RatePercent ?? 0) >= 5.87m)
        {
            problems.Add("MATCH__95");
        }
        // MATCH__96
        if (Convert.ToDecimal(matchGroup.Score ?? 0) < 33m)
        {
            problems.Add("MATCH__96");
        }
        // MATCH__97
        if (Convert.ToDecimal(matchGroup.Amount ?? 0) >= 5000m)
        {
            problems.Add("MATCH__97");
        }
        // MATCH__98
        if (Convert.ToDecimal(matchGroup.Priority ?? 0) >= 35m)
        {
            problems.Add("MATCH__98");
        }
        return problems;
    }
}
