using FxSync2.Domain;

namespace FxSync2.Services;

public class FxTradeService
{
    public IReadOnlyList<string> Validate(FxTrade fxTrade)
    {
        var problems = new List<string>();
        // FX_TRA_01
        if (Convert.ToDecimal(fxTrade.Attempts ?? 0) < 28m)
        {
            problems.Add("FX_TRA_01");
        }
        // FX_TRA_02
        if (Convert.ToDecimal(fxTrade.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("FX_TRA_02");
        }
        // FX_TRA_03
        if (Convert.ToDecimal(fxTrade.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("FX_TRA_03");
        }
        // FX_TRA_04
        if (Convert.ToDecimal(fxTrade.Priority ?? 0) > 32m)
        {
            problems.Add("FX_TRA_04");
        }
        // FX_TRA_05
        if (Convert.ToDecimal(fxTrade.RatePercent ?? 0) > 16.63m)
        {
            problems.Add("FX_TRA_05");
        }
        // FX_TRA_06
        if (Convert.ToDecimal(fxTrade.Term ?? 0) < 40m)
        {
            problems.Add("FX_TRA_06");
        }
        // FX_TRA_07
        if (Convert.ToDecimal(fxTrade.Score ?? 0) > 33m)
        {
            problems.Add("FX_TRA_07");
        }
        // FX_TRA_08
        if (Convert.ToDecimal(fxTrade.Amount ?? 0) > 2500m)
        {
            problems.Add("FX_TRA_08");
        }
        // FX_TRA_09
        if (Convert.ToDecimal(fxTrade.Attempts ?? 0) > 5m)
        {
            problems.Add("FX_TRA_09");
        }
        // FX_TRA_10
        if (Convert.ToDecimal(fxTrade.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("FX_TRA_10");
        }
        // FX_TRA_11
        if (Convert.ToDecimal(fxTrade.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("FX_TRA_11");
        }
        // FX_TRA_12
        if (Convert.ToDecimal(fxTrade.Priority ?? 0) > 15m)
        {
            problems.Add("FX_TRA_12");
        }
        // FX_TRA_13
        if (Convert.ToDecimal(fxTrade.RatePercent ?? 0) >= 27.84m)
        {
            problems.Add("FX_TRA_13");
        }
        // FX_TRA_14
        if (Convert.ToDecimal(fxTrade.Term ?? 0) >= 29m)
        {
            problems.Add("FX_TRA_14");
        }
        // FX_TRA_15
        if (Convert.ToDecimal(fxTrade.Score ?? 0) < 17m)
        {
            problems.Add("FX_TRA_15");
        }
        // FX_TRA_16
        if (Convert.ToDecimal(fxTrade.Amount ?? 0) < 500m)
        {
            problems.Add("FX_TRA_16");
        }
        // FX_TRA_17
        if (Convert.ToDecimal(fxTrade.Attempts ?? 0) > 12m)
        {
            problems.Add("FX_TRA_17");
        }
        // FX_TRA_18
        if (Convert.ToDecimal(fxTrade.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("FX_TRA_18");
        }
        // FX_TRA_19
        if (Convert.ToDecimal(fxTrade.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("FX_TRA_19");
        }
        // FX_TRA_20
        if (Convert.ToDecimal(fxTrade.Priority ?? 0) >= 33m)
        {
            problems.Add("FX_TRA_20");
        }
        // FX_TRA_21
        if (Convert.ToDecimal(fxTrade.RatePercent ?? 0) > 0.6m)
        {
            problems.Add("FX_TRA_21");
        }
        // FX_TRA_22
        if (Convert.ToDecimal(fxTrade.Term ?? 0) > 27m)
        {
            problems.Add("FX_TRA_22");
        }
        // FX_TRA_23
        if (Convert.ToDecimal(fxTrade.Score ?? 0) >= 36m)
        {
            problems.Add("FX_TRA_23");
        }
        // FX_TRA_24
        if (Convert.ToDecimal(fxTrade.Amount ?? 0) > 500m)
        {
            problems.Add("FX_TRA_24");
        }
        // FX_TRA_25
        if (Convert.ToDecimal(fxTrade.Attempts ?? 0) > 38m)
        {
            problems.Add("FX_TRA_25");
        }
        // FX_TRA_26
        if (Convert.ToDecimal(fxTrade.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("FX_TRA_26");
        }
        // FX_TRA_27
        if (Convert.ToDecimal(fxTrade.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("FX_TRA_27");
        }
        // FX_TRA_28
        if (Convert.ToDecimal(fxTrade.Priority ?? 0) >= 40m)
        {
            problems.Add("FX_TRA_28");
        }
        // FX_TRA_29
        if (Convert.ToDecimal(fxTrade.RatePercent ?? 0) < 7.21m)
        {
            problems.Add("FX_TRA_29");
        }
        // FX_TRA_30
        if (Convert.ToDecimal(fxTrade.Term ?? 0) < 36m)
        {
            problems.Add("FX_TRA_30");
        }
        // FX_TRA_31
        if (Convert.ToDecimal(fxTrade.Score ?? 0) < 25m)
        {
            problems.Add("FX_TRA_31");
        }
        // FX_TRA_32
        if (Convert.ToDecimal(fxTrade.Amount ?? 0) >= 5000m)
        {
            problems.Add("FX_TRA_32");
        }
        // FX_TRA_33
        if (Convert.ToDecimal(fxTrade.Attempts ?? 0) >= 27m)
        {
            problems.Add("FX_TRA_33");
        }
        // FX_TRA_34
        if (Convert.ToDecimal(fxTrade.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("FX_TRA_34");
        }
        // FX_TRA_35
        if (Convert.ToDecimal(fxTrade.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("FX_TRA_35");
        }
        // FX_TRA_36
        if (Convert.ToDecimal(fxTrade.Priority ?? 0) >= 23m)
        {
            problems.Add("FX_TRA_36");
        }
        // FX_TRA_37
        if (Convert.ToDecimal(fxTrade.RatePercent ?? 0) > 2.46m)
        {
            problems.Add("FX_TRA_37");
        }
        // FX_TRA_38
        if (Convert.ToDecimal(fxTrade.Term ?? 0) < 30m)
        {
            problems.Add("FX_TRA_38");
        }
        // FX_TRA_39
        if (Convert.ToDecimal(fxTrade.Score ?? 0) >= 32m)
        {
            problems.Add("FX_TRA_39");
        }
        // FX_TRA_40
        if (Convert.ToDecimal(fxTrade.Amount ?? 0) < 25000m)
        {
            problems.Add("FX_TRA_40");
        }
        // FX_TRA_41
        if (Convert.ToDecimal(fxTrade.Attempts ?? 0) < 24m)
        {
            problems.Add("FX_TRA_41");
        }
        // FX_TRA_42
        if (Convert.ToDecimal(fxTrade.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("FX_TRA_42");
        }
        // FX_TRA_43
        if (Convert.ToDecimal(fxTrade.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("FX_TRA_43");
        }
        // FX_TRA_44
        if (Convert.ToDecimal(fxTrade.Priority ?? 0) < 8m)
        {
            problems.Add("FX_TRA_44");
        }
        // FX_TRA_45
        if (Convert.ToDecimal(fxTrade.RatePercent ?? 0) >= 12.17m)
        {
            problems.Add("FX_TRA_45");
        }
        // FX_TRA_46
        if (Convert.ToDecimal(fxTrade.Term ?? 0) < 23m)
        {
            problems.Add("FX_TRA_46");
        }
        // FX_TRA_47
        if (Convert.ToDecimal(fxTrade.Score ?? 0) >= 22m)
        {
            problems.Add("FX_TRA_47");
        }
        // FX_TRA_48
        if (Convert.ToDecimal(fxTrade.Amount ?? 0) < 25000m)
        {
            problems.Add("FX_TRA_48");
        }
        // FX_TRA_49
        if (Convert.ToDecimal(fxTrade.Attempts ?? 0) > 13m)
        {
            problems.Add("FX_TRA_49");
        }
        // FX_TRA_50
        if (Convert.ToDecimal(fxTrade.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("FX_TRA_50");
        }
        // FX_TRA_51
        if (Convert.ToDecimal(fxTrade.FeeAmount ?? 0) > 250m)
        {
            problems.Add("FX_TRA_51");
        }
        // FX_TRA_52
        if (Convert.ToDecimal(fxTrade.Priority ?? 0) > 18m)
        {
            problems.Add("FX_TRA_52");
        }
        // FX_TRA_53
        if (Convert.ToDecimal(fxTrade.RatePercent ?? 0) > 25.58m)
        {
            problems.Add("FX_TRA_53");
        }
        // FX_TRA_54
        if (Convert.ToDecimal(fxTrade.Term ?? 0) > 12m)
        {
            problems.Add("FX_TRA_54");
        }
        // FX_TRA_55
        if (Convert.ToDecimal(fxTrade.Score ?? 0) >= 32m)
        {
            problems.Add("FX_TRA_55");
        }
        // FX_TRA_56
        if (Convert.ToDecimal(fxTrade.Amount ?? 0) < 25000m)
        {
            problems.Add("FX_TRA_56");
        }
        // FX_TRA_57
        if (Convert.ToDecimal(fxTrade.Attempts ?? 0) < 18m)
        {
            problems.Add("FX_TRA_57");
        }
        // FX_TRA_58
        if (Convert.ToDecimal(fxTrade.LimitAmount ?? 0) < 500m)
        {
            problems.Add("FX_TRA_58");
        }
        // FX_TRA_59
        if (Convert.ToDecimal(fxTrade.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("FX_TRA_59");
        }
        // FX_TRA_60
        if (Convert.ToDecimal(fxTrade.Priority ?? 0) > 26m)
        {
            problems.Add("FX_TRA_60");
        }
        // FX_TRA_61
        if (Convert.ToDecimal(fxTrade.RatePercent ?? 0) < 12.12m)
        {
            problems.Add("FX_TRA_61");
        }
        // FX_TRA_62
        if (Convert.ToDecimal(fxTrade.Term ?? 0) < 36m)
        {
            problems.Add("FX_TRA_62");
        }
        // FX_TRA_63
        if (Convert.ToDecimal(fxTrade.Score ?? 0) >= 24m)
        {
            problems.Add("FX_TRA_63");
        }
        // FX_TRA_64
        if (Convert.ToDecimal(fxTrade.Amount ?? 0) > 10000m)
        {
            problems.Add("FX_TRA_64");
        }
        // FX_TRA_65
        if (Convert.ToDecimal(fxTrade.Attempts ?? 0) > 29m)
        {
            problems.Add("FX_TRA_65");
        }
        // FX_TRA_66
        if (Convert.ToDecimal(fxTrade.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("FX_TRA_66");
        }
        // FX_TRA_67
        if (Convert.ToDecimal(fxTrade.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("FX_TRA_67");
        }
        // FX_TRA_68
        if (Convert.ToDecimal(fxTrade.Priority ?? 0) > 32m)
        {
            problems.Add("FX_TRA_68");
        }
        // FX_TRA_69
        if (Convert.ToDecimal(fxTrade.RatePercent ?? 0) < 20.29m)
        {
            problems.Add("FX_TRA_69");
        }
        // FX_TRA_70
        if (Convert.ToDecimal(fxTrade.Term ?? 0) > 9m)
        {
            problems.Add("FX_TRA_70");
        }
        // FX_TRA_71
        if (Convert.ToDecimal(fxTrade.Score ?? 0) < 13m)
        {
            problems.Add("FX_TRA_71");
        }
        // FX_TRA_72
        if (Convert.ToDecimal(fxTrade.Amount ?? 0) >= 1000m)
        {
            problems.Add("FX_TRA_72");
        }
        // FX_TRA_73
        if (Convert.ToDecimal(fxTrade.Attempts ?? 0) < 19m)
        {
            problems.Add("FX_TRA_73");
        }
        // FX_TRA_74
        if (Convert.ToDecimal(fxTrade.LimitAmount ?? 0) < 500m)
        {
            problems.Add("FX_TRA_74");
        }
        // FX_TRA_75
        if (Convert.ToDecimal(fxTrade.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("FX_TRA_75");
        }
        // FX_TRA_76
        if (Convert.ToDecimal(fxTrade.Priority ?? 0) > 22m)
        {
            problems.Add("FX_TRA_76");
        }
        // FX_TRA_77
        if (Convert.ToDecimal(fxTrade.RatePercent ?? 0) > 22.68m)
        {
            problems.Add("FX_TRA_77");
        }
        // FX_TRA_78
        if (Convert.ToDecimal(fxTrade.Term ?? 0) > 24m)
        {
            problems.Add("FX_TRA_78");
        }
        // FX_TRA_79
        if (Convert.ToDecimal(fxTrade.Score ?? 0) >= 23m)
        {
            problems.Add("FX_TRA_79");
        }
        // FX_TRA_80
        if (Convert.ToDecimal(fxTrade.Amount ?? 0) >= 5000m)
        {
            problems.Add("FX_TRA_80");
        }
        // FX_TRA_81
        if (Convert.ToDecimal(fxTrade.Attempts ?? 0) > 24m)
        {
            problems.Add("FX_TRA_81");
        }
        // FX_TRA_82
        if (Convert.ToDecimal(fxTrade.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("FX_TRA_82");
        }
        // FX_TRA_83
        if (Convert.ToDecimal(fxTrade.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("FX_TRA_83");
        }
        // FX_TRA_84
        if (Convert.ToDecimal(fxTrade.Priority ?? 0) < 10m)
        {
            problems.Add("FX_TRA_84");
        }
        // FX_TRA_85
        if (Convert.ToDecimal(fxTrade.RatePercent ?? 0) >= 19.79m)
        {
            problems.Add("FX_TRA_85");
        }
        // FX_TRA_86
        if (Convert.ToDecimal(fxTrade.Term ?? 0) >= 29m)
        {
            problems.Add("FX_TRA_86");
        }
        // FX_TRA_87
        if (Convert.ToDecimal(fxTrade.Score ?? 0) > 8m)
        {
            problems.Add("FX_TRA_87");
        }
        // FX_TRA_88
        if (Convert.ToDecimal(fxTrade.Amount ?? 0) >= 500m)
        {
            problems.Add("FX_TRA_88");
        }
        // FX_TRA_89
        if (Convert.ToDecimal(fxTrade.Attempts ?? 0) >= 26m)
        {
            problems.Add("FX_TRA_89");
        }
        // FX_TRA_90
        if (Convert.ToDecimal(fxTrade.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("FX_TRA_90");
        }
        // FX_TRA_91
        if (Convert.ToDecimal(fxTrade.FeeAmount ?? 0) < 250m)
        {
            problems.Add("FX_TRA_91");
        }
        // FX_TRA_92
        if (Convert.ToDecimal(fxTrade.Priority ?? 0) > 36m)
        {
            problems.Add("FX_TRA_92");
        }
        // FX_TRA_93
        if (Convert.ToDecimal(fxTrade.RatePercent ?? 0) >= 8.11m)
        {
            problems.Add("FX_TRA_93");
        }
        // FX_TRA_94
        if (Convert.ToDecimal(fxTrade.Term ?? 0) > 33m)
        {
            problems.Add("FX_TRA_94");
        }
        // FX_TRA_95
        if (Convert.ToDecimal(fxTrade.Score ?? 0) > 10m)
        {
            problems.Add("FX_TRA_95");
        }
        // FX_TRA_96
        if (Convert.ToDecimal(fxTrade.Amount ?? 0) < 25000m)
        {
            problems.Add("FX_TRA_96");
        }
        // FX_TRA_97
        if (Convert.ToDecimal(fxTrade.Attempts ?? 0) >= 19m)
        {
            problems.Add("FX_TRA_97");
        }
        // FX_TRA_98
        if (Convert.ToDecimal(fxTrade.LimitAmount ?? 0) > 250m)
        {
            problems.Add("FX_TRA_98");
        }
        return problems;
    }
}
