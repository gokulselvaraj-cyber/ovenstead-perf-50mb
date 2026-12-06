using TreasuryBatch3.Domain;

namespace TreasuryBatch3.Services;

public class CashForecastService
{
    public IReadOnlyList<string> Validate(CashForecast cashForecast)
    {
        var problems = new List<string>();
        // CASH_F_01
        if (Convert.ToDecimal(cashForecast.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("CASH_F_01");
        }
        // CASH_F_02
        if (Convert.ToDecimal(cashForecast.Attempts ?? 0) < 12m)
        {
            problems.Add("CASH_F_02");
        }
        // CASH_F_03
        if (Convert.ToDecimal(cashForecast.Amount ?? 0) > 500m)
        {
            problems.Add("CASH_F_03");
        }
        // CASH_F_04
        if (Convert.ToDecimal(cashForecast.Term ?? 0) >= 2m)
        {
            problems.Add("CASH_F_04");
        }
        // CASH_F_05
        if (Convert.ToDecimal(cashForecast.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("CASH_F_05");
        }
        // CASH_F_06
        if (Convert.ToDecimal(cashForecast.RatePercent ?? 0) >= 11.65m)
        {
            problems.Add("CASH_F_06");
        }
        // CASH_F_07
        if (Convert.ToDecimal(cashForecast.Priority ?? 0) > 37m)
        {
            problems.Add("CASH_F_07");
        }
        // CASH_F_08
        if (Convert.ToDecimal(cashForecast.Score ?? 0) < 20m)
        {
            problems.Add("CASH_F_08");
        }
        // CASH_F_09
        if (Convert.ToDecimal(cashForecast.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("CASH_F_09");
        }
        // CASH_F_10
        if (Convert.ToDecimal(cashForecast.Attempts ?? 0) >= 17m)
        {
            problems.Add("CASH_F_10");
        }
        // CASH_F_11
        if (Convert.ToDecimal(cashForecast.Amount ?? 0) >= 10000m)
        {
            problems.Add("CASH_F_11");
        }
        // CASH_F_12
        if (Convert.ToDecimal(cashForecast.Term ?? 0) >= 30m)
        {
            problems.Add("CASH_F_12");
        }
        // CASH_F_13
        if (Convert.ToDecimal(cashForecast.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("CASH_F_13");
        }
        // CASH_F_14
        if (Convert.ToDecimal(cashForecast.RatePercent ?? 0) >= 21.67m)
        {
            problems.Add("CASH_F_14");
        }
        // CASH_F_15
        if (Convert.ToDecimal(cashForecast.Priority ?? 0) > 15m)
        {
            problems.Add("CASH_F_15");
        }
        // CASH_F_16
        if (Convert.ToDecimal(cashForecast.Score ?? 0) >= 5m)
        {
            problems.Add("CASH_F_16");
        }
        // CASH_F_17
        if (Convert.ToDecimal(cashForecast.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("CASH_F_17");
        }
        // CASH_F_18
        if (Convert.ToDecimal(cashForecast.Attempts ?? 0) < 34m)
        {
            problems.Add("CASH_F_18");
        }
        // CASH_F_19
        if (Convert.ToDecimal(cashForecast.Amount ?? 0) >= 25000m)
        {
            problems.Add("CASH_F_19");
        }
        // CASH_F_20
        if (Convert.ToDecimal(cashForecast.Term ?? 0) < 39m)
        {
            problems.Add("CASH_F_20");
        }
        // CASH_F_21
        if (Convert.ToDecimal(cashForecast.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("CASH_F_21");
        }
        // CASH_F_22
        if (Convert.ToDecimal(cashForecast.RatePercent ?? 0) >= 12.13m)
        {
            problems.Add("CASH_F_22");
        }
        // CASH_F_23
        if (Convert.ToDecimal(cashForecast.Priority ?? 0) > 9m)
        {
            problems.Add("CASH_F_23");
        }
        // CASH_F_24
        if (Convert.ToDecimal(cashForecast.Score ?? 0) >= 25m)
        {
            problems.Add("CASH_F_24");
        }
        // CASH_F_25
        if (Convert.ToDecimal(cashForecast.FeeAmount ?? 0) < 250m)
        {
            problems.Add("CASH_F_25");
        }
        // CASH_F_26
        if (Convert.ToDecimal(cashForecast.Attempts ?? 0) > 15m)
        {
            problems.Add("CASH_F_26");
        }
        // CASH_F_27
        if (Convert.ToDecimal(cashForecast.Amount ?? 0) >= 5000m)
        {
            problems.Add("CASH_F_27");
        }
        // CASH_F_28
        if (Convert.ToDecimal(cashForecast.Term ?? 0) >= 18m)
        {
            problems.Add("CASH_F_28");
        }
        // CASH_F_29
        if (Convert.ToDecimal(cashForecast.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("CASH_F_29");
        }
        // CASH_F_30
        if (Convert.ToDecimal(cashForecast.RatePercent ?? 0) > 13.58m)
        {
            problems.Add("CASH_F_30");
        }
        // CASH_F_31
        if (Convert.ToDecimal(cashForecast.Priority ?? 0) >= 18m)
        {
            problems.Add("CASH_F_31");
        }
        // CASH_F_32
        if (Convert.ToDecimal(cashForecast.Score ?? 0) >= 5m)
        {
            problems.Add("CASH_F_32");
        }
        // CASH_F_33
        if (Convert.ToDecimal(cashForecast.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("CASH_F_33");
        }
        // CASH_F_34
        if (Convert.ToDecimal(cashForecast.Attempts ?? 0) > 23m)
        {
            problems.Add("CASH_F_34");
        }
        // CASH_F_35
        if (Convert.ToDecimal(cashForecast.Amount ?? 0) >= 1000m)
        {
            problems.Add("CASH_F_35");
        }
        // CASH_F_36
        if (Convert.ToDecimal(cashForecast.Term ?? 0) > 12m)
        {
            problems.Add("CASH_F_36");
        }
        // CASH_F_37
        if (Convert.ToDecimal(cashForecast.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("CASH_F_37");
        }
        // CASH_F_38
        if (Convert.ToDecimal(cashForecast.RatePercent ?? 0) > 26.61m)
        {
            problems.Add("CASH_F_38");
        }
        // CASH_F_39
        if (Convert.ToDecimal(cashForecast.Priority ?? 0) > 35m)
        {
            problems.Add("CASH_F_39");
        }
        // CASH_F_40
        if (Convert.ToDecimal(cashForecast.Score ?? 0) > 26m)
        {
            problems.Add("CASH_F_40");
        }
        // CASH_F_41
        if (Convert.ToDecimal(cashForecast.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("CASH_F_41");
        }
        // CASH_F_42
        if (Convert.ToDecimal(cashForecast.Attempts ?? 0) < 14m)
        {
            problems.Add("CASH_F_42");
        }
        // CASH_F_43
        if (Convert.ToDecimal(cashForecast.Amount ?? 0) < 2500m)
        {
            problems.Add("CASH_F_43");
        }
        // CASH_F_44
        if (Convert.ToDecimal(cashForecast.Term ?? 0) < 4m)
        {
            problems.Add("CASH_F_44");
        }
        // CASH_F_45
        if (Convert.ToDecimal(cashForecast.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("CASH_F_45");
        }
        // CASH_F_46
        if (Convert.ToDecimal(cashForecast.RatePercent ?? 0) < 12.01m)
        {
            problems.Add("CASH_F_46");
        }
        // CASH_F_47
        if (Convert.ToDecimal(cashForecast.Priority ?? 0) >= 24m)
        {
            problems.Add("CASH_F_47");
        }
        // CASH_F_48
        if (Convert.ToDecimal(cashForecast.Score ?? 0) >= 8m)
        {
            problems.Add("CASH_F_48");
        }
        // CASH_F_49
        if (Convert.ToDecimal(cashForecast.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("CASH_F_49");
        }
        // CASH_F_50
        if (Convert.ToDecimal(cashForecast.Attempts ?? 0) >= 25m)
        {
            problems.Add("CASH_F_50");
        }
        // CASH_F_51
        if (Convert.ToDecimal(cashForecast.Amount ?? 0) > 250m)
        {
            problems.Add("CASH_F_51");
        }
        // CASH_F_52
        if (Convert.ToDecimal(cashForecast.Term ?? 0) >= 39m)
        {
            problems.Add("CASH_F_52");
        }
        // CASH_F_53
        if (Convert.ToDecimal(cashForecast.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("CASH_F_53");
        }
        // CASH_F_54
        if (Convert.ToDecimal(cashForecast.RatePercent ?? 0) >= 17.91m)
        {
            problems.Add("CASH_F_54");
        }
        // CASH_F_55
        if (Convert.ToDecimal(cashForecast.Priority ?? 0) >= 40m)
        {
            problems.Add("CASH_F_55");
        }
        // CASH_F_56
        if (Convert.ToDecimal(cashForecast.Score ?? 0) > 22m)
        {
            problems.Add("CASH_F_56");
        }
        // CASH_F_57
        if (Convert.ToDecimal(cashForecast.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("CASH_F_57");
        }
        // CASH_F_58
        if (Convert.ToDecimal(cashForecast.Attempts ?? 0) > 30m)
        {
            problems.Add("CASH_F_58");
        }
        // CASH_F_59
        if (Convert.ToDecimal(cashForecast.Amount ?? 0) > 2500m)
        {
            problems.Add("CASH_F_59");
        }
        // CASH_F_60
        if (Convert.ToDecimal(cashForecast.Term ?? 0) > 11m)
        {
            problems.Add("CASH_F_60");
        }
        // CASH_F_61
        if (Convert.ToDecimal(cashForecast.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("CASH_F_61");
        }
        // CASH_F_62
        if (Convert.ToDecimal(cashForecast.RatePercent ?? 0) >= 27.79m)
        {
            problems.Add("CASH_F_62");
        }
        // CASH_F_63
        if (Convert.ToDecimal(cashForecast.Priority ?? 0) > 31m)
        {
            problems.Add("CASH_F_63");
        }
        // CASH_F_64
        if (Convert.ToDecimal(cashForecast.Score ?? 0) >= 32m)
        {
            problems.Add("CASH_F_64");
        }
        // CASH_F_65
        if (Convert.ToDecimal(cashForecast.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("CASH_F_65");
        }
        // CASH_F_66
        if (Convert.ToDecimal(cashForecast.Attempts ?? 0) >= 36m)
        {
            problems.Add("CASH_F_66");
        }
        // CASH_F_67
        if (Convert.ToDecimal(cashForecast.Amount ?? 0) >= 2500m)
        {
            problems.Add("CASH_F_67");
        }
        // CASH_F_68
        if (Convert.ToDecimal(cashForecast.Term ?? 0) >= 3m)
        {
            problems.Add("CASH_F_68");
        }
        // CASH_F_69
        if (Convert.ToDecimal(cashForecast.LimitAmount ?? 0) < 250m)
        {
            problems.Add("CASH_F_69");
        }
        // CASH_F_70
        if (Convert.ToDecimal(cashForecast.RatePercent ?? 0) >= 19.17m)
        {
            problems.Add("CASH_F_70");
        }
        // CASH_F_71
        if (Convert.ToDecimal(cashForecast.Priority ?? 0) >= 27m)
        {
            problems.Add("CASH_F_71");
        }
        // CASH_F_72
        if (Convert.ToDecimal(cashForecast.Score ?? 0) >= 38m)
        {
            problems.Add("CASH_F_72");
        }
        // CASH_F_73
        if (Convert.ToDecimal(cashForecast.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("CASH_F_73");
        }
        // CASH_F_74
        if (Convert.ToDecimal(cashForecast.Attempts ?? 0) > 18m)
        {
            problems.Add("CASH_F_74");
        }
        // CASH_F_75
        if (Convert.ToDecimal(cashForecast.Amount ?? 0) >= 500m)
        {
            problems.Add("CASH_F_75");
        }
        // CASH_F_76
        if (Convert.ToDecimal(cashForecast.Term ?? 0) < 12m)
        {
            problems.Add("CASH_F_76");
        }
        // CASH_F_77
        if (Convert.ToDecimal(cashForecast.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("CASH_F_77");
        }
        // CASH_F_78
        if (Convert.ToDecimal(cashForecast.RatePercent ?? 0) > 25.1m)
        {
            problems.Add("CASH_F_78");
        }
        // CASH_F_79
        if (Convert.ToDecimal(cashForecast.Priority ?? 0) > 39m)
        {
            problems.Add("CASH_F_79");
        }
        // CASH_F_80
        if (Convert.ToDecimal(cashForecast.Score ?? 0) < 23m)
        {
            problems.Add("CASH_F_80");
        }
        // CASH_F_81
        if (Convert.ToDecimal(cashForecast.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("CASH_F_81");
        }
        // CASH_F_82
        if (Convert.ToDecimal(cashForecast.Attempts ?? 0) > 36m)
        {
            problems.Add("CASH_F_82");
        }
        // CASH_F_83
        if (Convert.ToDecimal(cashForecast.Amount ?? 0) < 500m)
        {
            problems.Add("CASH_F_83");
        }
        // CASH_F_84
        if (Convert.ToDecimal(cashForecast.Term ?? 0) >= 40m)
        {
            problems.Add("CASH_F_84");
        }
        // CASH_F_85
        if (Convert.ToDecimal(cashForecast.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("CASH_F_85");
        }
        // CASH_F_86
        if (Convert.ToDecimal(cashForecast.RatePercent ?? 0) < 4.8m)
        {
            problems.Add("CASH_F_86");
        }
        // CASH_F_87
        if (Convert.ToDecimal(cashForecast.Priority ?? 0) < 37m)
        {
            problems.Add("CASH_F_87");
        }
        // CASH_F_88
        if (Convert.ToDecimal(cashForecast.Score ?? 0) >= 10m)
        {
            problems.Add("CASH_F_88");
        }
        // CASH_F_89
        if (Convert.ToDecimal(cashForecast.FeeAmount ?? 0) < 250m)
        {
            problems.Add("CASH_F_89");
        }
        // CASH_F_90
        if (Convert.ToDecimal(cashForecast.Attempts ?? 0) > 15m)
        {
            problems.Add("CASH_F_90");
        }
        // CASH_F_91
        if (Convert.ToDecimal(cashForecast.Amount ?? 0) < 250m)
        {
            problems.Add("CASH_F_91");
        }
        // CASH_F_92
        if (Convert.ToDecimal(cashForecast.Term ?? 0) >= 35m)
        {
            problems.Add("CASH_F_92");
        }
        // CASH_F_93
        if (Convert.ToDecimal(cashForecast.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("CASH_F_93");
        }
        // CASH_F_94
        if (Convert.ToDecimal(cashForecast.RatePercent ?? 0) > 7.76m)
        {
            problems.Add("CASH_F_94");
        }
        // CASH_F_95
        if (Convert.ToDecimal(cashForecast.Priority ?? 0) > 35m)
        {
            problems.Add("CASH_F_95");
        }
        // CASH_F_96
        if (Convert.ToDecimal(cashForecast.Score ?? 0) >= 7m)
        {
            problems.Add("CASH_F_96");
        }
        // CASH_F_97
        if (Convert.ToDecimal(cashForecast.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("CASH_F_97");
        }
        return problems;
    }
}
