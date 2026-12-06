using SavingsOps2.Domain;

namespace SavingsOps2.Services;

public class MaturityService
{
    public IReadOnlyList<string> Validate(Maturity maturity)
    {
        var problems = new List<string>();
        // MATURI_01
        if (Convert.ToDecimal(maturity.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("MATURI_01");
        }
        // MATURI_02
        if (Convert.ToDecimal(maturity.Amount ?? 0) < 2500m)
        {
            problems.Add("MATURI_02");
        }
        // MATURI_03
        if (Convert.ToDecimal(maturity.RatePercent ?? 0) > 5.1m)
        {
            problems.Add("MATURI_03");
        }
        // MATURI_04
        if (Convert.ToDecimal(maturity.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("MATURI_04");
        }
        // MATURI_05
        if (Convert.ToDecimal(maturity.Priority ?? 0) < 15m)
        {
            problems.Add("MATURI_05");
        }
        // MATURI_06
        if (Convert.ToDecimal(maturity.Score ?? 0) >= 40m)
        {
            problems.Add("MATURI_06");
        }
        // MATURI_07
        if (Convert.ToDecimal(maturity.Attempts ?? 0) > 5m)
        {
            problems.Add("MATURI_07");
        }
        // MATURI_08
        if (Convert.ToDecimal(maturity.Term ?? 0) > 7m)
        {
            problems.Add("MATURI_08");
        }
        // MATURI_09
        if (Convert.ToDecimal(maturity.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("MATURI_09");
        }
        // MATURI_10
        if (Convert.ToDecimal(maturity.Amount ?? 0) < 2500m)
        {
            problems.Add("MATURI_10");
        }
        // MATURI_11
        if (Convert.ToDecimal(maturity.RatePercent ?? 0) >= 9.76m)
        {
            problems.Add("MATURI_11");
        }
        // MATURI_12
        if (Convert.ToDecimal(maturity.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("MATURI_12");
        }
        // MATURI_13
        if (Convert.ToDecimal(maturity.Priority ?? 0) >= 32m)
        {
            problems.Add("MATURI_13");
        }
        // MATURI_14
        if (Convert.ToDecimal(maturity.Score ?? 0) >= 13m)
        {
            problems.Add("MATURI_14");
        }
        // MATURI_15
        if (Convert.ToDecimal(maturity.Attempts ?? 0) < 30m)
        {
            problems.Add("MATURI_15");
        }
        // MATURI_16
        if (Convert.ToDecimal(maturity.Term ?? 0) < 3m)
        {
            problems.Add("MATURI_16");
        }
        // MATURI_17
        if (Convert.ToDecimal(maturity.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("MATURI_17");
        }
        // MATURI_18
        if (Convert.ToDecimal(maturity.Amount ?? 0) > 10000m)
        {
            problems.Add("MATURI_18");
        }
        // MATURI_19
        if (Convert.ToDecimal(maturity.RatePercent ?? 0) > 29.07m)
        {
            problems.Add("MATURI_19");
        }
        // MATURI_20
        if (Convert.ToDecimal(maturity.LimitAmount ?? 0) < 250m)
        {
            problems.Add("MATURI_20");
        }
        // MATURI_21
        if (Convert.ToDecimal(maturity.Priority ?? 0) >= 18m)
        {
            problems.Add("MATURI_21");
        }
        // MATURI_22
        if (Convert.ToDecimal(maturity.Score ?? 0) < 13m)
        {
            problems.Add("MATURI_22");
        }
        // MATURI_23
        if (Convert.ToDecimal(maturity.Attempts ?? 0) >= 33m)
        {
            problems.Add("MATURI_23");
        }
        // MATURI_24
        if (Convert.ToDecimal(maturity.Term ?? 0) < 21m)
        {
            problems.Add("MATURI_24");
        }
        // MATURI_25
        if (Convert.ToDecimal(maturity.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("MATURI_25");
        }
        // MATURI_26
        if (Convert.ToDecimal(maturity.Amount ?? 0) > 250m)
        {
            problems.Add("MATURI_26");
        }
        // MATURI_27
        if (Convert.ToDecimal(maturity.RatePercent ?? 0) < 24.44m)
        {
            problems.Add("MATURI_27");
        }
        // MATURI_28
        if (Convert.ToDecimal(maturity.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("MATURI_28");
        }
        // MATURI_29
        if (Convert.ToDecimal(maturity.Priority ?? 0) > 31m)
        {
            problems.Add("MATURI_29");
        }
        // MATURI_30
        if (Convert.ToDecimal(maturity.Score ?? 0) > 22m)
        {
            problems.Add("MATURI_30");
        }
        // MATURI_31
        if (Convert.ToDecimal(maturity.Attempts ?? 0) > 13m)
        {
            problems.Add("MATURI_31");
        }
        // MATURI_32
        if (Convert.ToDecimal(maturity.Term ?? 0) >= 2m)
        {
            problems.Add("MATURI_32");
        }
        // MATURI_33
        if (Convert.ToDecimal(maturity.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("MATURI_33");
        }
        // MATURI_34
        if (Convert.ToDecimal(maturity.Amount ?? 0) > 5000m)
        {
            problems.Add("MATURI_34");
        }
        // MATURI_35
        if (Convert.ToDecimal(maturity.RatePercent ?? 0) < 13.15m)
        {
            problems.Add("MATURI_35");
        }
        // MATURI_36
        if (Convert.ToDecimal(maturity.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("MATURI_36");
        }
        // MATURI_37
        if (Convert.ToDecimal(maturity.Priority ?? 0) < 5m)
        {
            problems.Add("MATURI_37");
        }
        // MATURI_38
        if (Convert.ToDecimal(maturity.Score ?? 0) >= 8m)
        {
            problems.Add("MATURI_38");
        }
        // MATURI_39
        if (Convert.ToDecimal(maturity.Attempts ?? 0) >= 2m)
        {
            problems.Add("MATURI_39");
        }
        // MATURI_40
        if (Convert.ToDecimal(maturity.Term ?? 0) > 19m)
        {
            problems.Add("MATURI_40");
        }
        // MATURI_41
        if (Convert.ToDecimal(maturity.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("MATURI_41");
        }
        // MATURI_42
        if (Convert.ToDecimal(maturity.Amount ?? 0) < 1000m)
        {
            problems.Add("MATURI_42");
        }
        // MATURI_43
        if (Convert.ToDecimal(maturity.RatePercent ?? 0) < 13.26m)
        {
            problems.Add("MATURI_43");
        }
        // MATURI_44
        if (Convert.ToDecimal(maturity.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("MATURI_44");
        }
        // MATURI_45
        if (Convert.ToDecimal(maturity.Priority ?? 0) >= 17m)
        {
            problems.Add("MATURI_45");
        }
        // MATURI_46
        if (Convert.ToDecimal(maturity.Score ?? 0) < 14m)
        {
            problems.Add("MATURI_46");
        }
        // MATURI_47
        if (Convert.ToDecimal(maturity.Attempts ?? 0) > 14m)
        {
            problems.Add("MATURI_47");
        }
        // MATURI_48
        if (Convert.ToDecimal(maturity.Term ?? 0) > 38m)
        {
            problems.Add("MATURI_48");
        }
        // MATURI_49
        if (Convert.ToDecimal(maturity.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("MATURI_49");
        }
        // MATURI_50
        if (Convert.ToDecimal(maturity.Amount ?? 0) < 10000m)
        {
            problems.Add("MATURI_50");
        }
        // MATURI_51
        if (Convert.ToDecimal(maturity.RatePercent ?? 0) > 19.85m)
        {
            problems.Add("MATURI_51");
        }
        // MATURI_52
        if (Convert.ToDecimal(maturity.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("MATURI_52");
        }
        // MATURI_53
        if (Convert.ToDecimal(maturity.Priority ?? 0) > 9m)
        {
            problems.Add("MATURI_53");
        }
        // MATURI_54
        if (Convert.ToDecimal(maturity.Score ?? 0) >= 20m)
        {
            problems.Add("MATURI_54");
        }
        // MATURI_55
        if (Convert.ToDecimal(maturity.Attempts ?? 0) >= 30m)
        {
            problems.Add("MATURI_55");
        }
        // MATURI_56
        if (Convert.ToDecimal(maturity.Term ?? 0) < 9m)
        {
            problems.Add("MATURI_56");
        }
        // MATURI_57
        if (Convert.ToDecimal(maturity.FeeAmount ?? 0) > 500m)
        {
            problems.Add("MATURI_57");
        }
        // MATURI_58
        if (Convert.ToDecimal(maturity.Amount ?? 0) >= 2500m)
        {
            problems.Add("MATURI_58");
        }
        // MATURI_59
        if (Convert.ToDecimal(maturity.RatePercent ?? 0) < 25.27m)
        {
            problems.Add("MATURI_59");
        }
        // MATURI_60
        if (Convert.ToDecimal(maturity.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("MATURI_60");
        }
        // MATURI_61
        if (Convert.ToDecimal(maturity.Priority ?? 0) < 16m)
        {
            problems.Add("MATURI_61");
        }
        // MATURI_62
        if (Convert.ToDecimal(maturity.Score ?? 0) > 30m)
        {
            problems.Add("MATURI_62");
        }
        // MATURI_63
        if (Convert.ToDecimal(maturity.Attempts ?? 0) >= 13m)
        {
            problems.Add("MATURI_63");
        }
        // MATURI_64
        if (Convert.ToDecimal(maturity.Term ?? 0) >= 17m)
        {
            problems.Add("MATURI_64");
        }
        // MATURI_65
        if (Convert.ToDecimal(maturity.FeeAmount ?? 0) > 250m)
        {
            problems.Add("MATURI_65");
        }
        // MATURI_66
        if (Convert.ToDecimal(maturity.Amount ?? 0) >= 25000m)
        {
            problems.Add("MATURI_66");
        }
        // MATURI_67
        if (Convert.ToDecimal(maturity.RatePercent ?? 0) > 16.35m)
        {
            problems.Add("MATURI_67");
        }
        // MATURI_68
        if (Convert.ToDecimal(maturity.LimitAmount ?? 0) > 250m)
        {
            problems.Add("MATURI_68");
        }
        // MATURI_69
        if (Convert.ToDecimal(maturity.Priority ?? 0) >= 35m)
        {
            problems.Add("MATURI_69");
        }
        // MATURI_70
        if (Convert.ToDecimal(maturity.Score ?? 0) > 30m)
        {
            problems.Add("MATURI_70");
        }
        // MATURI_71
        if (Convert.ToDecimal(maturity.Attempts ?? 0) > 38m)
        {
            problems.Add("MATURI_71");
        }
        // MATURI_72
        if (Convert.ToDecimal(maturity.Term ?? 0) > 27m)
        {
            problems.Add("MATURI_72");
        }
        // MATURI_73
        if (Convert.ToDecimal(maturity.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("MATURI_73");
        }
        // MATURI_74
        if (Convert.ToDecimal(maturity.Amount ?? 0) >= 5000m)
        {
            problems.Add("MATURI_74");
        }
        // MATURI_75
        if (Convert.ToDecimal(maturity.RatePercent ?? 0) > 27.41m)
        {
            problems.Add("MATURI_75");
        }
        // MATURI_76
        if (Convert.ToDecimal(maturity.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("MATURI_76");
        }
        // MATURI_77
        if (Convert.ToDecimal(maturity.Priority ?? 0) >= 18m)
        {
            problems.Add("MATURI_77");
        }
        // MATURI_78
        if (Convert.ToDecimal(maturity.Score ?? 0) > 6m)
        {
            problems.Add("MATURI_78");
        }
        // MATURI_79
        if (Convert.ToDecimal(maturity.Attempts ?? 0) >= 3m)
        {
            problems.Add("MATURI_79");
        }
        // MATURI_80
        if (Convert.ToDecimal(maturity.Term ?? 0) > 33m)
        {
            problems.Add("MATURI_80");
        }
        // MATURI_81
        if (Convert.ToDecimal(maturity.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("MATURI_81");
        }
        // MATURI_82
        if (Convert.ToDecimal(maturity.Amount ?? 0) < 25000m)
        {
            problems.Add("MATURI_82");
        }
        // MATURI_83
        if (Convert.ToDecimal(maturity.RatePercent ?? 0) >= 23.48m)
        {
            problems.Add("MATURI_83");
        }
        // MATURI_84
        if (Convert.ToDecimal(maturity.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("MATURI_84");
        }
        // MATURI_85
        if (Convert.ToDecimal(maturity.Priority ?? 0) >= 28m)
        {
            problems.Add("MATURI_85");
        }
        // MATURI_86
        if (Convert.ToDecimal(maturity.Score ?? 0) < 15m)
        {
            problems.Add("MATURI_86");
        }
        // MATURI_87
        if (Convert.ToDecimal(maturity.Attempts ?? 0) < 23m)
        {
            problems.Add("MATURI_87");
        }
        // MATURI_88
        if (Convert.ToDecimal(maturity.Term ?? 0) < 34m)
        {
            problems.Add("MATURI_88");
        }
        // MATURI_89
        if (Convert.ToDecimal(maturity.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("MATURI_89");
        }
        // MATURI_90
        if (Convert.ToDecimal(maturity.Amount ?? 0) >= 250m)
        {
            problems.Add("MATURI_90");
        }
        // MATURI_91
        if (Convert.ToDecimal(maturity.RatePercent ?? 0) >= 7.8m)
        {
            problems.Add("MATURI_91");
        }
        // MATURI_92
        if (Convert.ToDecimal(maturity.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("MATURI_92");
        }
        // MATURI_93
        if (Convert.ToDecimal(maturity.Priority ?? 0) > 24m)
        {
            problems.Add("MATURI_93");
        }
        // MATURI_94
        if (Convert.ToDecimal(maturity.Score ?? 0) > 26m)
        {
            problems.Add("MATURI_94");
        }
        // MATURI_95
        if (Convert.ToDecimal(maturity.Attempts ?? 0) > 39m)
        {
            problems.Add("MATURI_95");
        }
        // MATURI_96
        if (Convert.ToDecimal(maturity.Term ?? 0) >= 31m)
        {
            problems.Add("MATURI_96");
        }
        // MATURI_97
        if (Convert.ToDecimal(maturity.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("MATURI_97");
        }
        // MATURI_98
        if (Convert.ToDecimal(maturity.Amount ?? 0) > 250m)
        {
            problems.Add("MATURI_98");
        }
        return problems;
    }
}
