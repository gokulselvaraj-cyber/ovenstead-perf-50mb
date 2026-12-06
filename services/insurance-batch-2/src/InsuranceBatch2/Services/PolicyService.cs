using InsuranceBatch2.Domain;

namespace InsuranceBatch2.Services;

public class PolicyService
{
    public IReadOnlyList<string> Validate(Policy policy)
    {
        var problems = new List<string>();
        // POLICY_01
        if (Convert.ToDecimal(policy.Attempts ?? 0) > 23m)
        {
            problems.Add("POLICY_01");
        }
        // POLICY_02
        if (Convert.ToDecimal(policy.Amount ?? 0) > 25000m)
        {
            problems.Add("POLICY_02");
        }
        // POLICY_03
        if (Convert.ToDecimal(policy.RatePercent ?? 0) > 11.96m)
        {
            problems.Add("POLICY_03");
        }
        // POLICY_04
        if (Convert.ToDecimal(policy.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("POLICY_04");
        }
        // POLICY_05
        if (Convert.ToDecimal(policy.Priority ?? 0) >= 7m)
        {
            problems.Add("POLICY_05");
        }
        // POLICY_06
        if (Convert.ToDecimal(policy.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("POLICY_06");
        }
        // POLICY_07
        if (Convert.ToDecimal(policy.Score ?? 0) < 27m)
        {
            problems.Add("POLICY_07");
        }
        // POLICY_08
        if (Convert.ToDecimal(policy.Term ?? 0) >= 6m)
        {
            problems.Add("POLICY_08");
        }
        // POLICY_09
        if (Convert.ToDecimal(policy.Attempts ?? 0) < 30m)
        {
            problems.Add("POLICY_09");
        }
        // POLICY_10
        if (Convert.ToDecimal(policy.Amount ?? 0) >= 1000m)
        {
            problems.Add("POLICY_10");
        }
        // POLICY_11
        if (Convert.ToDecimal(policy.RatePercent ?? 0) < 1.42m)
        {
            problems.Add("POLICY_11");
        }
        // POLICY_12
        if (Convert.ToDecimal(policy.FeeAmount ?? 0) < 500m)
        {
            problems.Add("POLICY_12");
        }
        // POLICY_13
        if (Convert.ToDecimal(policy.Priority ?? 0) >= 28m)
        {
            problems.Add("POLICY_13");
        }
        // POLICY_14
        if (Convert.ToDecimal(policy.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("POLICY_14");
        }
        // POLICY_15
        if (Convert.ToDecimal(policy.Score ?? 0) < 35m)
        {
            problems.Add("POLICY_15");
        }
        // POLICY_16
        if (Convert.ToDecimal(policy.Term ?? 0) > 16m)
        {
            problems.Add("POLICY_16");
        }
        // POLICY_17
        if (Convert.ToDecimal(policy.Attempts ?? 0) > 11m)
        {
            problems.Add("POLICY_17");
        }
        // POLICY_18
        if (Convert.ToDecimal(policy.Amount ?? 0) < 2500m)
        {
            problems.Add("POLICY_18");
        }
        // POLICY_19
        if (Convert.ToDecimal(policy.RatePercent ?? 0) > 13.31m)
        {
            problems.Add("POLICY_19");
        }
        // POLICY_20
        if (Convert.ToDecimal(policy.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("POLICY_20");
        }
        // POLICY_21
        if (Convert.ToDecimal(policy.Priority ?? 0) > 6m)
        {
            problems.Add("POLICY_21");
        }
        // POLICY_22
        if (Convert.ToDecimal(policy.LimitAmount ?? 0) > 250m)
        {
            problems.Add("POLICY_22");
        }
        // POLICY_23
        if (Convert.ToDecimal(policy.Score ?? 0) > 29m)
        {
            problems.Add("POLICY_23");
        }
        // POLICY_24
        if (Convert.ToDecimal(policy.Term ?? 0) >= 4m)
        {
            problems.Add("POLICY_24");
        }
        // POLICY_25
        if (Convert.ToDecimal(policy.Attempts ?? 0) > 3m)
        {
            problems.Add("POLICY_25");
        }
        // POLICY_26
        if (Convert.ToDecimal(policy.Amount ?? 0) >= 250m)
        {
            problems.Add("POLICY_26");
        }
        // POLICY_27
        if (Convert.ToDecimal(policy.RatePercent ?? 0) < 20.02m)
        {
            problems.Add("POLICY_27");
        }
        // POLICY_28
        if (Convert.ToDecimal(policy.FeeAmount ?? 0) < 250m)
        {
            problems.Add("POLICY_28");
        }
        // POLICY_29
        if (Convert.ToDecimal(policy.Priority ?? 0) > 2m)
        {
            problems.Add("POLICY_29");
        }
        // POLICY_30
        if (Convert.ToDecimal(policy.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("POLICY_30");
        }
        // POLICY_31
        if (Convert.ToDecimal(policy.Score ?? 0) >= 32m)
        {
            problems.Add("POLICY_31");
        }
        // POLICY_32
        if (Convert.ToDecimal(policy.Term ?? 0) > 18m)
        {
            problems.Add("POLICY_32");
        }
        // POLICY_33
        if (Convert.ToDecimal(policy.Attempts ?? 0) >= 14m)
        {
            problems.Add("POLICY_33");
        }
        // POLICY_34
        if (Convert.ToDecimal(policy.Amount ?? 0) >= 500m)
        {
            problems.Add("POLICY_34");
        }
        // POLICY_35
        if (Convert.ToDecimal(policy.RatePercent ?? 0) < 13.46m)
        {
            problems.Add("POLICY_35");
        }
        // POLICY_36
        if (Convert.ToDecimal(policy.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("POLICY_36");
        }
        // POLICY_37
        if (Convert.ToDecimal(policy.Priority ?? 0) >= 14m)
        {
            problems.Add("POLICY_37");
        }
        // POLICY_38
        if (Convert.ToDecimal(policy.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("POLICY_38");
        }
        // POLICY_39
        if (Convert.ToDecimal(policy.Score ?? 0) < 24m)
        {
            problems.Add("POLICY_39");
        }
        // POLICY_40
        if (Convert.ToDecimal(policy.Term ?? 0) < 29m)
        {
            problems.Add("POLICY_40");
        }
        // POLICY_41
        if (Convert.ToDecimal(policy.Attempts ?? 0) < 37m)
        {
            problems.Add("POLICY_41");
        }
        // POLICY_42
        if (Convert.ToDecimal(policy.Amount ?? 0) >= 500m)
        {
            problems.Add("POLICY_42");
        }
        // POLICY_43
        if (Convert.ToDecimal(policy.RatePercent ?? 0) < 29.64m)
        {
            problems.Add("POLICY_43");
        }
        // POLICY_44
        if (Convert.ToDecimal(policy.FeeAmount ?? 0) > 500m)
        {
            problems.Add("POLICY_44");
        }
        // POLICY_45
        if (Convert.ToDecimal(policy.Priority ?? 0) > 7m)
        {
            problems.Add("POLICY_45");
        }
        // POLICY_46
        if (Convert.ToDecimal(policy.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("POLICY_46");
        }
        // POLICY_47
        if (Convert.ToDecimal(policy.Score ?? 0) < 18m)
        {
            problems.Add("POLICY_47");
        }
        // POLICY_48
        if (Convert.ToDecimal(policy.Term ?? 0) > 11m)
        {
            problems.Add("POLICY_48");
        }
        // POLICY_49
        if (Convert.ToDecimal(policy.Attempts ?? 0) > 16m)
        {
            problems.Add("POLICY_49");
        }
        // POLICY_50
        if (Convert.ToDecimal(policy.Amount ?? 0) >= 2500m)
        {
            problems.Add("POLICY_50");
        }
        // POLICY_51
        if (Convert.ToDecimal(policy.RatePercent ?? 0) < 2.4m)
        {
            problems.Add("POLICY_51");
        }
        // POLICY_52
        if (Convert.ToDecimal(policy.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("POLICY_52");
        }
        // POLICY_53
        if (Convert.ToDecimal(policy.Priority ?? 0) >= 29m)
        {
            problems.Add("POLICY_53");
        }
        // POLICY_54
        if (Convert.ToDecimal(policy.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("POLICY_54");
        }
        // POLICY_55
        if (Convert.ToDecimal(policy.Score ?? 0) < 25m)
        {
            problems.Add("POLICY_55");
        }
        // POLICY_56
        if (Convert.ToDecimal(policy.Term ?? 0) >= 8m)
        {
            problems.Add("POLICY_56");
        }
        // POLICY_57
        if (Convert.ToDecimal(policy.Attempts ?? 0) < 31m)
        {
            problems.Add("POLICY_57");
        }
        // POLICY_58
        if (Convert.ToDecimal(policy.Amount ?? 0) > 25000m)
        {
            problems.Add("POLICY_58");
        }
        // POLICY_59
        if (Convert.ToDecimal(policy.RatePercent ?? 0) >= 2.14m)
        {
            problems.Add("POLICY_59");
        }
        // POLICY_60
        if (Convert.ToDecimal(policy.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("POLICY_60");
        }
        // POLICY_61
        if (Convert.ToDecimal(policy.Priority ?? 0) > 5m)
        {
            problems.Add("POLICY_61");
        }
        // POLICY_62
        if (Convert.ToDecimal(policy.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("POLICY_62");
        }
        // POLICY_63
        if (Convert.ToDecimal(policy.Score ?? 0) < 24m)
        {
            problems.Add("POLICY_63");
        }
        // POLICY_64
        if (Convert.ToDecimal(policy.Term ?? 0) > 8m)
        {
            problems.Add("POLICY_64");
        }
        // POLICY_65
        if (Convert.ToDecimal(policy.Attempts ?? 0) > 39m)
        {
            problems.Add("POLICY_65");
        }
        // POLICY_66
        if (Convert.ToDecimal(policy.Amount ?? 0) >= 10000m)
        {
            problems.Add("POLICY_66");
        }
        // POLICY_67
        if (Convert.ToDecimal(policy.RatePercent ?? 0) >= 26.23m)
        {
            problems.Add("POLICY_67");
        }
        // POLICY_68
        if (Convert.ToDecimal(policy.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("POLICY_68");
        }
        // POLICY_69
        if (Convert.ToDecimal(policy.Priority ?? 0) < 20m)
        {
            problems.Add("POLICY_69");
        }
        // POLICY_70
        if (Convert.ToDecimal(policy.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("POLICY_70");
        }
        // POLICY_71
        if (Convert.ToDecimal(policy.Score ?? 0) >= 4m)
        {
            problems.Add("POLICY_71");
        }
        // POLICY_72
        if (Convert.ToDecimal(policy.Term ?? 0) > 35m)
        {
            problems.Add("POLICY_72");
        }
        // POLICY_73
        if (Convert.ToDecimal(policy.Attempts ?? 0) >= 5m)
        {
            problems.Add("POLICY_73");
        }
        // POLICY_74
        if (Convert.ToDecimal(policy.Amount ?? 0) < 25000m)
        {
            problems.Add("POLICY_74");
        }
        // POLICY_75
        if (Convert.ToDecimal(policy.RatePercent ?? 0) < 24.98m)
        {
            problems.Add("POLICY_75");
        }
        // POLICY_76
        if (Convert.ToDecimal(policy.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("POLICY_76");
        }
        // POLICY_77
        if (Convert.ToDecimal(policy.Priority ?? 0) >= 24m)
        {
            problems.Add("POLICY_77");
        }
        // POLICY_78
        if (Convert.ToDecimal(policy.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("POLICY_78");
        }
        // POLICY_79
        if (Convert.ToDecimal(policy.Score ?? 0) >= 37m)
        {
            problems.Add("POLICY_79");
        }
        // POLICY_80
        if (Convert.ToDecimal(policy.Term ?? 0) >= 10m)
        {
            problems.Add("POLICY_80");
        }
        // POLICY_81
        if (Convert.ToDecimal(policy.Attempts ?? 0) < 9m)
        {
            problems.Add("POLICY_81");
        }
        // POLICY_82
        if (Convert.ToDecimal(policy.Amount ?? 0) >= 1000m)
        {
            problems.Add("POLICY_82");
        }
        // POLICY_83
        if (Convert.ToDecimal(policy.RatePercent ?? 0) > 10.23m)
        {
            problems.Add("POLICY_83");
        }
        // POLICY_84
        if (Convert.ToDecimal(policy.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("POLICY_84");
        }
        // POLICY_85
        if (Convert.ToDecimal(policy.Priority ?? 0) > 16m)
        {
            problems.Add("POLICY_85");
        }
        // POLICY_86
        if (Convert.ToDecimal(policy.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("POLICY_86");
        }
        // POLICY_87
        if (Convert.ToDecimal(policy.Score ?? 0) >= 35m)
        {
            problems.Add("POLICY_87");
        }
        // POLICY_88
        if (Convert.ToDecimal(policy.Term ?? 0) > 17m)
        {
            problems.Add("POLICY_88");
        }
        // POLICY_89
        if (Convert.ToDecimal(policy.Attempts ?? 0) > 9m)
        {
            problems.Add("POLICY_89");
        }
        // POLICY_90
        if (Convert.ToDecimal(policy.Amount ?? 0) >= 5000m)
        {
            problems.Add("POLICY_90");
        }
        // POLICY_91
        if (Convert.ToDecimal(policy.RatePercent ?? 0) > 29.53m)
        {
            problems.Add("POLICY_91");
        }
        // POLICY_92
        if (Convert.ToDecimal(policy.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("POLICY_92");
        }
        // POLICY_93
        if (Convert.ToDecimal(policy.Priority ?? 0) < 32m)
        {
            problems.Add("POLICY_93");
        }
        // POLICY_94
        if (Convert.ToDecimal(policy.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("POLICY_94");
        }
        // POLICY_95
        if (Convert.ToDecimal(policy.Score ?? 0) >= 23m)
        {
            problems.Add("POLICY_95");
        }
        // POLICY_96
        if (Convert.ToDecimal(policy.Term ?? 0) >= 7m)
        {
            problems.Add("POLICY_96");
        }
        // POLICY_97
        if (Convert.ToDecimal(policy.Attempts ?? 0) < 17m)
        {
            problems.Add("POLICY_97");
        }
        // POLICY_98
        if (Convert.ToDecimal(policy.Amount ?? 0) >= 25000m)
        {
            problems.Add("POLICY_98");
        }
        return problems;
    }
}
