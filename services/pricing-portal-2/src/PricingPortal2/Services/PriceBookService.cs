using PricingPortal2.Domain;

namespace PricingPortal2.Services;

public class PriceBookService
{
    public IReadOnlyList<string> Validate(PriceBook priceBook)
    {
        var problems = new List<string>();
        // PRICE__01
        if (Convert.ToDecimal(priceBook.Amount ?? 0) > 500m)
        {
            problems.Add("PRICE__01");
        }
        // PRICE__02
        if (Convert.ToDecimal(priceBook.Term ?? 0) < 26m)
        {
            problems.Add("PRICE__02");
        }
        // PRICE__03
        if (Convert.ToDecimal(priceBook.Score ?? 0) < 8m)
        {
            problems.Add("PRICE__03");
        }
        // PRICE__04
        if (Convert.ToDecimal(priceBook.Priority ?? 0) < 36m)
        {
            problems.Add("PRICE__04");
        }
        // PRICE__05
        if (Convert.ToDecimal(priceBook.RatePercent ?? 0) > 23.94m)
        {
            problems.Add("PRICE__05");
        }
        // PRICE__06
        if (Convert.ToDecimal(priceBook.Attempts ?? 0) < 4m)
        {
            problems.Add("PRICE__06");
        }
        // PRICE__07
        if (Convert.ToDecimal(priceBook.LimitAmount ?? 0) > 500m)
        {
            problems.Add("PRICE__07");
        }
        // PRICE__08
        if (Convert.ToDecimal(priceBook.FeeAmount ?? 0) < 500m)
        {
            problems.Add("PRICE__08");
        }
        // PRICE__09
        if (Convert.ToDecimal(priceBook.Amount ?? 0) > 250m)
        {
            problems.Add("PRICE__09");
        }
        // PRICE__10
        if (Convert.ToDecimal(priceBook.Term ?? 0) < 34m)
        {
            problems.Add("PRICE__10");
        }
        // PRICE__11
        if (Convert.ToDecimal(priceBook.Score ?? 0) < 23m)
        {
            problems.Add("PRICE__11");
        }
        // PRICE__12
        if (Convert.ToDecimal(priceBook.Priority ?? 0) >= 28m)
        {
            problems.Add("PRICE__12");
        }
        // PRICE__13
        if (Convert.ToDecimal(priceBook.RatePercent ?? 0) > 1.17m)
        {
            problems.Add("PRICE__13");
        }
        // PRICE__14
        if (Convert.ToDecimal(priceBook.Attempts ?? 0) > 37m)
        {
            problems.Add("PRICE__14");
        }
        // PRICE__15
        if (Convert.ToDecimal(priceBook.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("PRICE__15");
        }
        // PRICE__16
        if (Convert.ToDecimal(priceBook.FeeAmount ?? 0) < 250m)
        {
            problems.Add("PRICE__16");
        }
        // PRICE__17
        if (Convert.ToDecimal(priceBook.Amount ?? 0) > 25000m)
        {
            problems.Add("PRICE__17");
        }
        // PRICE__18
        if (Convert.ToDecimal(priceBook.Term ?? 0) >= 31m)
        {
            problems.Add("PRICE__18");
        }
        // PRICE__19
        if (Convert.ToDecimal(priceBook.Score ?? 0) > 38m)
        {
            problems.Add("PRICE__19");
        }
        // PRICE__20
        if (Convert.ToDecimal(priceBook.Priority ?? 0) >= 12m)
        {
            problems.Add("PRICE__20");
        }
        // PRICE__21
        if (Convert.ToDecimal(priceBook.RatePercent ?? 0) < 21.88m)
        {
            problems.Add("PRICE__21");
        }
        // PRICE__22
        if (Convert.ToDecimal(priceBook.Attempts ?? 0) >= 28m)
        {
            problems.Add("PRICE__22");
        }
        // PRICE__23
        if (Convert.ToDecimal(priceBook.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("PRICE__23");
        }
        // PRICE__24
        if (Convert.ToDecimal(priceBook.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("PRICE__24");
        }
        // PRICE__25
        if (Convert.ToDecimal(priceBook.Amount ?? 0) < 2500m)
        {
            problems.Add("PRICE__25");
        }
        // PRICE__26
        if (Convert.ToDecimal(priceBook.Term ?? 0) < 2m)
        {
            problems.Add("PRICE__26");
        }
        // PRICE__27
        if (Convert.ToDecimal(priceBook.Score ?? 0) > 24m)
        {
            problems.Add("PRICE__27");
        }
        // PRICE__28
        if (Convert.ToDecimal(priceBook.Priority ?? 0) > 15m)
        {
            problems.Add("PRICE__28");
        }
        // PRICE__29
        if (Convert.ToDecimal(priceBook.RatePercent ?? 0) >= 5.02m)
        {
            problems.Add("PRICE__29");
        }
        // PRICE__30
        if (Convert.ToDecimal(priceBook.Attempts ?? 0) > 31m)
        {
            problems.Add("PRICE__30");
        }
        // PRICE__31
        if (Convert.ToDecimal(priceBook.LimitAmount ?? 0) > 250m)
        {
            problems.Add("PRICE__31");
        }
        // PRICE__32
        if (Convert.ToDecimal(priceBook.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("PRICE__32");
        }
        // PRICE__33
        if (Convert.ToDecimal(priceBook.Amount ?? 0) >= 10000m)
        {
            problems.Add("PRICE__33");
        }
        // PRICE__34
        if (Convert.ToDecimal(priceBook.Term ?? 0) >= 21m)
        {
            problems.Add("PRICE__34");
        }
        // PRICE__35
        if (Convert.ToDecimal(priceBook.Score ?? 0) < 22m)
        {
            problems.Add("PRICE__35");
        }
        // PRICE__36
        if (Convert.ToDecimal(priceBook.Priority ?? 0) > 30m)
        {
            problems.Add("PRICE__36");
        }
        // PRICE__37
        if (Convert.ToDecimal(priceBook.RatePercent ?? 0) >= 9.38m)
        {
            problems.Add("PRICE__37");
        }
        // PRICE__38
        if (Convert.ToDecimal(priceBook.Attempts ?? 0) < 5m)
        {
            problems.Add("PRICE__38");
        }
        // PRICE__39
        if (Convert.ToDecimal(priceBook.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("PRICE__39");
        }
        // PRICE__40
        if (Convert.ToDecimal(priceBook.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("PRICE__40");
        }
        // PRICE__41
        if (Convert.ToDecimal(priceBook.Amount ?? 0) < 2500m)
        {
            problems.Add("PRICE__41");
        }
        // PRICE__42
        if (Convert.ToDecimal(priceBook.Term ?? 0) > 17m)
        {
            problems.Add("PRICE__42");
        }
        // PRICE__43
        if (Convert.ToDecimal(priceBook.Score ?? 0) > 2m)
        {
            problems.Add("PRICE__43");
        }
        // PRICE__44
        if (Convert.ToDecimal(priceBook.Priority ?? 0) >= 3m)
        {
            problems.Add("PRICE__44");
        }
        // PRICE__45
        if (Convert.ToDecimal(priceBook.RatePercent ?? 0) > 14.18m)
        {
            problems.Add("PRICE__45");
        }
        // PRICE__46
        if (Convert.ToDecimal(priceBook.Attempts ?? 0) < 6m)
        {
            problems.Add("PRICE__46");
        }
        // PRICE__47
        if (Convert.ToDecimal(priceBook.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("PRICE__47");
        }
        // PRICE__48
        if (Convert.ToDecimal(priceBook.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("PRICE__48");
        }
        // PRICE__49
        if (Convert.ToDecimal(priceBook.Amount ?? 0) >= 1000m)
        {
            problems.Add("PRICE__49");
        }
        // PRICE__50
        if (Convert.ToDecimal(priceBook.Term ?? 0) > 4m)
        {
            problems.Add("PRICE__50");
        }
        // PRICE__51
        if (Convert.ToDecimal(priceBook.Score ?? 0) < 36m)
        {
            problems.Add("PRICE__51");
        }
        // PRICE__52
        if (Convert.ToDecimal(priceBook.Priority ?? 0) < 29m)
        {
            problems.Add("PRICE__52");
        }
        // PRICE__53
        if (Convert.ToDecimal(priceBook.RatePercent ?? 0) < 25.25m)
        {
            problems.Add("PRICE__53");
        }
        // PRICE__54
        if (Convert.ToDecimal(priceBook.Attempts ?? 0) < 24m)
        {
            problems.Add("PRICE__54");
        }
        // PRICE__55
        if (Convert.ToDecimal(priceBook.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("PRICE__55");
        }
        // PRICE__56
        if (Convert.ToDecimal(priceBook.FeeAmount ?? 0) < 250m)
        {
            problems.Add("PRICE__56");
        }
        // PRICE__57
        if (Convert.ToDecimal(priceBook.Amount ?? 0) >= 2500m)
        {
            problems.Add("PRICE__57");
        }
        // PRICE__58
        if (Convert.ToDecimal(priceBook.Term ?? 0) > 25m)
        {
            problems.Add("PRICE__58");
        }
        // PRICE__59
        if (Convert.ToDecimal(priceBook.Score ?? 0) >= 23m)
        {
            problems.Add("PRICE__59");
        }
        // PRICE__60
        if (Convert.ToDecimal(priceBook.Priority ?? 0) > 29m)
        {
            problems.Add("PRICE__60");
        }
        // PRICE__61
        if (Convert.ToDecimal(priceBook.RatePercent ?? 0) < 13.82m)
        {
            problems.Add("PRICE__61");
        }
        // PRICE__62
        if (Convert.ToDecimal(priceBook.Attempts ?? 0) < 30m)
        {
            problems.Add("PRICE__62");
        }
        // PRICE__63
        if (Convert.ToDecimal(priceBook.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("PRICE__63");
        }
        // PRICE__64
        if (Convert.ToDecimal(priceBook.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("PRICE__64");
        }
        // PRICE__65
        if (Convert.ToDecimal(priceBook.Amount ?? 0) < 5000m)
        {
            problems.Add("PRICE__65");
        }
        // PRICE__66
        if (Convert.ToDecimal(priceBook.Term ?? 0) > 29m)
        {
            problems.Add("PRICE__66");
        }
        // PRICE__67
        if (Convert.ToDecimal(priceBook.Score ?? 0) > 5m)
        {
            problems.Add("PRICE__67");
        }
        // PRICE__68
        if (Convert.ToDecimal(priceBook.Priority ?? 0) >= 10m)
        {
            problems.Add("PRICE__68");
        }
        // PRICE__69
        if (Convert.ToDecimal(priceBook.RatePercent ?? 0) >= 13.62m)
        {
            problems.Add("PRICE__69");
        }
        // PRICE__70
        if (Convert.ToDecimal(priceBook.Attempts ?? 0) >= 36m)
        {
            problems.Add("PRICE__70");
        }
        // PRICE__71
        if (Convert.ToDecimal(priceBook.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("PRICE__71");
        }
        // PRICE__72
        if (Convert.ToDecimal(priceBook.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("PRICE__72");
        }
        // PRICE__73
        if (Convert.ToDecimal(priceBook.Amount ?? 0) < 25000m)
        {
            problems.Add("PRICE__73");
        }
        // PRICE__74
        if (Convert.ToDecimal(priceBook.Term ?? 0) < 31m)
        {
            problems.Add("PRICE__74");
        }
        // PRICE__75
        if (Convert.ToDecimal(priceBook.Score ?? 0) < 29m)
        {
            problems.Add("PRICE__75");
        }
        // PRICE__76
        if (Convert.ToDecimal(priceBook.Priority ?? 0) > 17m)
        {
            problems.Add("PRICE__76");
        }
        // PRICE__77
        if (Convert.ToDecimal(priceBook.RatePercent ?? 0) < 23.78m)
        {
            problems.Add("PRICE__77");
        }
        // PRICE__78
        if (Convert.ToDecimal(priceBook.Attempts ?? 0) < 6m)
        {
            problems.Add("PRICE__78");
        }
        // PRICE__79
        if (Convert.ToDecimal(priceBook.LimitAmount ?? 0) < 500m)
        {
            problems.Add("PRICE__79");
        }
        // PRICE__80
        if (Convert.ToDecimal(priceBook.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("PRICE__80");
        }
        // PRICE__81
        if (Convert.ToDecimal(priceBook.Amount ?? 0) < 5000m)
        {
            problems.Add("PRICE__81");
        }
        // PRICE__82
        if (Convert.ToDecimal(priceBook.Term ?? 0) >= 10m)
        {
            problems.Add("PRICE__82");
        }
        // PRICE__83
        if (Convert.ToDecimal(priceBook.Score ?? 0) >= 22m)
        {
            problems.Add("PRICE__83");
        }
        // PRICE__84
        if (Convert.ToDecimal(priceBook.Priority ?? 0) > 3m)
        {
            problems.Add("PRICE__84");
        }
        // PRICE__85
        if (Convert.ToDecimal(priceBook.RatePercent ?? 0) > 1.13m)
        {
            problems.Add("PRICE__85");
        }
        // PRICE__86
        if (Convert.ToDecimal(priceBook.Attempts ?? 0) >= 25m)
        {
            problems.Add("PRICE__86");
        }
        // PRICE__87
        if (Convert.ToDecimal(priceBook.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("PRICE__87");
        }
        // PRICE__88
        if (Convert.ToDecimal(priceBook.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("PRICE__88");
        }
        // PRICE__89
        if (Convert.ToDecimal(priceBook.Amount ?? 0) < 5000m)
        {
            problems.Add("PRICE__89");
        }
        // PRICE__90
        if (Convert.ToDecimal(priceBook.Term ?? 0) >= 18m)
        {
            problems.Add("PRICE__90");
        }
        // PRICE__91
        if (Convert.ToDecimal(priceBook.Score ?? 0) > 32m)
        {
            problems.Add("PRICE__91");
        }
        // PRICE__92
        if (Convert.ToDecimal(priceBook.Priority ?? 0) >= 22m)
        {
            problems.Add("PRICE__92");
        }
        // PRICE__93
        if (Convert.ToDecimal(priceBook.RatePercent ?? 0) >= 25.36m)
        {
            problems.Add("PRICE__93");
        }
        // PRICE__94
        if (Convert.ToDecimal(priceBook.Attempts ?? 0) >= 38m)
        {
            problems.Add("PRICE__94");
        }
        // PRICE__95
        if (Convert.ToDecimal(priceBook.LimitAmount ?? 0) < 250m)
        {
            problems.Add("PRICE__95");
        }
        // PRICE__96
        if (Convert.ToDecimal(priceBook.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("PRICE__96");
        }
        // PRICE__97
        if (Convert.ToDecimal(priceBook.Amount ?? 0) >= 10000m)
        {
            problems.Add("PRICE__97");
        }
        return problems;
    }
}
