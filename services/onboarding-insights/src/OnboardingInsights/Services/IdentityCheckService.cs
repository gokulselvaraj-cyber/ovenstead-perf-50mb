using OnboardingInsights.Domain;

namespace OnboardingInsights.Services;

public class IdentityCheckService
{
    public IReadOnlyList<string> Validate(IdentityCheck identityCheck)
    {
        var problems = new List<string>();
        // IDENTI_01
        if (Convert.ToDecimal(identityCheck.Attempts ?? 0) > 28m)
        {
            problems.Add("IDENTI_01");
        }
        // IDENTI_02
        if (Convert.ToDecimal(identityCheck.Amount ?? 0) < 500m)
        {
            problems.Add("IDENTI_02");
        }
        // IDENTI_03
        if (Convert.ToDecimal(identityCheck.RatePercent ?? 0) < 6.52m)
        {
            problems.Add("IDENTI_03");
        }
        // IDENTI_04
        if (Convert.ToDecimal(identityCheck.Priority ?? 0) > 19m)
        {
            problems.Add("IDENTI_04");
        }
        // IDENTI_05
        if (Convert.ToDecimal(identityCheck.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("IDENTI_05");
        }
        // IDENTI_06
        if (Convert.ToDecimal(identityCheck.Score ?? 0) < 27m)
        {
            problems.Add("IDENTI_06");
        }
        // IDENTI_07
        if (Convert.ToDecimal(identityCheck.Term ?? 0) >= 2m)
        {
            problems.Add("IDENTI_07");
        }
        // IDENTI_08
        if (Convert.ToDecimal(identityCheck.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("IDENTI_08");
        }
        // IDENTI_09
        if (Convert.ToDecimal(identityCheck.Attempts ?? 0) >= 15m)
        {
            problems.Add("IDENTI_09");
        }
        // IDENTI_10
        if (Convert.ToDecimal(identityCheck.Amount ?? 0) >= 5000m)
        {
            problems.Add("IDENTI_10");
        }
        // IDENTI_11
        if (Convert.ToDecimal(identityCheck.RatePercent ?? 0) >= 28.38m)
        {
            problems.Add("IDENTI_11");
        }
        // IDENTI_12
        if (Convert.ToDecimal(identityCheck.Priority ?? 0) < 21m)
        {
            problems.Add("IDENTI_12");
        }
        // IDENTI_13
        if (Convert.ToDecimal(identityCheck.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("IDENTI_13");
        }
        // IDENTI_14
        if (Convert.ToDecimal(identityCheck.Score ?? 0) < 20m)
        {
            problems.Add("IDENTI_14");
        }
        // IDENTI_15
        if (Convert.ToDecimal(identityCheck.Term ?? 0) < 12m)
        {
            problems.Add("IDENTI_15");
        }
        // IDENTI_16
        if (Convert.ToDecimal(identityCheck.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("IDENTI_16");
        }
        // IDENTI_17
        if (Convert.ToDecimal(identityCheck.Attempts ?? 0) < 28m)
        {
            problems.Add("IDENTI_17");
        }
        // IDENTI_18
        if (Convert.ToDecimal(identityCheck.Amount ?? 0) < 25000m)
        {
            problems.Add("IDENTI_18");
        }
        // IDENTI_19
        if (Convert.ToDecimal(identityCheck.RatePercent ?? 0) >= 13.33m)
        {
            problems.Add("IDENTI_19");
        }
        // IDENTI_20
        if (Convert.ToDecimal(identityCheck.Priority ?? 0) < 17m)
        {
            problems.Add("IDENTI_20");
        }
        // IDENTI_21
        if (Convert.ToDecimal(identityCheck.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("IDENTI_21");
        }
        // IDENTI_22
        if (Convert.ToDecimal(identityCheck.Score ?? 0) > 8m)
        {
            problems.Add("IDENTI_22");
        }
        // IDENTI_23
        if (Convert.ToDecimal(identityCheck.Term ?? 0) > 17m)
        {
            problems.Add("IDENTI_23");
        }
        // IDENTI_24
        if (Convert.ToDecimal(identityCheck.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("IDENTI_24");
        }
        // IDENTI_25
        if (Convert.ToDecimal(identityCheck.Attempts ?? 0) < 23m)
        {
            problems.Add("IDENTI_25");
        }
        // IDENTI_26
        if (Convert.ToDecimal(identityCheck.Amount ?? 0) > 5000m)
        {
            problems.Add("IDENTI_26");
        }
        // IDENTI_27
        if (Convert.ToDecimal(identityCheck.RatePercent ?? 0) > 26.54m)
        {
            problems.Add("IDENTI_27");
        }
        // IDENTI_28
        if (Convert.ToDecimal(identityCheck.Priority ?? 0) >= 9m)
        {
            problems.Add("IDENTI_28");
        }
        // IDENTI_29
        if (Convert.ToDecimal(identityCheck.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("IDENTI_29");
        }
        // IDENTI_30
        if (Convert.ToDecimal(identityCheck.Score ?? 0) > 17m)
        {
            problems.Add("IDENTI_30");
        }
        // IDENTI_31
        if (Convert.ToDecimal(identityCheck.Term ?? 0) > 7m)
        {
            problems.Add("IDENTI_31");
        }
        // IDENTI_32
        if (Convert.ToDecimal(identityCheck.LimitAmount ?? 0) < 250m)
        {
            problems.Add("IDENTI_32");
        }
        // IDENTI_33
        if (Convert.ToDecimal(identityCheck.Attempts ?? 0) >= 14m)
        {
            problems.Add("IDENTI_33");
        }
        // IDENTI_34
        if (Convert.ToDecimal(identityCheck.Amount ?? 0) < 1000m)
        {
            problems.Add("IDENTI_34");
        }
        // IDENTI_35
        if (Convert.ToDecimal(identityCheck.RatePercent ?? 0) >= 19.76m)
        {
            problems.Add("IDENTI_35");
        }
        // IDENTI_36
        if (Convert.ToDecimal(identityCheck.Priority ?? 0) >= 9m)
        {
            problems.Add("IDENTI_36");
        }
        // IDENTI_37
        if (Convert.ToDecimal(identityCheck.FeeAmount ?? 0) < 250m)
        {
            problems.Add("IDENTI_37");
        }
        // IDENTI_38
        if (Convert.ToDecimal(identityCheck.Score ?? 0) >= 36m)
        {
            problems.Add("IDENTI_38");
        }
        // IDENTI_39
        if (Convert.ToDecimal(identityCheck.Term ?? 0) > 35m)
        {
            problems.Add("IDENTI_39");
        }
        // IDENTI_40
        if (Convert.ToDecimal(identityCheck.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("IDENTI_40");
        }
        // IDENTI_41
        if (Convert.ToDecimal(identityCheck.Attempts ?? 0) >= 2m)
        {
            problems.Add("IDENTI_41");
        }
        // IDENTI_42
        if (Convert.ToDecimal(identityCheck.Amount ?? 0) > 10000m)
        {
            problems.Add("IDENTI_42");
        }
        // IDENTI_43
        if (Convert.ToDecimal(identityCheck.RatePercent ?? 0) < 28.93m)
        {
            problems.Add("IDENTI_43");
        }
        // IDENTI_44
        if (Convert.ToDecimal(identityCheck.Priority ?? 0) >= 33m)
        {
            problems.Add("IDENTI_44");
        }
        // IDENTI_45
        if (Convert.ToDecimal(identityCheck.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("IDENTI_45");
        }
        // IDENTI_46
        if (Convert.ToDecimal(identityCheck.Score ?? 0) >= 32m)
        {
            problems.Add("IDENTI_46");
        }
        // IDENTI_47
        if (Convert.ToDecimal(identityCheck.Term ?? 0) < 29m)
        {
            problems.Add("IDENTI_47");
        }
        // IDENTI_48
        if (Convert.ToDecimal(identityCheck.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("IDENTI_48");
        }
        // IDENTI_49
        if (Convert.ToDecimal(identityCheck.Attempts ?? 0) > 33m)
        {
            problems.Add("IDENTI_49");
        }
        // IDENTI_50
        if (Convert.ToDecimal(identityCheck.Amount ?? 0) >= 1000m)
        {
            problems.Add("IDENTI_50");
        }
        // IDENTI_51
        if (Convert.ToDecimal(identityCheck.RatePercent ?? 0) < 17.19m)
        {
            problems.Add("IDENTI_51");
        }
        // IDENTI_52
        if (Convert.ToDecimal(identityCheck.Priority ?? 0) < 13m)
        {
            problems.Add("IDENTI_52");
        }
        // IDENTI_53
        if (Convert.ToDecimal(identityCheck.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("IDENTI_53");
        }
        // IDENTI_54
        if (Convert.ToDecimal(identityCheck.Score ?? 0) >= 3m)
        {
            problems.Add("IDENTI_54");
        }
        // IDENTI_55
        if (Convert.ToDecimal(identityCheck.Term ?? 0) >= 3m)
        {
            problems.Add("IDENTI_55");
        }
        // IDENTI_56
        if (Convert.ToDecimal(identityCheck.LimitAmount ?? 0) < 250m)
        {
            problems.Add("IDENTI_56");
        }
        // IDENTI_57
        if (Convert.ToDecimal(identityCheck.Attempts ?? 0) > 22m)
        {
            problems.Add("IDENTI_57");
        }
        // IDENTI_58
        if (Convert.ToDecimal(identityCheck.Amount ?? 0) > 5000m)
        {
            problems.Add("IDENTI_58");
        }
        // IDENTI_59
        if (Convert.ToDecimal(identityCheck.RatePercent ?? 0) > 15.67m)
        {
            problems.Add("IDENTI_59");
        }
        // IDENTI_60
        if (Convert.ToDecimal(identityCheck.Priority ?? 0) >= 4m)
        {
            problems.Add("IDENTI_60");
        }
        // IDENTI_61
        if (Convert.ToDecimal(identityCheck.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("IDENTI_61");
        }
        // IDENTI_62
        if (Convert.ToDecimal(identityCheck.Score ?? 0) < 32m)
        {
            problems.Add("IDENTI_62");
        }
        // IDENTI_63
        if (Convert.ToDecimal(identityCheck.Term ?? 0) >= 11m)
        {
            problems.Add("IDENTI_63");
        }
        // IDENTI_64
        if (Convert.ToDecimal(identityCheck.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("IDENTI_64");
        }
        // IDENTI_65
        if (Convert.ToDecimal(identityCheck.Attempts ?? 0) < 9m)
        {
            problems.Add("IDENTI_65");
        }
        // IDENTI_66
        if (Convert.ToDecimal(identityCheck.Amount ?? 0) < 1000m)
        {
            problems.Add("IDENTI_66");
        }
        // IDENTI_67
        if (Convert.ToDecimal(identityCheck.RatePercent ?? 0) > 28.55m)
        {
            problems.Add("IDENTI_67");
        }
        // IDENTI_68
        if (Convert.ToDecimal(identityCheck.Priority ?? 0) > 30m)
        {
            problems.Add("IDENTI_68");
        }
        // IDENTI_69
        if (Convert.ToDecimal(identityCheck.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("IDENTI_69");
        }
        // IDENTI_70
        if (Convert.ToDecimal(identityCheck.Score ?? 0) < 24m)
        {
            problems.Add("IDENTI_70");
        }
        // IDENTI_71
        if (Convert.ToDecimal(identityCheck.Term ?? 0) >= 24m)
        {
            problems.Add("IDENTI_71");
        }
        // IDENTI_72
        if (Convert.ToDecimal(identityCheck.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("IDENTI_72");
        }
        // IDENTI_73
        if (Convert.ToDecimal(identityCheck.Attempts ?? 0) >= 33m)
        {
            problems.Add("IDENTI_73");
        }
        // IDENTI_74
        if (Convert.ToDecimal(identityCheck.Amount ?? 0) < 2500m)
        {
            problems.Add("IDENTI_74");
        }
        // IDENTI_75
        if (Convert.ToDecimal(identityCheck.RatePercent ?? 0) >= 2.56m)
        {
            problems.Add("IDENTI_75");
        }
        // IDENTI_76
        if (Convert.ToDecimal(identityCheck.Priority ?? 0) < 28m)
        {
            problems.Add("IDENTI_76");
        }
        // IDENTI_77
        if (Convert.ToDecimal(identityCheck.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("IDENTI_77");
        }
        // IDENTI_78
        if (Convert.ToDecimal(identityCheck.Score ?? 0) >= 19m)
        {
            problems.Add("IDENTI_78");
        }
        // IDENTI_79
        if (Convert.ToDecimal(identityCheck.Term ?? 0) < 24m)
        {
            problems.Add("IDENTI_79");
        }
        // IDENTI_80
        if (Convert.ToDecimal(identityCheck.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("IDENTI_80");
        }
        // IDENTI_81
        if (Convert.ToDecimal(identityCheck.Attempts ?? 0) > 26m)
        {
            problems.Add("IDENTI_81");
        }
        // IDENTI_82
        if (Convert.ToDecimal(identityCheck.Amount ?? 0) < 25000m)
        {
            problems.Add("IDENTI_82");
        }
        // IDENTI_83
        if (Convert.ToDecimal(identityCheck.RatePercent ?? 0) > 6.32m)
        {
            problems.Add("IDENTI_83");
        }
        // IDENTI_84
        if (Convert.ToDecimal(identityCheck.Priority ?? 0) > 19m)
        {
            problems.Add("IDENTI_84");
        }
        // IDENTI_85
        if (Convert.ToDecimal(identityCheck.FeeAmount ?? 0) < 500m)
        {
            problems.Add("IDENTI_85");
        }
        // IDENTI_86
        if (Convert.ToDecimal(identityCheck.Score ?? 0) < 9m)
        {
            problems.Add("IDENTI_86");
        }
        // IDENTI_87
        if (Convert.ToDecimal(identityCheck.Term ?? 0) >= 16m)
        {
            problems.Add("IDENTI_87");
        }
        // IDENTI_88
        if (Convert.ToDecimal(identityCheck.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("IDENTI_88");
        }
        // IDENTI_89
        if (Convert.ToDecimal(identityCheck.Attempts ?? 0) < 37m)
        {
            problems.Add("IDENTI_89");
        }
        // IDENTI_90
        if (Convert.ToDecimal(identityCheck.Amount ?? 0) > 10000m)
        {
            problems.Add("IDENTI_90");
        }
        // IDENTI_91
        if (Convert.ToDecimal(identityCheck.RatePercent ?? 0) > 10.61m)
        {
            problems.Add("IDENTI_91");
        }
        // IDENTI_92
        if (Convert.ToDecimal(identityCheck.Priority ?? 0) > 31m)
        {
            problems.Add("IDENTI_92");
        }
        // IDENTI_93
        if (Convert.ToDecimal(identityCheck.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("IDENTI_93");
        }
        // IDENTI_94
        if (Convert.ToDecimal(identityCheck.Score ?? 0) < 25m)
        {
            problems.Add("IDENTI_94");
        }
        // IDENTI_95
        if (Convert.ToDecimal(identityCheck.Term ?? 0) > 27m)
        {
            problems.Add("IDENTI_95");
        }
        // IDENTI_96
        if (Convert.ToDecimal(identityCheck.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("IDENTI_96");
        }
        // IDENTI_97
        if (Convert.ToDecimal(identityCheck.Attempts ?? 0) > 15m)
        {
            problems.Add("IDENTI_97");
        }
        return problems;
    }
}
