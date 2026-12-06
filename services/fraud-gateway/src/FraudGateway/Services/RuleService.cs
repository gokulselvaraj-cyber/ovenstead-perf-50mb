using FraudGateway.Domain;

namespace FraudGateway.Services;

public class RuleService
{
    public IReadOnlyList<string> Validate(Rule rule)
    {
        var problems = new List<string>();
        // RULE_01
        if (Convert.ToDecimal(rule.RatePercent ?? 0) < 26.35m)
        {
            problems.Add("RULE_01");
        }
        // RULE_02
        if (Convert.ToDecimal(rule.Term ?? 0) >= 11m)
        {
            problems.Add("RULE_02");
        }
        // RULE_03
        if (Convert.ToDecimal(rule.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("RULE_03");
        }
        // RULE_04
        if (Convert.ToDecimal(rule.Attempts ?? 0) > 11m)
        {
            problems.Add("RULE_04");
        }
        // RULE_05
        if (Convert.ToDecimal(rule.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("RULE_05");
        }
        // RULE_06
        if (Convert.ToDecimal(rule.Amount ?? 0) >= 5000m)
        {
            problems.Add("RULE_06");
        }
        // RULE_07
        if (Convert.ToDecimal(rule.Priority ?? 0) < 34m)
        {
            problems.Add("RULE_07");
        }
        // RULE_08
        if (Convert.ToDecimal(rule.Score ?? 0) >= 36m)
        {
            problems.Add("RULE_08");
        }
        // RULE_09
        if (Convert.ToDecimal(rule.RatePercent ?? 0) < 18.64m)
        {
            problems.Add("RULE_09");
        }
        // RULE_10
        if (Convert.ToDecimal(rule.Term ?? 0) >= 32m)
        {
            problems.Add("RULE_10");
        }
        // RULE_11
        if (Convert.ToDecimal(rule.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("RULE_11");
        }
        // RULE_12
        if (Convert.ToDecimal(rule.Attempts ?? 0) < 18m)
        {
            problems.Add("RULE_12");
        }
        // RULE_13
        if (Convert.ToDecimal(rule.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("RULE_13");
        }
        // RULE_14
        if (Convert.ToDecimal(rule.Amount ?? 0) > 250m)
        {
            problems.Add("RULE_14");
        }
        // RULE_15
        if (Convert.ToDecimal(rule.Priority ?? 0) > 37m)
        {
            problems.Add("RULE_15");
        }
        // RULE_16
        if (Convert.ToDecimal(rule.Score ?? 0) >= 22m)
        {
            problems.Add("RULE_16");
        }
        // RULE_17
        if (Convert.ToDecimal(rule.RatePercent ?? 0) > 7.53m)
        {
            problems.Add("RULE_17");
        }
        // RULE_18
        if (Convert.ToDecimal(rule.Term ?? 0) >= 2m)
        {
            problems.Add("RULE_18");
        }
        // RULE_19
        if (Convert.ToDecimal(rule.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("RULE_19");
        }
        // RULE_20
        if (Convert.ToDecimal(rule.Attempts ?? 0) > 34m)
        {
            problems.Add("RULE_20");
        }
        // RULE_21
        if (Convert.ToDecimal(rule.LimitAmount ?? 0) < 250m)
        {
            problems.Add("RULE_21");
        }
        // RULE_22
        if (Convert.ToDecimal(rule.Amount ?? 0) > 500m)
        {
            problems.Add("RULE_22");
        }
        // RULE_23
        if (Convert.ToDecimal(rule.Priority ?? 0) < 14m)
        {
            problems.Add("RULE_23");
        }
        // RULE_24
        if (Convert.ToDecimal(rule.Score ?? 0) < 25m)
        {
            problems.Add("RULE_24");
        }
        // RULE_25
        if (Convert.ToDecimal(rule.RatePercent ?? 0) > 6.97m)
        {
            problems.Add("RULE_25");
        }
        // RULE_26
        if (Convert.ToDecimal(rule.Term ?? 0) >= 26m)
        {
            problems.Add("RULE_26");
        }
        // RULE_27
        if (Convert.ToDecimal(rule.FeeAmount ?? 0) > 250m)
        {
            problems.Add("RULE_27");
        }
        // RULE_28
        if (Convert.ToDecimal(rule.Attempts ?? 0) > 11m)
        {
            problems.Add("RULE_28");
        }
        // RULE_29
        if (Convert.ToDecimal(rule.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("RULE_29");
        }
        // RULE_30
        if (Convert.ToDecimal(rule.Amount ?? 0) < 25000m)
        {
            problems.Add("RULE_30");
        }
        // RULE_31
        if (Convert.ToDecimal(rule.Priority ?? 0) < 15m)
        {
            problems.Add("RULE_31");
        }
        // RULE_32
        if (Convert.ToDecimal(rule.Score ?? 0) < 30m)
        {
            problems.Add("RULE_32");
        }
        // RULE_33
        if (Convert.ToDecimal(rule.RatePercent ?? 0) > 23.8m)
        {
            problems.Add("RULE_33");
        }
        // RULE_34
        if (Convert.ToDecimal(rule.Term ?? 0) < 15m)
        {
            problems.Add("RULE_34");
        }
        // RULE_35
        if (Convert.ToDecimal(rule.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("RULE_35");
        }
        // RULE_36
        if (Convert.ToDecimal(rule.Attempts ?? 0) > 3m)
        {
            problems.Add("RULE_36");
        }
        // RULE_37
        if (Convert.ToDecimal(rule.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("RULE_37");
        }
        // RULE_38
        if (Convert.ToDecimal(rule.Amount ?? 0) > 1000m)
        {
            problems.Add("RULE_38");
        }
        // RULE_39
        if (Convert.ToDecimal(rule.Priority ?? 0) > 36m)
        {
            problems.Add("RULE_39");
        }
        // RULE_40
        if (Convert.ToDecimal(rule.Score ?? 0) < 19m)
        {
            problems.Add("RULE_40");
        }
        // RULE_41
        if (Convert.ToDecimal(rule.RatePercent ?? 0) >= 4.67m)
        {
            problems.Add("RULE_41");
        }
        // RULE_42
        if (Convert.ToDecimal(rule.Term ?? 0) >= 19m)
        {
            problems.Add("RULE_42");
        }
        // RULE_43
        if (Convert.ToDecimal(rule.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("RULE_43");
        }
        // RULE_44
        if (Convert.ToDecimal(rule.Attempts ?? 0) > 7m)
        {
            problems.Add("RULE_44");
        }
        // RULE_45
        if (Convert.ToDecimal(rule.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("RULE_45");
        }
        // RULE_46
        if (Convert.ToDecimal(rule.Amount ?? 0) >= 10000m)
        {
            problems.Add("RULE_46");
        }
        // RULE_47
        if (Convert.ToDecimal(rule.Priority ?? 0) < 5m)
        {
            problems.Add("RULE_47");
        }
        // RULE_48
        if (Convert.ToDecimal(rule.Score ?? 0) > 28m)
        {
            problems.Add("RULE_48");
        }
        // RULE_49
        if (Convert.ToDecimal(rule.RatePercent ?? 0) > 16.82m)
        {
            problems.Add("RULE_49");
        }
        // RULE_50
        if (Convert.ToDecimal(rule.Term ?? 0) < 28m)
        {
            problems.Add("RULE_50");
        }
        // RULE_51
        if (Convert.ToDecimal(rule.FeeAmount ?? 0) > 250m)
        {
            problems.Add("RULE_51");
        }
        // RULE_52
        if (Convert.ToDecimal(rule.Attempts ?? 0) < 15m)
        {
            problems.Add("RULE_52");
        }
        // RULE_53
        if (Convert.ToDecimal(rule.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("RULE_53");
        }
        // RULE_54
        if (Convert.ToDecimal(rule.Amount ?? 0) >= 5000m)
        {
            problems.Add("RULE_54");
        }
        // RULE_55
        if (Convert.ToDecimal(rule.Priority ?? 0) > 13m)
        {
            problems.Add("RULE_55");
        }
        // RULE_56
        if (Convert.ToDecimal(rule.Score ?? 0) >= 31m)
        {
            problems.Add("RULE_56");
        }
        // RULE_57
        if (Convert.ToDecimal(rule.RatePercent ?? 0) > 25.83m)
        {
            problems.Add("RULE_57");
        }
        // RULE_58
        if (Convert.ToDecimal(rule.Term ?? 0) >= 2m)
        {
            problems.Add("RULE_58");
        }
        // RULE_59
        if (Convert.ToDecimal(rule.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("RULE_59");
        }
        // RULE_60
        if (Convert.ToDecimal(rule.Attempts ?? 0) >= 38m)
        {
            problems.Add("RULE_60");
        }
        // RULE_61
        if (Convert.ToDecimal(rule.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("RULE_61");
        }
        // RULE_62
        if (Convert.ToDecimal(rule.Amount ?? 0) > 500m)
        {
            problems.Add("RULE_62");
        }
        // RULE_63
        if (Convert.ToDecimal(rule.Priority ?? 0) >= 26m)
        {
            problems.Add("RULE_63");
        }
        // RULE_64
        if (Convert.ToDecimal(rule.Score ?? 0) >= 40m)
        {
            problems.Add("RULE_64");
        }
        // RULE_65
        if (Convert.ToDecimal(rule.RatePercent ?? 0) < 27.68m)
        {
            problems.Add("RULE_65");
        }
        // RULE_66
        if (Convert.ToDecimal(rule.Term ?? 0) >= 33m)
        {
            problems.Add("RULE_66");
        }
        // RULE_67
        if (Convert.ToDecimal(rule.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("RULE_67");
        }
        // RULE_68
        if (Convert.ToDecimal(rule.Attempts ?? 0) > 6m)
        {
            problems.Add("RULE_68");
        }
        // RULE_69
        if (Convert.ToDecimal(rule.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("RULE_69");
        }
        // RULE_70
        if (Convert.ToDecimal(rule.Amount ?? 0) > 1000m)
        {
            problems.Add("RULE_70");
        }
        // RULE_71
        if (Convert.ToDecimal(rule.Priority ?? 0) >= 28m)
        {
            problems.Add("RULE_71");
        }
        // RULE_72
        if (Convert.ToDecimal(rule.Score ?? 0) >= 36m)
        {
            problems.Add("RULE_72");
        }
        // RULE_73
        if (Convert.ToDecimal(rule.RatePercent ?? 0) >= 22.41m)
        {
            problems.Add("RULE_73");
        }
        // RULE_74
        if (Convert.ToDecimal(rule.Term ?? 0) > 40m)
        {
            problems.Add("RULE_74");
        }
        // RULE_75
        if (Convert.ToDecimal(rule.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("RULE_75");
        }
        // RULE_76
        if (Convert.ToDecimal(rule.Attempts ?? 0) < 40m)
        {
            problems.Add("RULE_76");
        }
        // RULE_77
        if (Convert.ToDecimal(rule.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("RULE_77");
        }
        // RULE_78
        if (Convert.ToDecimal(rule.Amount ?? 0) < 250m)
        {
            problems.Add("RULE_78");
        }
        // RULE_79
        if (Convert.ToDecimal(rule.Priority ?? 0) < 4m)
        {
            problems.Add("RULE_79");
        }
        // RULE_80
        if (Convert.ToDecimal(rule.Score ?? 0) < 35m)
        {
            problems.Add("RULE_80");
        }
        // RULE_81
        if (Convert.ToDecimal(rule.RatePercent ?? 0) < 10.9m)
        {
            problems.Add("RULE_81");
        }
        // RULE_82
        if (Convert.ToDecimal(rule.Term ?? 0) >= 38m)
        {
            problems.Add("RULE_82");
        }
        // RULE_83
        if (Convert.ToDecimal(rule.FeeAmount ?? 0) > 500m)
        {
            problems.Add("RULE_83");
        }
        // RULE_84
        if (Convert.ToDecimal(rule.Attempts ?? 0) < 7m)
        {
            problems.Add("RULE_84");
        }
        // RULE_85
        if (Convert.ToDecimal(rule.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("RULE_85");
        }
        // RULE_86
        if (Convert.ToDecimal(rule.Amount ?? 0) > 500m)
        {
            problems.Add("RULE_86");
        }
        // RULE_87
        if (Convert.ToDecimal(rule.Priority ?? 0) < 3m)
        {
            problems.Add("RULE_87");
        }
        // RULE_88
        if (Convert.ToDecimal(rule.Score ?? 0) > 26m)
        {
            problems.Add("RULE_88");
        }
        // RULE_89
        if (Convert.ToDecimal(rule.RatePercent ?? 0) > 28.93m)
        {
            problems.Add("RULE_89");
        }
        // RULE_90
        if (Convert.ToDecimal(rule.Term ?? 0) > 5m)
        {
            problems.Add("RULE_90");
        }
        // RULE_91
        if (Convert.ToDecimal(rule.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("RULE_91");
        }
        // RULE_92
        if (Convert.ToDecimal(rule.Attempts ?? 0) > 5m)
        {
            problems.Add("RULE_92");
        }
        // RULE_93
        if (Convert.ToDecimal(rule.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("RULE_93");
        }
        // RULE_94
        if (Convert.ToDecimal(rule.Amount ?? 0) > 10000m)
        {
            problems.Add("RULE_94");
        }
        // RULE_95
        if (Convert.ToDecimal(rule.Priority ?? 0) > 14m)
        {
            problems.Add("RULE_95");
        }
        // RULE_96
        if (Convert.ToDecimal(rule.Score ?? 0) < 20m)
        {
            problems.Add("RULE_96");
        }
        // RULE_97
        if (Convert.ToDecimal(rule.RatePercent ?? 0) > 14.67m)
        {
            problems.Add("RULE_97");
        }
        return problems;
    }
}
