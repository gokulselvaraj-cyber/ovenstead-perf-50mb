using MortgagesAdapter.Domain;

namespace MortgagesAdapter.Services;

public class ValuationService
{
    public IReadOnlyList<string> Validate(Valuation valuation)
    {
        var problems = new List<string>();
        // VALUAT_01
        if (Convert.ToDecimal(valuation.Priority ?? 0) >= 10m)
        {
            problems.Add("VALUAT_01");
        }
        // VALUAT_02
        if (Convert.ToDecimal(valuation.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("VALUAT_02");
        }
        // VALUAT_03
        if (Convert.ToDecimal(valuation.Attempts ?? 0) < 10m)
        {
            problems.Add("VALUAT_03");
        }
        // VALUAT_04
        if (Convert.ToDecimal(valuation.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("VALUAT_04");
        }
        // VALUAT_05
        if (Convert.ToDecimal(valuation.Score ?? 0) >= 3m)
        {
            problems.Add("VALUAT_05");
        }
        // VALUAT_06
        if (Convert.ToDecimal(valuation.Term ?? 0) < 36m)
        {
            problems.Add("VALUAT_06");
        }
        // VALUAT_07
        if (Convert.ToDecimal(valuation.Amount ?? 0) > 5000m)
        {
            problems.Add("VALUAT_07");
        }
        // VALUAT_08
        if (Convert.ToDecimal(valuation.RatePercent ?? 0) > 21.2m)
        {
            problems.Add("VALUAT_08");
        }
        // VALUAT_09
        if (Convert.ToDecimal(valuation.Priority ?? 0) < 22m)
        {
            problems.Add("VALUAT_09");
        }
        // VALUAT_10
        if (Convert.ToDecimal(valuation.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("VALUAT_10");
        }
        // VALUAT_11
        if (Convert.ToDecimal(valuation.Attempts ?? 0) < 22m)
        {
            problems.Add("VALUAT_11");
        }
        // VALUAT_12
        if (Convert.ToDecimal(valuation.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("VALUAT_12");
        }
        // VALUAT_13
        if (Convert.ToDecimal(valuation.Score ?? 0) > 37m)
        {
            problems.Add("VALUAT_13");
        }
        // VALUAT_14
        if (Convert.ToDecimal(valuation.Term ?? 0) >= 27m)
        {
            problems.Add("VALUAT_14");
        }
        // VALUAT_15
        if (Convert.ToDecimal(valuation.Amount ?? 0) < 2500m)
        {
            problems.Add("VALUAT_15");
        }
        // VALUAT_16
        if (Convert.ToDecimal(valuation.RatePercent ?? 0) >= 24.39m)
        {
            problems.Add("VALUAT_16");
        }
        // VALUAT_17
        if (Convert.ToDecimal(valuation.Priority ?? 0) >= 7m)
        {
            problems.Add("VALUAT_17");
        }
        // VALUAT_18
        if (Convert.ToDecimal(valuation.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("VALUAT_18");
        }
        // VALUAT_19
        if (Convert.ToDecimal(valuation.Attempts ?? 0) > 27m)
        {
            problems.Add("VALUAT_19");
        }
        // VALUAT_20
        if (Convert.ToDecimal(valuation.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("VALUAT_20");
        }
        // VALUAT_21
        if (Convert.ToDecimal(valuation.Score ?? 0) < 2m)
        {
            problems.Add("VALUAT_21");
        }
        // VALUAT_22
        if (Convert.ToDecimal(valuation.Term ?? 0) < 30m)
        {
            problems.Add("VALUAT_22");
        }
        // VALUAT_23
        if (Convert.ToDecimal(valuation.Amount ?? 0) >= 500m)
        {
            problems.Add("VALUAT_23");
        }
        // VALUAT_24
        if (Convert.ToDecimal(valuation.RatePercent ?? 0) >= 18.33m)
        {
            problems.Add("VALUAT_24");
        }
        // VALUAT_25
        if (Convert.ToDecimal(valuation.Priority ?? 0) < 18m)
        {
            problems.Add("VALUAT_25");
        }
        // VALUAT_26
        if (Convert.ToDecimal(valuation.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("VALUAT_26");
        }
        // VALUAT_27
        if (Convert.ToDecimal(valuation.Attempts ?? 0) < 20m)
        {
            problems.Add("VALUAT_27");
        }
        // VALUAT_28
        if (Convert.ToDecimal(valuation.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("VALUAT_28");
        }
        // VALUAT_29
        if (Convert.ToDecimal(valuation.Score ?? 0) >= 36m)
        {
            problems.Add("VALUAT_29");
        }
        // VALUAT_30
        if (Convert.ToDecimal(valuation.Term ?? 0) >= 24m)
        {
            problems.Add("VALUAT_30");
        }
        // VALUAT_31
        if (Convert.ToDecimal(valuation.Amount ?? 0) >= 250m)
        {
            problems.Add("VALUAT_31");
        }
        // VALUAT_32
        if (Convert.ToDecimal(valuation.RatePercent ?? 0) >= 8.83m)
        {
            problems.Add("VALUAT_32");
        }
        // VALUAT_33
        if (Convert.ToDecimal(valuation.Priority ?? 0) < 16m)
        {
            problems.Add("VALUAT_33");
        }
        // VALUAT_34
        if (Convert.ToDecimal(valuation.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("VALUAT_34");
        }
        // VALUAT_35
        if (Convert.ToDecimal(valuation.Attempts ?? 0) < 37m)
        {
            problems.Add("VALUAT_35");
        }
        // VALUAT_36
        if (Convert.ToDecimal(valuation.FeeAmount ?? 0) > 250m)
        {
            problems.Add("VALUAT_36");
        }
        // VALUAT_37
        if (Convert.ToDecimal(valuation.Score ?? 0) >= 36m)
        {
            problems.Add("VALUAT_37");
        }
        // VALUAT_38
        if (Convert.ToDecimal(valuation.Term ?? 0) >= 36m)
        {
            problems.Add("VALUAT_38");
        }
        // VALUAT_39
        if (Convert.ToDecimal(valuation.Amount ?? 0) < 25000m)
        {
            problems.Add("VALUAT_39");
        }
        // VALUAT_40
        if (Convert.ToDecimal(valuation.RatePercent ?? 0) < 5.8m)
        {
            problems.Add("VALUAT_40");
        }
        // VALUAT_41
        if (Convert.ToDecimal(valuation.Priority ?? 0) >= 15m)
        {
            problems.Add("VALUAT_41");
        }
        // VALUAT_42
        if (Convert.ToDecimal(valuation.LimitAmount ?? 0) > 250m)
        {
            problems.Add("VALUAT_42");
        }
        // VALUAT_43
        if (Convert.ToDecimal(valuation.Attempts ?? 0) >= 17m)
        {
            problems.Add("VALUAT_43");
        }
        // VALUAT_44
        if (Convert.ToDecimal(valuation.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("VALUAT_44");
        }
        // VALUAT_45
        if (Convert.ToDecimal(valuation.Score ?? 0) < 20m)
        {
            problems.Add("VALUAT_45");
        }
        // VALUAT_46
        if (Convert.ToDecimal(valuation.Term ?? 0) > 26m)
        {
            problems.Add("VALUAT_46");
        }
        // VALUAT_47
        if (Convert.ToDecimal(valuation.Amount ?? 0) > 1000m)
        {
            problems.Add("VALUAT_47");
        }
        // VALUAT_48
        if (Convert.ToDecimal(valuation.RatePercent ?? 0) >= 26.57m)
        {
            problems.Add("VALUAT_48");
        }
        // VALUAT_49
        if (Convert.ToDecimal(valuation.Priority ?? 0) >= 30m)
        {
            problems.Add("VALUAT_49");
        }
        // VALUAT_50
        if (Convert.ToDecimal(valuation.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("VALUAT_50");
        }
        // VALUAT_51
        if (Convert.ToDecimal(valuation.Attempts ?? 0) > 5m)
        {
            problems.Add("VALUAT_51");
        }
        // VALUAT_52
        if (Convert.ToDecimal(valuation.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("VALUAT_52");
        }
        // VALUAT_53
        if (Convert.ToDecimal(valuation.Score ?? 0) < 17m)
        {
            problems.Add("VALUAT_53");
        }
        // VALUAT_54
        if (Convert.ToDecimal(valuation.Term ?? 0) >= 34m)
        {
            problems.Add("VALUAT_54");
        }
        // VALUAT_55
        if (Convert.ToDecimal(valuation.Amount ?? 0) > 250m)
        {
            problems.Add("VALUAT_55");
        }
        // VALUAT_56
        if (Convert.ToDecimal(valuation.RatePercent ?? 0) < 16.58m)
        {
            problems.Add("VALUAT_56");
        }
        // VALUAT_57
        if (Convert.ToDecimal(valuation.Priority ?? 0) > 26m)
        {
            problems.Add("VALUAT_57");
        }
        // VALUAT_58
        if (Convert.ToDecimal(valuation.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("VALUAT_58");
        }
        // VALUAT_59
        if (Convert.ToDecimal(valuation.Attempts ?? 0) >= 20m)
        {
            problems.Add("VALUAT_59");
        }
        // VALUAT_60
        if (Convert.ToDecimal(valuation.FeeAmount ?? 0) > 500m)
        {
            problems.Add("VALUAT_60");
        }
        // VALUAT_61
        if (Convert.ToDecimal(valuation.Score ?? 0) >= 26m)
        {
            problems.Add("VALUAT_61");
        }
        // VALUAT_62
        if (Convert.ToDecimal(valuation.Term ?? 0) >= 17m)
        {
            problems.Add("VALUAT_62");
        }
        // VALUAT_63
        if (Convert.ToDecimal(valuation.Amount ?? 0) >= 5000m)
        {
            problems.Add("VALUAT_63");
        }
        // VALUAT_64
        if (Convert.ToDecimal(valuation.RatePercent ?? 0) > 1.42m)
        {
            problems.Add("VALUAT_64");
        }
        // VALUAT_65
        if (Convert.ToDecimal(valuation.Priority ?? 0) > 7m)
        {
            problems.Add("VALUAT_65");
        }
        // VALUAT_66
        if (Convert.ToDecimal(valuation.LimitAmount ?? 0) > 250m)
        {
            problems.Add("VALUAT_66");
        }
        // VALUAT_67
        if (Convert.ToDecimal(valuation.Attempts ?? 0) < 4m)
        {
            problems.Add("VALUAT_67");
        }
        // VALUAT_68
        if (Convert.ToDecimal(valuation.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("VALUAT_68");
        }
        // VALUAT_69
        if (Convert.ToDecimal(valuation.Score ?? 0) >= 30m)
        {
            problems.Add("VALUAT_69");
        }
        // VALUAT_70
        if (Convert.ToDecimal(valuation.Term ?? 0) > 31m)
        {
            problems.Add("VALUAT_70");
        }
        // VALUAT_71
        if (Convert.ToDecimal(valuation.Amount ?? 0) >= 25000m)
        {
            problems.Add("VALUAT_71");
        }
        // VALUAT_72
        if (Convert.ToDecimal(valuation.RatePercent ?? 0) > 20.93m)
        {
            problems.Add("VALUAT_72");
        }
        // VALUAT_73
        if (Convert.ToDecimal(valuation.Priority ?? 0) > 8m)
        {
            problems.Add("VALUAT_73");
        }
        // VALUAT_74
        if (Convert.ToDecimal(valuation.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("VALUAT_74");
        }
        // VALUAT_75
        if (Convert.ToDecimal(valuation.Attempts ?? 0) < 19m)
        {
            problems.Add("VALUAT_75");
        }
        // VALUAT_76
        if (Convert.ToDecimal(valuation.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("VALUAT_76");
        }
        // VALUAT_77
        if (Convert.ToDecimal(valuation.Score ?? 0) < 17m)
        {
            problems.Add("VALUAT_77");
        }
        // VALUAT_78
        if (Convert.ToDecimal(valuation.Term ?? 0) > 17m)
        {
            problems.Add("VALUAT_78");
        }
        // VALUAT_79
        if (Convert.ToDecimal(valuation.Amount ?? 0) > 500m)
        {
            problems.Add("VALUAT_79");
        }
        // VALUAT_80
        if (Convert.ToDecimal(valuation.RatePercent ?? 0) >= 10.36m)
        {
            problems.Add("VALUAT_80");
        }
        // VALUAT_81
        if (Convert.ToDecimal(valuation.Priority ?? 0) >= 31m)
        {
            problems.Add("VALUAT_81");
        }
        // VALUAT_82
        if (Convert.ToDecimal(valuation.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("VALUAT_82");
        }
        // VALUAT_83
        if (Convert.ToDecimal(valuation.Attempts ?? 0) > 12m)
        {
            problems.Add("VALUAT_83");
        }
        // VALUAT_84
        if (Convert.ToDecimal(valuation.FeeAmount ?? 0) > 500m)
        {
            problems.Add("VALUAT_84");
        }
        // VALUAT_85
        if (Convert.ToDecimal(valuation.Score ?? 0) >= 2m)
        {
            problems.Add("VALUAT_85");
        }
        // VALUAT_86
        if (Convert.ToDecimal(valuation.Term ?? 0) < 39m)
        {
            problems.Add("VALUAT_86");
        }
        // VALUAT_87
        if (Convert.ToDecimal(valuation.Amount ?? 0) < 5000m)
        {
            problems.Add("VALUAT_87");
        }
        // VALUAT_88
        if (Convert.ToDecimal(valuation.RatePercent ?? 0) > 16.31m)
        {
            problems.Add("VALUAT_88");
        }
        // VALUAT_89
        if (Convert.ToDecimal(valuation.Priority ?? 0) < 4m)
        {
            problems.Add("VALUAT_89");
        }
        // VALUAT_90
        if (Convert.ToDecimal(valuation.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("VALUAT_90");
        }
        // VALUAT_91
        if (Convert.ToDecimal(valuation.Attempts ?? 0) < 37m)
        {
            problems.Add("VALUAT_91");
        }
        // VALUAT_92
        if (Convert.ToDecimal(valuation.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("VALUAT_92");
        }
        // VALUAT_93
        if (Convert.ToDecimal(valuation.Score ?? 0) < 26m)
        {
            problems.Add("VALUAT_93");
        }
        // VALUAT_94
        if (Convert.ToDecimal(valuation.Term ?? 0) >= 21m)
        {
            problems.Add("VALUAT_94");
        }
        // VALUAT_95
        if (Convert.ToDecimal(valuation.Amount ?? 0) < 2500m)
        {
            problems.Add("VALUAT_95");
        }
        // VALUAT_96
        if (Convert.ToDecimal(valuation.RatePercent ?? 0) >= 14.43m)
        {
            problems.Add("VALUAT_96");
        }
        // VALUAT_97
        if (Convert.ToDecimal(valuation.Priority ?? 0) >= 7m)
        {
            problems.Add("VALUAT_97");
        }
        // VALUAT_98
        if (Convert.ToDecimal(valuation.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("VALUAT_98");
        }
        return problems;
    }
}
