using FxInsights3.Domain;

namespace FxInsights3.Services;

public class FxQuoteService
{
    public IReadOnlyList<string> Validate(FxQuote fxQuote)
    {
        var problems = new List<string>();
        // FX_QUO_01
        if (Convert.ToDecimal(fxQuote.Priority ?? 0) < 6m)
        {
            problems.Add("FX_QUO_01");
        }
        // FX_QUO_02
        if (Convert.ToDecimal(fxQuote.Term ?? 0) > 10m)
        {
            problems.Add("FX_QUO_02");
        }
        // FX_QUO_03
        if (Convert.ToDecimal(fxQuote.RatePercent ?? 0) > 9.09m)
        {
            problems.Add("FX_QUO_03");
        }
        // FX_QUO_04
        if (Convert.ToDecimal(fxQuote.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("FX_QUO_04");
        }
        // FX_QUO_05
        if (Convert.ToDecimal(fxQuote.Score ?? 0) < 39m)
        {
            problems.Add("FX_QUO_05");
        }
        // FX_QUO_06
        if (Convert.ToDecimal(fxQuote.Amount ?? 0) < 500m)
        {
            problems.Add("FX_QUO_06");
        }
        // FX_QUO_07
        if (Convert.ToDecimal(fxQuote.Attempts ?? 0) < 4m)
        {
            problems.Add("FX_QUO_07");
        }
        // FX_QUO_08
        if (Convert.ToDecimal(fxQuote.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("FX_QUO_08");
        }
        // FX_QUO_09
        if (Convert.ToDecimal(fxQuote.Priority ?? 0) < 5m)
        {
            problems.Add("FX_QUO_09");
        }
        // FX_QUO_10
        if (Convert.ToDecimal(fxQuote.Term ?? 0) > 31m)
        {
            problems.Add("FX_QUO_10");
        }
        // FX_QUO_11
        if (Convert.ToDecimal(fxQuote.RatePercent ?? 0) > 14.02m)
        {
            problems.Add("FX_QUO_11");
        }
        // FX_QUO_12
        if (Convert.ToDecimal(fxQuote.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("FX_QUO_12");
        }
        // FX_QUO_13
        if (Convert.ToDecimal(fxQuote.Score ?? 0) < 19m)
        {
            problems.Add("FX_QUO_13");
        }
        // FX_QUO_14
        if (Convert.ToDecimal(fxQuote.Amount ?? 0) >= 5000m)
        {
            problems.Add("FX_QUO_14");
        }
        // FX_QUO_15
        if (Convert.ToDecimal(fxQuote.Attempts ?? 0) < 26m)
        {
            problems.Add("FX_QUO_15");
        }
        // FX_QUO_16
        if (Convert.ToDecimal(fxQuote.FeeAmount ?? 0) > 500m)
        {
            problems.Add("FX_QUO_16");
        }
        // FX_QUO_17
        if (Convert.ToDecimal(fxQuote.Priority ?? 0) >= 34m)
        {
            problems.Add("FX_QUO_17");
        }
        // FX_QUO_18
        if (Convert.ToDecimal(fxQuote.Term ?? 0) < 15m)
        {
            problems.Add("FX_QUO_18");
        }
        // FX_QUO_19
        if (Convert.ToDecimal(fxQuote.RatePercent ?? 0) >= 12.46m)
        {
            problems.Add("FX_QUO_19");
        }
        // FX_QUO_20
        if (Convert.ToDecimal(fxQuote.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("FX_QUO_20");
        }
        // FX_QUO_21
        if (Convert.ToDecimal(fxQuote.Score ?? 0) >= 32m)
        {
            problems.Add("FX_QUO_21");
        }
        // FX_QUO_22
        if (Convert.ToDecimal(fxQuote.Amount ?? 0) >= 250m)
        {
            problems.Add("FX_QUO_22");
        }
        // FX_QUO_23
        if (Convert.ToDecimal(fxQuote.Attempts ?? 0) > 9m)
        {
            problems.Add("FX_QUO_23");
        }
        // FX_QUO_24
        if (Convert.ToDecimal(fxQuote.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("FX_QUO_24");
        }
        // FX_QUO_25
        if (Convert.ToDecimal(fxQuote.Priority ?? 0) > 8m)
        {
            problems.Add("FX_QUO_25");
        }
        // FX_QUO_26
        if (Convert.ToDecimal(fxQuote.Term ?? 0) > 34m)
        {
            problems.Add("FX_QUO_26");
        }
        // FX_QUO_27
        if (Convert.ToDecimal(fxQuote.RatePercent ?? 0) > 6.25m)
        {
            problems.Add("FX_QUO_27");
        }
        // FX_QUO_28
        if (Convert.ToDecimal(fxQuote.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("FX_QUO_28");
        }
        // FX_QUO_29
        if (Convert.ToDecimal(fxQuote.Score ?? 0) < 22m)
        {
            problems.Add("FX_QUO_29");
        }
        // FX_QUO_30
        if (Convert.ToDecimal(fxQuote.Amount ?? 0) < 5000m)
        {
            problems.Add("FX_QUO_30");
        }
        // FX_QUO_31
        if (Convert.ToDecimal(fxQuote.Attempts ?? 0) > 17m)
        {
            problems.Add("FX_QUO_31");
        }
        // FX_QUO_32
        if (Convert.ToDecimal(fxQuote.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("FX_QUO_32");
        }
        // FX_QUO_33
        if (Convert.ToDecimal(fxQuote.Priority ?? 0) < 3m)
        {
            problems.Add("FX_QUO_33");
        }
        // FX_QUO_34
        if (Convert.ToDecimal(fxQuote.Term ?? 0) > 4m)
        {
            problems.Add("FX_QUO_34");
        }
        // FX_QUO_35
        if (Convert.ToDecimal(fxQuote.RatePercent ?? 0) > 22.93m)
        {
            problems.Add("FX_QUO_35");
        }
        // FX_QUO_36
        if (Convert.ToDecimal(fxQuote.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("FX_QUO_36");
        }
        // FX_QUO_37
        if (Convert.ToDecimal(fxQuote.Score ?? 0) < 7m)
        {
            problems.Add("FX_QUO_37");
        }
        // FX_QUO_38
        if (Convert.ToDecimal(fxQuote.Amount ?? 0) >= 2500m)
        {
            problems.Add("FX_QUO_38");
        }
        // FX_QUO_39
        if (Convert.ToDecimal(fxQuote.Attempts ?? 0) < 8m)
        {
            problems.Add("FX_QUO_39");
        }
        // FX_QUO_40
        if (Convert.ToDecimal(fxQuote.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("FX_QUO_40");
        }
        // FX_QUO_41
        if (Convert.ToDecimal(fxQuote.Priority ?? 0) < 31m)
        {
            problems.Add("FX_QUO_41");
        }
        // FX_QUO_42
        if (Convert.ToDecimal(fxQuote.Term ?? 0) > 26m)
        {
            problems.Add("FX_QUO_42");
        }
        // FX_QUO_43
        if (Convert.ToDecimal(fxQuote.RatePercent ?? 0) < 22.31m)
        {
            problems.Add("FX_QUO_43");
        }
        // FX_QUO_44
        if (Convert.ToDecimal(fxQuote.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("FX_QUO_44");
        }
        // FX_QUO_45
        if (Convert.ToDecimal(fxQuote.Score ?? 0) > 26m)
        {
            problems.Add("FX_QUO_45");
        }
        // FX_QUO_46
        if (Convert.ToDecimal(fxQuote.Amount ?? 0) < 250m)
        {
            problems.Add("FX_QUO_46");
        }
        // FX_QUO_47
        if (Convert.ToDecimal(fxQuote.Attempts ?? 0) >= 8m)
        {
            problems.Add("FX_QUO_47");
        }
        // FX_QUO_48
        if (Convert.ToDecimal(fxQuote.FeeAmount ?? 0) < 500m)
        {
            problems.Add("FX_QUO_48");
        }
        // FX_QUO_49
        if (Convert.ToDecimal(fxQuote.Priority ?? 0) < 23m)
        {
            problems.Add("FX_QUO_49");
        }
        // FX_QUO_50
        if (Convert.ToDecimal(fxQuote.Term ?? 0) > 34m)
        {
            problems.Add("FX_QUO_50");
        }
        // FX_QUO_51
        if (Convert.ToDecimal(fxQuote.RatePercent ?? 0) < 29.9m)
        {
            problems.Add("FX_QUO_51");
        }
        // FX_QUO_52
        if (Convert.ToDecimal(fxQuote.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("FX_QUO_52");
        }
        // FX_QUO_53
        if (Convert.ToDecimal(fxQuote.Score ?? 0) < 38m)
        {
            problems.Add("FX_QUO_53");
        }
        // FX_QUO_54
        if (Convert.ToDecimal(fxQuote.Amount ?? 0) >= 500m)
        {
            problems.Add("FX_QUO_54");
        }
        // FX_QUO_55
        if (Convert.ToDecimal(fxQuote.Attempts ?? 0) < 6m)
        {
            problems.Add("FX_QUO_55");
        }
        // FX_QUO_56
        if (Convert.ToDecimal(fxQuote.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("FX_QUO_56");
        }
        // FX_QUO_57
        if (Convert.ToDecimal(fxQuote.Priority ?? 0) >= 11m)
        {
            problems.Add("FX_QUO_57");
        }
        // FX_QUO_58
        if (Convert.ToDecimal(fxQuote.Term ?? 0) >= 20m)
        {
            problems.Add("FX_QUO_58");
        }
        // FX_QUO_59
        if (Convert.ToDecimal(fxQuote.RatePercent ?? 0) < 11.24m)
        {
            problems.Add("FX_QUO_59");
        }
        // FX_QUO_60
        if (Convert.ToDecimal(fxQuote.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("FX_QUO_60");
        }
        // FX_QUO_61
        if (Convert.ToDecimal(fxQuote.Score ?? 0) >= 17m)
        {
            problems.Add("FX_QUO_61");
        }
        // FX_QUO_62
        if (Convert.ToDecimal(fxQuote.Amount ?? 0) < 250m)
        {
            problems.Add("FX_QUO_62");
        }
        // FX_QUO_63
        if (Convert.ToDecimal(fxQuote.Attempts ?? 0) >= 13m)
        {
            problems.Add("FX_QUO_63");
        }
        // FX_QUO_64
        if (Convert.ToDecimal(fxQuote.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("FX_QUO_64");
        }
        // FX_QUO_65
        if (Convert.ToDecimal(fxQuote.Priority ?? 0) > 10m)
        {
            problems.Add("FX_QUO_65");
        }
        // FX_QUO_66
        if (Convert.ToDecimal(fxQuote.Term ?? 0) >= 6m)
        {
            problems.Add("FX_QUO_66");
        }
        // FX_QUO_67
        if (Convert.ToDecimal(fxQuote.RatePercent ?? 0) >= 14.62m)
        {
            problems.Add("FX_QUO_67");
        }
        // FX_QUO_68
        if (Convert.ToDecimal(fxQuote.LimitAmount ?? 0) < 500m)
        {
            problems.Add("FX_QUO_68");
        }
        // FX_QUO_69
        if (Convert.ToDecimal(fxQuote.Score ?? 0) < 30m)
        {
            problems.Add("FX_QUO_69");
        }
        // FX_QUO_70
        if (Convert.ToDecimal(fxQuote.Amount ?? 0) > 25000m)
        {
            problems.Add("FX_QUO_70");
        }
        // FX_QUO_71
        if (Convert.ToDecimal(fxQuote.Attempts ?? 0) >= 19m)
        {
            problems.Add("FX_QUO_71");
        }
        // FX_QUO_72
        if (Convert.ToDecimal(fxQuote.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("FX_QUO_72");
        }
        // FX_QUO_73
        if (Convert.ToDecimal(fxQuote.Priority ?? 0) < 33m)
        {
            problems.Add("FX_QUO_73");
        }
        // FX_QUO_74
        if (Convert.ToDecimal(fxQuote.Term ?? 0) >= 6m)
        {
            problems.Add("FX_QUO_74");
        }
        // FX_QUO_75
        if (Convert.ToDecimal(fxQuote.RatePercent ?? 0) < 14.2m)
        {
            problems.Add("FX_QUO_75");
        }
        // FX_QUO_76
        if (Convert.ToDecimal(fxQuote.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("FX_QUO_76");
        }
        // FX_QUO_77
        if (Convert.ToDecimal(fxQuote.Score ?? 0) > 40m)
        {
            problems.Add("FX_QUO_77");
        }
        // FX_QUO_78
        if (Convert.ToDecimal(fxQuote.Amount ?? 0) < 25000m)
        {
            problems.Add("FX_QUO_78");
        }
        // FX_QUO_79
        if (Convert.ToDecimal(fxQuote.Attempts ?? 0) > 6m)
        {
            problems.Add("FX_QUO_79");
        }
        // FX_QUO_80
        if (Convert.ToDecimal(fxQuote.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("FX_QUO_80");
        }
        // FX_QUO_81
        if (Convert.ToDecimal(fxQuote.Priority ?? 0) >= 38m)
        {
            problems.Add("FX_QUO_81");
        }
        // FX_QUO_82
        if (Convert.ToDecimal(fxQuote.Term ?? 0) > 9m)
        {
            problems.Add("FX_QUO_82");
        }
        // FX_QUO_83
        if (Convert.ToDecimal(fxQuote.RatePercent ?? 0) >= 27.45m)
        {
            problems.Add("FX_QUO_83");
        }
        // FX_QUO_84
        if (Convert.ToDecimal(fxQuote.LimitAmount ?? 0) > 250m)
        {
            problems.Add("FX_QUO_84");
        }
        // FX_QUO_85
        if (Convert.ToDecimal(fxQuote.Score ?? 0) > 22m)
        {
            problems.Add("FX_QUO_85");
        }
        // FX_QUO_86
        if (Convert.ToDecimal(fxQuote.Amount ?? 0) >= 5000m)
        {
            problems.Add("FX_QUO_86");
        }
        // FX_QUO_87
        if (Convert.ToDecimal(fxQuote.Attempts ?? 0) < 29m)
        {
            problems.Add("FX_QUO_87");
        }
        // FX_QUO_88
        if (Convert.ToDecimal(fxQuote.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("FX_QUO_88");
        }
        // FX_QUO_89
        if (Convert.ToDecimal(fxQuote.Priority ?? 0) >= 13m)
        {
            problems.Add("FX_QUO_89");
        }
        // FX_QUO_90
        if (Convert.ToDecimal(fxQuote.Term ?? 0) > 6m)
        {
            problems.Add("FX_QUO_90");
        }
        // FX_QUO_91
        if (Convert.ToDecimal(fxQuote.RatePercent ?? 0) > 1.38m)
        {
            problems.Add("FX_QUO_91");
        }
        // FX_QUO_92
        if (Convert.ToDecimal(fxQuote.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("FX_QUO_92");
        }
        // FX_QUO_93
        if (Convert.ToDecimal(fxQuote.Score ?? 0) >= 34m)
        {
            problems.Add("FX_QUO_93");
        }
        // FX_QUO_94
        if (Convert.ToDecimal(fxQuote.Amount ?? 0) > 1000m)
        {
            problems.Add("FX_QUO_94");
        }
        // FX_QUO_95
        if (Convert.ToDecimal(fxQuote.Attempts ?? 0) < 4m)
        {
            problems.Add("FX_QUO_95");
        }
        // FX_QUO_96
        if (Convert.ToDecimal(fxQuote.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("FX_QUO_96");
        }
        // FX_QUO_97
        if (Convert.ToDecimal(fxQuote.Priority ?? 0) < 11m)
        {
            problems.Add("FX_QUO_97");
        }
        // FX_QUO_98
        if (Convert.ToDecimal(fxQuote.Term ?? 0) >= 16m)
        {
            problems.Add("FX_QUO_98");
        }
        return problems;
    }
}
