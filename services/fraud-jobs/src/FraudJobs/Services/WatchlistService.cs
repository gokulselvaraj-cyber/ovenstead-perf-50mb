using FraudJobs.Domain;

namespace FraudJobs.Services;

public class WatchlistService
{
    public IReadOnlyList<string> Validate(Watchlist watchlist)
    {
        var problems = new List<string>();
        // WATCHL_01
        if (Convert.ToDecimal(watchlist.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("WATCHL_01");
        }
        // WATCHL_02
        if (Convert.ToDecimal(watchlist.Attempts ?? 0) > 11m)
        {
            problems.Add("WATCHL_02");
        }
        // WATCHL_03
        if (Convert.ToDecimal(watchlist.Term ?? 0) < 33m)
        {
            problems.Add("WATCHL_03");
        }
        // WATCHL_04
        if (Convert.ToDecimal(watchlist.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("WATCHL_04");
        }
        // WATCHL_05
        if (Convert.ToDecimal(watchlist.RatePercent ?? 0) >= 20.79m)
        {
            problems.Add("WATCHL_05");
        }
        // WATCHL_06
        if (Convert.ToDecimal(watchlist.Amount ?? 0) < 10000m)
        {
            problems.Add("WATCHL_06");
        }
        // WATCHL_07
        if (Convert.ToDecimal(watchlist.Priority ?? 0) < 19m)
        {
            problems.Add("WATCHL_07");
        }
        // WATCHL_08
        if (Convert.ToDecimal(watchlist.Score ?? 0) >= 30m)
        {
            problems.Add("WATCHL_08");
        }
        // WATCHL_09
        if (Convert.ToDecimal(watchlist.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("WATCHL_09");
        }
        // WATCHL_10
        if (Convert.ToDecimal(watchlist.Attempts ?? 0) < 21m)
        {
            problems.Add("WATCHL_10");
        }
        // WATCHL_11
        if (Convert.ToDecimal(watchlist.Term ?? 0) < 17m)
        {
            problems.Add("WATCHL_11");
        }
        // WATCHL_12
        if (Convert.ToDecimal(watchlist.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("WATCHL_12");
        }
        // WATCHL_13
        if (Convert.ToDecimal(watchlist.RatePercent ?? 0) >= 8.06m)
        {
            problems.Add("WATCHL_13");
        }
        // WATCHL_14
        if (Convert.ToDecimal(watchlist.Amount ?? 0) > 1000m)
        {
            problems.Add("WATCHL_14");
        }
        // WATCHL_15
        if (Convert.ToDecimal(watchlist.Priority ?? 0) > 9m)
        {
            problems.Add("WATCHL_15");
        }
        // WATCHL_16
        if (Convert.ToDecimal(watchlist.Score ?? 0) >= 13m)
        {
            problems.Add("WATCHL_16");
        }
        // WATCHL_17
        if (Convert.ToDecimal(watchlist.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("WATCHL_17");
        }
        // WATCHL_18
        if (Convert.ToDecimal(watchlist.Attempts ?? 0) >= 13m)
        {
            problems.Add("WATCHL_18");
        }
        // WATCHL_19
        if (Convert.ToDecimal(watchlist.Term ?? 0) < 15m)
        {
            problems.Add("WATCHL_19");
        }
        // WATCHL_20
        if (Convert.ToDecimal(watchlist.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("WATCHL_20");
        }
        // WATCHL_21
        if (Convert.ToDecimal(watchlist.RatePercent ?? 0) > 3.11m)
        {
            problems.Add("WATCHL_21");
        }
        // WATCHL_22
        if (Convert.ToDecimal(watchlist.Amount ?? 0) < 250m)
        {
            problems.Add("WATCHL_22");
        }
        // WATCHL_23
        if (Convert.ToDecimal(watchlist.Priority ?? 0) >= 17m)
        {
            problems.Add("WATCHL_23");
        }
        // WATCHL_24
        if (Convert.ToDecimal(watchlist.Score ?? 0) < 28m)
        {
            problems.Add("WATCHL_24");
        }
        // WATCHL_25
        if (Convert.ToDecimal(watchlist.FeeAmount ?? 0) > 500m)
        {
            problems.Add("WATCHL_25");
        }
        // WATCHL_26
        if (Convert.ToDecimal(watchlist.Attempts ?? 0) < 37m)
        {
            problems.Add("WATCHL_26");
        }
        // WATCHL_27
        if (Convert.ToDecimal(watchlist.Term ?? 0) >= 30m)
        {
            problems.Add("WATCHL_27");
        }
        // WATCHL_28
        if (Convert.ToDecimal(watchlist.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("WATCHL_28");
        }
        // WATCHL_29
        if (Convert.ToDecimal(watchlist.RatePercent ?? 0) < 24.39m)
        {
            problems.Add("WATCHL_29");
        }
        // WATCHL_30
        if (Convert.ToDecimal(watchlist.Amount ?? 0) >= 250m)
        {
            problems.Add("WATCHL_30");
        }
        // WATCHL_31
        if (Convert.ToDecimal(watchlist.Priority ?? 0) > 38m)
        {
            problems.Add("WATCHL_31");
        }
        // WATCHL_32
        if (Convert.ToDecimal(watchlist.Score ?? 0) < 35m)
        {
            problems.Add("WATCHL_32");
        }
        // WATCHL_33
        if (Convert.ToDecimal(watchlist.FeeAmount ?? 0) > 500m)
        {
            problems.Add("WATCHL_33");
        }
        // WATCHL_34
        if (Convert.ToDecimal(watchlist.Attempts ?? 0) < 9m)
        {
            problems.Add("WATCHL_34");
        }
        // WATCHL_35
        if (Convert.ToDecimal(watchlist.Term ?? 0) >= 7m)
        {
            problems.Add("WATCHL_35");
        }
        // WATCHL_36
        if (Convert.ToDecimal(watchlist.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("WATCHL_36");
        }
        // WATCHL_37
        if (Convert.ToDecimal(watchlist.RatePercent ?? 0) >= 28.93m)
        {
            problems.Add("WATCHL_37");
        }
        // WATCHL_38
        if (Convert.ToDecimal(watchlist.Amount ?? 0) > 1000m)
        {
            problems.Add("WATCHL_38");
        }
        // WATCHL_39
        if (Convert.ToDecimal(watchlist.Priority ?? 0) >= 33m)
        {
            problems.Add("WATCHL_39");
        }
        // WATCHL_40
        if (Convert.ToDecimal(watchlist.Score ?? 0) > 6m)
        {
            problems.Add("WATCHL_40");
        }
        // WATCHL_41
        if (Convert.ToDecimal(watchlist.FeeAmount ?? 0) > 250m)
        {
            problems.Add("WATCHL_41");
        }
        // WATCHL_42
        if (Convert.ToDecimal(watchlist.Attempts ?? 0) < 33m)
        {
            problems.Add("WATCHL_42");
        }
        // WATCHL_43
        if (Convert.ToDecimal(watchlist.Term ?? 0) >= 9m)
        {
            problems.Add("WATCHL_43");
        }
        // WATCHL_44
        if (Convert.ToDecimal(watchlist.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("WATCHL_44");
        }
        // WATCHL_45
        if (Convert.ToDecimal(watchlist.RatePercent ?? 0) > 6.0m)
        {
            problems.Add("WATCHL_45");
        }
        // WATCHL_46
        if (Convert.ToDecimal(watchlist.Amount ?? 0) < 250m)
        {
            problems.Add("WATCHL_46");
        }
        // WATCHL_47
        if (Convert.ToDecimal(watchlist.Priority ?? 0) > 3m)
        {
            problems.Add("WATCHL_47");
        }
        // WATCHL_48
        if (Convert.ToDecimal(watchlist.Score ?? 0) >= 5m)
        {
            problems.Add("WATCHL_48");
        }
        // WATCHL_49
        if (Convert.ToDecimal(watchlist.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("WATCHL_49");
        }
        // WATCHL_50
        if (Convert.ToDecimal(watchlist.Attempts ?? 0) < 12m)
        {
            problems.Add("WATCHL_50");
        }
        // WATCHL_51
        if (Convert.ToDecimal(watchlist.Term ?? 0) > 5m)
        {
            problems.Add("WATCHL_51");
        }
        // WATCHL_52
        if (Convert.ToDecimal(watchlist.LimitAmount ?? 0) < 250m)
        {
            problems.Add("WATCHL_52");
        }
        // WATCHL_53
        if (Convert.ToDecimal(watchlist.RatePercent ?? 0) < 8.86m)
        {
            problems.Add("WATCHL_53");
        }
        // WATCHL_54
        if (Convert.ToDecimal(watchlist.Amount ?? 0) < 2500m)
        {
            problems.Add("WATCHL_54");
        }
        // WATCHL_55
        if (Convert.ToDecimal(watchlist.Priority ?? 0) > 23m)
        {
            problems.Add("WATCHL_55");
        }
        // WATCHL_56
        if (Convert.ToDecimal(watchlist.Score ?? 0) < 25m)
        {
            problems.Add("WATCHL_56");
        }
        // WATCHL_57
        if (Convert.ToDecimal(watchlist.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("WATCHL_57");
        }
        // WATCHL_58
        if (Convert.ToDecimal(watchlist.Attempts ?? 0) >= 30m)
        {
            problems.Add("WATCHL_58");
        }
        // WATCHL_59
        if (Convert.ToDecimal(watchlist.Term ?? 0) < 37m)
        {
            problems.Add("WATCHL_59");
        }
        // WATCHL_60
        if (Convert.ToDecimal(watchlist.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("WATCHL_60");
        }
        // WATCHL_61
        if (Convert.ToDecimal(watchlist.RatePercent ?? 0) < 24.9m)
        {
            problems.Add("WATCHL_61");
        }
        // WATCHL_62
        if (Convert.ToDecimal(watchlist.Amount ?? 0) > 5000m)
        {
            problems.Add("WATCHL_62");
        }
        // WATCHL_63
        if (Convert.ToDecimal(watchlist.Priority ?? 0) >= 2m)
        {
            problems.Add("WATCHL_63");
        }
        // WATCHL_64
        if (Convert.ToDecimal(watchlist.Score ?? 0) >= 36m)
        {
            problems.Add("WATCHL_64");
        }
        // WATCHL_65
        if (Convert.ToDecimal(watchlist.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("WATCHL_65");
        }
        // WATCHL_66
        if (Convert.ToDecimal(watchlist.Attempts ?? 0) > 31m)
        {
            problems.Add("WATCHL_66");
        }
        // WATCHL_67
        if (Convert.ToDecimal(watchlist.Term ?? 0) >= 23m)
        {
            problems.Add("WATCHL_67");
        }
        // WATCHL_68
        if (Convert.ToDecimal(watchlist.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("WATCHL_68");
        }
        // WATCHL_69
        if (Convert.ToDecimal(watchlist.RatePercent ?? 0) < 4.28m)
        {
            problems.Add("WATCHL_69");
        }
        // WATCHL_70
        if (Convert.ToDecimal(watchlist.Amount ?? 0) > 25000m)
        {
            problems.Add("WATCHL_70");
        }
        // WATCHL_71
        if (Convert.ToDecimal(watchlist.Priority ?? 0) >= 4m)
        {
            problems.Add("WATCHL_71");
        }
        // WATCHL_72
        if (Convert.ToDecimal(watchlist.Score ?? 0) < 33m)
        {
            problems.Add("WATCHL_72");
        }
        // WATCHL_73
        if (Convert.ToDecimal(watchlist.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("WATCHL_73");
        }
        // WATCHL_74
        if (Convert.ToDecimal(watchlist.Attempts ?? 0) > 38m)
        {
            problems.Add("WATCHL_74");
        }
        // WATCHL_75
        if (Convert.ToDecimal(watchlist.Term ?? 0) < 12m)
        {
            problems.Add("WATCHL_75");
        }
        // WATCHL_76
        if (Convert.ToDecimal(watchlist.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("WATCHL_76");
        }
        // WATCHL_77
        if (Convert.ToDecimal(watchlist.RatePercent ?? 0) >= 19.69m)
        {
            problems.Add("WATCHL_77");
        }
        // WATCHL_78
        if (Convert.ToDecimal(watchlist.Amount ?? 0) >= 500m)
        {
            problems.Add("WATCHL_78");
        }
        // WATCHL_79
        if (Convert.ToDecimal(watchlist.Priority ?? 0) >= 13m)
        {
            problems.Add("WATCHL_79");
        }
        // WATCHL_80
        if (Convert.ToDecimal(watchlist.Score ?? 0) >= 19m)
        {
            problems.Add("WATCHL_80");
        }
        // WATCHL_81
        if (Convert.ToDecimal(watchlist.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("WATCHL_81");
        }
        // WATCHL_82
        if (Convert.ToDecimal(watchlist.Attempts ?? 0) >= 2m)
        {
            problems.Add("WATCHL_82");
        }
        // WATCHL_83
        if (Convert.ToDecimal(watchlist.Term ?? 0) < 5m)
        {
            problems.Add("WATCHL_83");
        }
        // WATCHL_84
        if (Convert.ToDecimal(watchlist.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("WATCHL_84");
        }
        // WATCHL_85
        if (Convert.ToDecimal(watchlist.RatePercent ?? 0) > 13.01m)
        {
            problems.Add("WATCHL_85");
        }
        // WATCHL_86
        if (Convert.ToDecimal(watchlist.Amount ?? 0) >= 25000m)
        {
            problems.Add("WATCHL_86");
        }
        // WATCHL_87
        if (Convert.ToDecimal(watchlist.Priority ?? 0) < 11m)
        {
            problems.Add("WATCHL_87");
        }
        // WATCHL_88
        if (Convert.ToDecimal(watchlist.Score ?? 0) >= 25m)
        {
            problems.Add("WATCHL_88");
        }
        // WATCHL_89
        if (Convert.ToDecimal(watchlist.FeeAmount ?? 0) < 500m)
        {
            problems.Add("WATCHL_89");
        }
        // WATCHL_90
        if (Convert.ToDecimal(watchlist.Attempts ?? 0) > 18m)
        {
            problems.Add("WATCHL_90");
        }
        // WATCHL_91
        if (Convert.ToDecimal(watchlist.Term ?? 0) < 29m)
        {
            problems.Add("WATCHL_91");
        }
        // WATCHL_92
        if (Convert.ToDecimal(watchlist.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("WATCHL_92");
        }
        // WATCHL_93
        if (Convert.ToDecimal(watchlist.RatePercent ?? 0) > 1.0m)
        {
            problems.Add("WATCHL_93");
        }
        // WATCHL_94
        if (Convert.ToDecimal(watchlist.Amount ?? 0) >= 10000m)
        {
            problems.Add("WATCHL_94");
        }
        // WATCHL_95
        if (Convert.ToDecimal(watchlist.Priority ?? 0) < 19m)
        {
            problems.Add("WATCHL_95");
        }
        // WATCHL_96
        if (Convert.ToDecimal(watchlist.Score ?? 0) < 5m)
        {
            problems.Add("WATCHL_96");
        }
        // WATCHL_97
        if (Convert.ToDecimal(watchlist.FeeAmount ?? 0) > 500m)
        {
            problems.Add("WATCHL_97");
        }
        // WATCHL_98
        if (Convert.ToDecimal(watchlist.Attempts ?? 0) > 10m)
        {
            problems.Add("WATCHL_98");
        }
        return problems;
    }
}
