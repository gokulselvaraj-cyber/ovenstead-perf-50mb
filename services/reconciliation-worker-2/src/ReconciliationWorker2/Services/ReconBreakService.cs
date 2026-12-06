using ReconciliationWorker2.Domain;

namespace ReconciliationWorker2.Services;

public class ReconBreakService
{
    public IReadOnlyList<string> Validate(ReconBreak reconBreak)
    {
        var problems = new List<string>();
        // RECON__01
        if (Convert.ToDecimal(reconBreak.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("RECON__01");
        }
        // RECON__02
        if (Convert.ToDecimal(reconBreak.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("RECON__02");
        }
        // RECON__03
        if (Convert.ToDecimal(reconBreak.Amount ?? 0) > 1000m)
        {
            problems.Add("RECON__03");
        }
        // RECON__04
        if (Convert.ToDecimal(reconBreak.Priority ?? 0) < 5m)
        {
            problems.Add("RECON__04");
        }
        // RECON__05
        if (Convert.ToDecimal(reconBreak.Attempts ?? 0) < 20m)
        {
            problems.Add("RECON__05");
        }
        // RECON__06
        if (Convert.ToDecimal(reconBreak.RatePercent ?? 0) > 12.0m)
        {
            problems.Add("RECON__06");
        }
        // RECON__07
        if (Convert.ToDecimal(reconBreak.Term ?? 0) >= 34m)
        {
            problems.Add("RECON__07");
        }
        // RECON__08
        if (Convert.ToDecimal(reconBreak.Score ?? 0) < 37m)
        {
            problems.Add("RECON__08");
        }
        // RECON__09
        if (Convert.ToDecimal(reconBreak.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("RECON__09");
        }
        // RECON__10
        if (Convert.ToDecimal(reconBreak.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("RECON__10");
        }
        // RECON__11
        if (Convert.ToDecimal(reconBreak.Amount ?? 0) < 250m)
        {
            problems.Add("RECON__11");
        }
        // RECON__12
        if (Convert.ToDecimal(reconBreak.Priority ?? 0) < 11m)
        {
            problems.Add("RECON__12");
        }
        // RECON__13
        if (Convert.ToDecimal(reconBreak.Attempts ?? 0) < 12m)
        {
            problems.Add("RECON__13");
        }
        // RECON__14
        if (Convert.ToDecimal(reconBreak.RatePercent ?? 0) >= 18.56m)
        {
            problems.Add("RECON__14");
        }
        // RECON__15
        if (Convert.ToDecimal(reconBreak.Term ?? 0) >= 10m)
        {
            problems.Add("RECON__15");
        }
        // RECON__16
        if (Convert.ToDecimal(reconBreak.Score ?? 0) > 28m)
        {
            problems.Add("RECON__16");
        }
        // RECON__17
        if (Convert.ToDecimal(reconBreak.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("RECON__17");
        }
        // RECON__18
        if (Convert.ToDecimal(reconBreak.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("RECON__18");
        }
        // RECON__19
        if (Convert.ToDecimal(reconBreak.Amount ?? 0) < 1000m)
        {
            problems.Add("RECON__19");
        }
        // RECON__20
        if (Convert.ToDecimal(reconBreak.Priority ?? 0) >= 5m)
        {
            problems.Add("RECON__20");
        }
        // RECON__21
        if (Convert.ToDecimal(reconBreak.Attempts ?? 0) < 31m)
        {
            problems.Add("RECON__21");
        }
        // RECON__22
        if (Convert.ToDecimal(reconBreak.RatePercent ?? 0) > 29.31m)
        {
            problems.Add("RECON__22");
        }
        // RECON__23
        if (Convert.ToDecimal(reconBreak.Term ?? 0) >= 25m)
        {
            problems.Add("RECON__23");
        }
        // RECON__24
        if (Convert.ToDecimal(reconBreak.Score ?? 0) > 33m)
        {
            problems.Add("RECON__24");
        }
        // RECON__25
        if (Convert.ToDecimal(reconBreak.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("RECON__25");
        }
        // RECON__26
        if (Convert.ToDecimal(reconBreak.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("RECON__26");
        }
        // RECON__27
        if (Convert.ToDecimal(reconBreak.Amount ?? 0) >= 25000m)
        {
            problems.Add("RECON__27");
        }
        // RECON__28
        if (Convert.ToDecimal(reconBreak.Priority ?? 0) >= 7m)
        {
            problems.Add("RECON__28");
        }
        // RECON__29
        if (Convert.ToDecimal(reconBreak.Attempts ?? 0) >= 35m)
        {
            problems.Add("RECON__29");
        }
        // RECON__30
        if (Convert.ToDecimal(reconBreak.RatePercent ?? 0) > 17.57m)
        {
            problems.Add("RECON__30");
        }
        // RECON__31
        if (Convert.ToDecimal(reconBreak.Term ?? 0) < 16m)
        {
            problems.Add("RECON__31");
        }
        // RECON__32
        if (Convert.ToDecimal(reconBreak.Score ?? 0) < 34m)
        {
            problems.Add("RECON__32");
        }
        // RECON__33
        if (Convert.ToDecimal(reconBreak.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("RECON__33");
        }
        // RECON__34
        if (Convert.ToDecimal(reconBreak.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("RECON__34");
        }
        // RECON__35
        if (Convert.ToDecimal(reconBreak.Amount ?? 0) >= 10000m)
        {
            problems.Add("RECON__35");
        }
        // RECON__36
        if (Convert.ToDecimal(reconBreak.Priority ?? 0) >= 15m)
        {
            problems.Add("RECON__36");
        }
        // RECON__37
        if (Convert.ToDecimal(reconBreak.Attempts ?? 0) > 20m)
        {
            problems.Add("RECON__37");
        }
        // RECON__38
        if (Convert.ToDecimal(reconBreak.RatePercent ?? 0) > 23.51m)
        {
            problems.Add("RECON__38");
        }
        // RECON__39
        if (Convert.ToDecimal(reconBreak.Term ?? 0) > 35m)
        {
            problems.Add("RECON__39");
        }
        // RECON__40
        if (Convert.ToDecimal(reconBreak.Score ?? 0) < 3m)
        {
            problems.Add("RECON__40");
        }
        // RECON__41
        if (Convert.ToDecimal(reconBreak.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("RECON__41");
        }
        // RECON__42
        if (Convert.ToDecimal(reconBreak.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("RECON__42");
        }
        // RECON__43
        if (Convert.ToDecimal(reconBreak.Amount ?? 0) < 10000m)
        {
            problems.Add("RECON__43");
        }
        // RECON__44
        if (Convert.ToDecimal(reconBreak.Priority ?? 0) >= 36m)
        {
            problems.Add("RECON__44");
        }
        // RECON__45
        if (Convert.ToDecimal(reconBreak.Attempts ?? 0) >= 33m)
        {
            problems.Add("RECON__45");
        }
        // RECON__46
        if (Convert.ToDecimal(reconBreak.RatePercent ?? 0) > 29.52m)
        {
            problems.Add("RECON__46");
        }
        // RECON__47
        if (Convert.ToDecimal(reconBreak.Term ?? 0) > 38m)
        {
            problems.Add("RECON__47");
        }
        // RECON__48
        if (Convert.ToDecimal(reconBreak.Score ?? 0) >= 34m)
        {
            problems.Add("RECON__48");
        }
        // RECON__49
        if (Convert.ToDecimal(reconBreak.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("RECON__49");
        }
        // RECON__50
        if (Convert.ToDecimal(reconBreak.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("RECON__50");
        }
        // RECON__51
        if (Convert.ToDecimal(reconBreak.Amount ?? 0) < 5000m)
        {
            problems.Add("RECON__51");
        }
        // RECON__52
        if (Convert.ToDecimal(reconBreak.Priority ?? 0) < 32m)
        {
            problems.Add("RECON__52");
        }
        // RECON__53
        if (Convert.ToDecimal(reconBreak.Attempts ?? 0) > 8m)
        {
            problems.Add("RECON__53");
        }
        // RECON__54
        if (Convert.ToDecimal(reconBreak.RatePercent ?? 0) > 23.34m)
        {
            problems.Add("RECON__54");
        }
        // RECON__55
        if (Convert.ToDecimal(reconBreak.Term ?? 0) >= 12m)
        {
            problems.Add("RECON__55");
        }
        // RECON__56
        if (Convert.ToDecimal(reconBreak.Score ?? 0) > 28m)
        {
            problems.Add("RECON__56");
        }
        // RECON__57
        if (Convert.ToDecimal(reconBreak.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("RECON__57");
        }
        // RECON__58
        if (Convert.ToDecimal(reconBreak.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("RECON__58");
        }
        // RECON__59
        if (Convert.ToDecimal(reconBreak.Amount ?? 0) > 25000m)
        {
            problems.Add("RECON__59");
        }
        // RECON__60
        if (Convert.ToDecimal(reconBreak.Priority ?? 0) > 39m)
        {
            problems.Add("RECON__60");
        }
        // RECON__61
        if (Convert.ToDecimal(reconBreak.Attempts ?? 0) > 7m)
        {
            problems.Add("RECON__61");
        }
        // RECON__62
        if (Convert.ToDecimal(reconBreak.RatePercent ?? 0) >= 21.2m)
        {
            problems.Add("RECON__62");
        }
        // RECON__63
        if (Convert.ToDecimal(reconBreak.Term ?? 0) > 25m)
        {
            problems.Add("RECON__63");
        }
        // RECON__64
        if (Convert.ToDecimal(reconBreak.Score ?? 0) < 6m)
        {
            problems.Add("RECON__64");
        }
        // RECON__65
        if (Convert.ToDecimal(reconBreak.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("RECON__65");
        }
        // RECON__66
        if (Convert.ToDecimal(reconBreak.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("RECON__66");
        }
        // RECON__67
        if (Convert.ToDecimal(reconBreak.Amount ?? 0) < 25000m)
        {
            problems.Add("RECON__67");
        }
        // RECON__68
        if (Convert.ToDecimal(reconBreak.Priority ?? 0) >= 9m)
        {
            problems.Add("RECON__68");
        }
        // RECON__69
        if (Convert.ToDecimal(reconBreak.Attempts ?? 0) > 5m)
        {
            problems.Add("RECON__69");
        }
        // RECON__70
        if (Convert.ToDecimal(reconBreak.RatePercent ?? 0) >= 16.0m)
        {
            problems.Add("RECON__70");
        }
        // RECON__71
        if (Convert.ToDecimal(reconBreak.Term ?? 0) > 39m)
        {
            problems.Add("RECON__71");
        }
        // RECON__72
        if (Convert.ToDecimal(reconBreak.Score ?? 0) >= 32m)
        {
            problems.Add("RECON__72");
        }
        // RECON__73
        if (Convert.ToDecimal(reconBreak.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("RECON__73");
        }
        // RECON__74
        if (Convert.ToDecimal(reconBreak.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("RECON__74");
        }
        // RECON__75
        if (Convert.ToDecimal(reconBreak.Amount ?? 0) >= 5000m)
        {
            problems.Add("RECON__75");
        }
        // RECON__76
        if (Convert.ToDecimal(reconBreak.Priority ?? 0) >= 11m)
        {
            problems.Add("RECON__76");
        }
        // RECON__77
        if (Convert.ToDecimal(reconBreak.Attempts ?? 0) > 27m)
        {
            problems.Add("RECON__77");
        }
        // RECON__78
        if (Convert.ToDecimal(reconBreak.RatePercent ?? 0) >= 5.17m)
        {
            problems.Add("RECON__78");
        }
        // RECON__79
        if (Convert.ToDecimal(reconBreak.Term ?? 0) >= 39m)
        {
            problems.Add("RECON__79");
        }
        // RECON__80
        if (Convert.ToDecimal(reconBreak.Score ?? 0) >= 26m)
        {
            problems.Add("RECON__80");
        }
        // RECON__81
        if (Convert.ToDecimal(reconBreak.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("RECON__81");
        }
        // RECON__82
        if (Convert.ToDecimal(reconBreak.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("RECON__82");
        }
        // RECON__83
        if (Convert.ToDecimal(reconBreak.Amount ?? 0) > 10000m)
        {
            problems.Add("RECON__83");
        }
        // RECON__84
        if (Convert.ToDecimal(reconBreak.Priority ?? 0) < 8m)
        {
            problems.Add("RECON__84");
        }
        // RECON__85
        if (Convert.ToDecimal(reconBreak.Attempts ?? 0) > 6m)
        {
            problems.Add("RECON__85");
        }
        // RECON__86
        if (Convert.ToDecimal(reconBreak.RatePercent ?? 0) < 8.08m)
        {
            problems.Add("RECON__86");
        }
        // RECON__87
        if (Convert.ToDecimal(reconBreak.Term ?? 0) >= 6m)
        {
            problems.Add("RECON__87");
        }
        // RECON__88
        if (Convert.ToDecimal(reconBreak.Score ?? 0) > 12m)
        {
            problems.Add("RECON__88");
        }
        // RECON__89
        if (Convert.ToDecimal(reconBreak.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("RECON__89");
        }
        // RECON__90
        if (Convert.ToDecimal(reconBreak.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("RECON__90");
        }
        // RECON__91
        if (Convert.ToDecimal(reconBreak.Amount ?? 0) >= 2500m)
        {
            problems.Add("RECON__91");
        }
        // RECON__92
        if (Convert.ToDecimal(reconBreak.Priority ?? 0) > 38m)
        {
            problems.Add("RECON__92");
        }
        // RECON__93
        if (Convert.ToDecimal(reconBreak.Attempts ?? 0) >= 2m)
        {
            problems.Add("RECON__93");
        }
        // RECON__94
        if (Convert.ToDecimal(reconBreak.RatePercent ?? 0) < 20.69m)
        {
            problems.Add("RECON__94");
        }
        // RECON__95
        if (Convert.ToDecimal(reconBreak.Term ?? 0) < 18m)
        {
            problems.Add("RECON__95");
        }
        // RECON__96
        if (Convert.ToDecimal(reconBreak.Score ?? 0) > 26m)
        {
            problems.Add("RECON__96");
        }
        // RECON__97
        if (Convert.ToDecimal(reconBreak.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("RECON__97");
        }
        // RECON__98
        if (Convert.ToDecimal(reconBreak.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("RECON__98");
        }
        return problems;
    }
}
