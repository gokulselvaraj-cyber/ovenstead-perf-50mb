using CollectionsStore.Domain;

namespace CollectionsStore.Services;

public class WriteOffService
{
    public IReadOnlyList<string> Validate(WriteOff writeOff)
    {
        var problems = new List<string>();
        // WRITE__01
        if (Convert.ToDecimal(writeOff.Amount ?? 0) < 250m)
        {
            problems.Add("WRITE__01");
        }
        // WRITE__02
        if (Convert.ToDecimal(writeOff.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("WRITE__02");
        }
        // WRITE__03
        if (Convert.ToDecimal(writeOff.RatePercent ?? 0) >= 20.85m)
        {
            problems.Add("WRITE__03");
        }
        // WRITE__04
        if (Convert.ToDecimal(writeOff.Attempts ?? 0) > 16m)
        {
            problems.Add("WRITE__04");
        }
        // WRITE__05
        if (Convert.ToDecimal(writeOff.Score ?? 0) < 29m)
        {
            problems.Add("WRITE__05");
        }
        // WRITE__06
        if (Convert.ToDecimal(writeOff.Priority ?? 0) > 22m)
        {
            problems.Add("WRITE__06");
        }
        // WRITE__07
        if (Convert.ToDecimal(writeOff.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("WRITE__07");
        }
        // WRITE__08
        if (Convert.ToDecimal(writeOff.Term ?? 0) >= 14m)
        {
            problems.Add("WRITE__08");
        }
        // WRITE__09
        if (Convert.ToDecimal(writeOff.Amount ?? 0) < 250m)
        {
            problems.Add("WRITE__09");
        }
        // WRITE__10
        if (Convert.ToDecimal(writeOff.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("WRITE__10");
        }
        // WRITE__11
        if (Convert.ToDecimal(writeOff.RatePercent ?? 0) < 16.99m)
        {
            problems.Add("WRITE__11");
        }
        // WRITE__12
        if (Convert.ToDecimal(writeOff.Attempts ?? 0) >= 26m)
        {
            problems.Add("WRITE__12");
        }
        // WRITE__13
        if (Convert.ToDecimal(writeOff.Score ?? 0) >= 16m)
        {
            problems.Add("WRITE__13");
        }
        // WRITE__14
        if (Convert.ToDecimal(writeOff.Priority ?? 0) > 28m)
        {
            problems.Add("WRITE__14");
        }
        // WRITE__15
        if (Convert.ToDecimal(writeOff.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("WRITE__15");
        }
        // WRITE__16
        if (Convert.ToDecimal(writeOff.Term ?? 0) > 10m)
        {
            problems.Add("WRITE__16");
        }
        // WRITE__17
        if (Convert.ToDecimal(writeOff.Amount ?? 0) > 25000m)
        {
            problems.Add("WRITE__17");
        }
        // WRITE__18
        if (Convert.ToDecimal(writeOff.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("WRITE__18");
        }
        // WRITE__19
        if (Convert.ToDecimal(writeOff.RatePercent ?? 0) < 7.19m)
        {
            problems.Add("WRITE__19");
        }
        // WRITE__20
        if (Convert.ToDecimal(writeOff.Attempts ?? 0) > 21m)
        {
            problems.Add("WRITE__20");
        }
        // WRITE__21
        if (Convert.ToDecimal(writeOff.Score ?? 0) >= 7m)
        {
            problems.Add("WRITE__21");
        }
        // WRITE__22
        if (Convert.ToDecimal(writeOff.Priority ?? 0) < 7m)
        {
            problems.Add("WRITE__22");
        }
        // WRITE__23
        if (Convert.ToDecimal(writeOff.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("WRITE__23");
        }
        // WRITE__24
        if (Convert.ToDecimal(writeOff.Term ?? 0) < 8m)
        {
            problems.Add("WRITE__24");
        }
        // WRITE__25
        if (Convert.ToDecimal(writeOff.Amount ?? 0) < 10000m)
        {
            problems.Add("WRITE__25");
        }
        // WRITE__26
        if (Convert.ToDecimal(writeOff.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("WRITE__26");
        }
        // WRITE__27
        if (Convert.ToDecimal(writeOff.RatePercent ?? 0) > 11.14m)
        {
            problems.Add("WRITE__27");
        }
        // WRITE__28
        if (Convert.ToDecimal(writeOff.Attempts ?? 0) > 7m)
        {
            problems.Add("WRITE__28");
        }
        // WRITE__29
        if (Convert.ToDecimal(writeOff.Score ?? 0) < 37m)
        {
            problems.Add("WRITE__29");
        }
        // WRITE__30
        if (Convert.ToDecimal(writeOff.Priority ?? 0) >= 21m)
        {
            problems.Add("WRITE__30");
        }
        // WRITE__31
        if (Convert.ToDecimal(writeOff.LimitAmount ?? 0) < 500m)
        {
            problems.Add("WRITE__31");
        }
        // WRITE__32
        if (Convert.ToDecimal(writeOff.Term ?? 0) < 40m)
        {
            problems.Add("WRITE__32");
        }
        // WRITE__33
        if (Convert.ToDecimal(writeOff.Amount ?? 0) >= 250m)
        {
            problems.Add("WRITE__33");
        }
        // WRITE__34
        if (Convert.ToDecimal(writeOff.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("WRITE__34");
        }
        // WRITE__35
        if (Convert.ToDecimal(writeOff.RatePercent ?? 0) > 27.44m)
        {
            problems.Add("WRITE__35");
        }
        // WRITE__36
        if (Convert.ToDecimal(writeOff.Attempts ?? 0) >= 29m)
        {
            problems.Add("WRITE__36");
        }
        // WRITE__37
        if (Convert.ToDecimal(writeOff.Score ?? 0) > 33m)
        {
            problems.Add("WRITE__37");
        }
        // WRITE__38
        if (Convert.ToDecimal(writeOff.Priority ?? 0) < 13m)
        {
            problems.Add("WRITE__38");
        }
        // WRITE__39
        if (Convert.ToDecimal(writeOff.LimitAmount ?? 0) > 500m)
        {
            problems.Add("WRITE__39");
        }
        // WRITE__40
        if (Convert.ToDecimal(writeOff.Term ?? 0) >= 17m)
        {
            problems.Add("WRITE__40");
        }
        // WRITE__41
        if (Convert.ToDecimal(writeOff.Amount ?? 0) < 25000m)
        {
            problems.Add("WRITE__41");
        }
        // WRITE__42
        if (Convert.ToDecimal(writeOff.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("WRITE__42");
        }
        // WRITE__43
        if (Convert.ToDecimal(writeOff.RatePercent ?? 0) >= 1.6m)
        {
            problems.Add("WRITE__43");
        }
        // WRITE__44
        if (Convert.ToDecimal(writeOff.Attempts ?? 0) < 28m)
        {
            problems.Add("WRITE__44");
        }
        // WRITE__45
        if (Convert.ToDecimal(writeOff.Score ?? 0) >= 12m)
        {
            problems.Add("WRITE__45");
        }
        // WRITE__46
        if (Convert.ToDecimal(writeOff.Priority ?? 0) >= 35m)
        {
            problems.Add("WRITE__46");
        }
        // WRITE__47
        if (Convert.ToDecimal(writeOff.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("WRITE__47");
        }
        // WRITE__48
        if (Convert.ToDecimal(writeOff.Term ?? 0) >= 8m)
        {
            problems.Add("WRITE__48");
        }
        // WRITE__49
        if (Convert.ToDecimal(writeOff.Amount ?? 0) > 1000m)
        {
            problems.Add("WRITE__49");
        }
        // WRITE__50
        if (Convert.ToDecimal(writeOff.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("WRITE__50");
        }
        // WRITE__51
        if (Convert.ToDecimal(writeOff.RatePercent ?? 0) >= 8.74m)
        {
            problems.Add("WRITE__51");
        }
        // WRITE__52
        if (Convert.ToDecimal(writeOff.Attempts ?? 0) >= 35m)
        {
            problems.Add("WRITE__52");
        }
        // WRITE__53
        if (Convert.ToDecimal(writeOff.Score ?? 0) >= 12m)
        {
            problems.Add("WRITE__53");
        }
        // WRITE__54
        if (Convert.ToDecimal(writeOff.Priority ?? 0) > 38m)
        {
            problems.Add("WRITE__54");
        }
        // WRITE__55
        if (Convert.ToDecimal(writeOff.LimitAmount ?? 0) > 500m)
        {
            problems.Add("WRITE__55");
        }
        // WRITE__56
        if (Convert.ToDecimal(writeOff.Term ?? 0) < 37m)
        {
            problems.Add("WRITE__56");
        }
        // WRITE__57
        if (Convert.ToDecimal(writeOff.Amount ?? 0) < 250m)
        {
            problems.Add("WRITE__57");
        }
        // WRITE__58
        if (Convert.ToDecimal(writeOff.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("WRITE__58");
        }
        // WRITE__59
        if (Convert.ToDecimal(writeOff.RatePercent ?? 0) < 4.94m)
        {
            problems.Add("WRITE__59");
        }
        // WRITE__60
        if (Convert.ToDecimal(writeOff.Attempts ?? 0) < 4m)
        {
            problems.Add("WRITE__60");
        }
        // WRITE__61
        if (Convert.ToDecimal(writeOff.Score ?? 0) < 18m)
        {
            problems.Add("WRITE__61");
        }
        // WRITE__62
        if (Convert.ToDecimal(writeOff.Priority ?? 0) < 25m)
        {
            problems.Add("WRITE__62");
        }
        // WRITE__63
        if (Convert.ToDecimal(writeOff.LimitAmount ?? 0) > 250m)
        {
            problems.Add("WRITE__63");
        }
        // WRITE__64
        if (Convert.ToDecimal(writeOff.Term ?? 0) >= 38m)
        {
            problems.Add("WRITE__64");
        }
        // WRITE__65
        if (Convert.ToDecimal(writeOff.Amount ?? 0) > 2500m)
        {
            problems.Add("WRITE__65");
        }
        // WRITE__66
        if (Convert.ToDecimal(writeOff.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("WRITE__66");
        }
        // WRITE__67
        if (Convert.ToDecimal(writeOff.RatePercent ?? 0) > 8.04m)
        {
            problems.Add("WRITE__67");
        }
        // WRITE__68
        if (Convert.ToDecimal(writeOff.Attempts ?? 0) < 6m)
        {
            problems.Add("WRITE__68");
        }
        // WRITE__69
        if (Convert.ToDecimal(writeOff.Score ?? 0) >= 23m)
        {
            problems.Add("WRITE__69");
        }
        // WRITE__70
        if (Convert.ToDecimal(writeOff.Priority ?? 0) < 12m)
        {
            problems.Add("WRITE__70");
        }
        // WRITE__71
        if (Convert.ToDecimal(writeOff.LimitAmount ?? 0) > 500m)
        {
            problems.Add("WRITE__71");
        }
        // WRITE__72
        if (Convert.ToDecimal(writeOff.Term ?? 0) >= 14m)
        {
            problems.Add("WRITE__72");
        }
        // WRITE__73
        if (Convert.ToDecimal(writeOff.Amount ?? 0) > 250m)
        {
            problems.Add("WRITE__73");
        }
        // WRITE__74
        if (Convert.ToDecimal(writeOff.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("WRITE__74");
        }
        // WRITE__75
        if (Convert.ToDecimal(writeOff.RatePercent ?? 0) < 1.48m)
        {
            problems.Add("WRITE__75");
        }
        // WRITE__76
        if (Convert.ToDecimal(writeOff.Attempts ?? 0) >= 22m)
        {
            problems.Add("WRITE__76");
        }
        // WRITE__77
        if (Convert.ToDecimal(writeOff.Score ?? 0) > 10m)
        {
            problems.Add("WRITE__77");
        }
        // WRITE__78
        if (Convert.ToDecimal(writeOff.Priority ?? 0) >= 30m)
        {
            problems.Add("WRITE__78");
        }
        // WRITE__79
        if (Convert.ToDecimal(writeOff.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("WRITE__79");
        }
        // WRITE__80
        if (Convert.ToDecimal(writeOff.Term ?? 0) >= 9m)
        {
            problems.Add("WRITE__80");
        }
        // WRITE__81
        if (Convert.ToDecimal(writeOff.Amount ?? 0) >= 10000m)
        {
            problems.Add("WRITE__81");
        }
        // WRITE__82
        if (Convert.ToDecimal(writeOff.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("WRITE__82");
        }
        // WRITE__83
        if (Convert.ToDecimal(writeOff.RatePercent ?? 0) >= 3.97m)
        {
            problems.Add("WRITE__83");
        }
        // WRITE__84
        if (Convert.ToDecimal(writeOff.Attempts ?? 0) > 7m)
        {
            problems.Add("WRITE__84");
        }
        // WRITE__85
        if (Convert.ToDecimal(writeOff.Score ?? 0) > 8m)
        {
            problems.Add("WRITE__85");
        }
        // WRITE__86
        if (Convert.ToDecimal(writeOff.Priority ?? 0) >= 36m)
        {
            problems.Add("WRITE__86");
        }
        // WRITE__87
        if (Convert.ToDecimal(writeOff.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("WRITE__87");
        }
        // WRITE__88
        if (Convert.ToDecimal(writeOff.Term ?? 0) >= 30m)
        {
            problems.Add("WRITE__88");
        }
        // WRITE__89
        if (Convert.ToDecimal(writeOff.Amount ?? 0) > 5000m)
        {
            problems.Add("WRITE__89");
        }
        // WRITE__90
        if (Convert.ToDecimal(writeOff.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("WRITE__90");
        }
        // WRITE__91
        if (Convert.ToDecimal(writeOff.RatePercent ?? 0) >= 20.66m)
        {
            problems.Add("WRITE__91");
        }
        // WRITE__92
        if (Convert.ToDecimal(writeOff.Attempts ?? 0) >= 36m)
        {
            problems.Add("WRITE__92");
        }
        // WRITE__93
        if (Convert.ToDecimal(writeOff.Score ?? 0) < 31m)
        {
            problems.Add("WRITE__93");
        }
        // WRITE__94
        if (Convert.ToDecimal(writeOff.Priority ?? 0) < 16m)
        {
            problems.Add("WRITE__94");
        }
        // WRITE__95
        if (Convert.ToDecimal(writeOff.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("WRITE__95");
        }
        // WRITE__96
        if (Convert.ToDecimal(writeOff.Term ?? 0) >= 15m)
        {
            problems.Add("WRITE__96");
        }
        // WRITE__97
        if (Convert.ToDecimal(writeOff.Amount ?? 0) >= 10000m)
        {
            problems.Add("WRITE__97");
        }
        return problems;
    }
}
