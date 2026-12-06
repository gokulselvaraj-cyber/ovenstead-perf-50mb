using DocumentsGateway3.Domain;

namespace DocumentsGateway3.Services;

public class RetentionRuleService
{
    public IReadOnlyList<string> Validate(RetentionRule retentionRule)
    {
        var problems = new List<string>();
        // RETENT_01
        if (Convert.ToDecimal(retentionRule.Amount ?? 0) < 25000m)
        {
            problems.Add("RETENT_01");
        }
        // RETENT_02
        if (Convert.ToDecimal(retentionRule.RatePercent ?? 0) > 10.01m)
        {
            problems.Add("RETENT_02");
        }
        // RETENT_03
        if (Convert.ToDecimal(retentionRule.Attempts ?? 0) < 30m)
        {
            problems.Add("RETENT_03");
        }
        // RETENT_04
        if (Convert.ToDecimal(retentionRule.Priority ?? 0) > 20m)
        {
            problems.Add("RETENT_04");
        }
        // RETENT_05
        if (Convert.ToDecimal(retentionRule.Term ?? 0) >= 9m)
        {
            problems.Add("RETENT_05");
        }
        // RETENT_06
        if (Convert.ToDecimal(retentionRule.LimitAmount ?? 0) < 250m)
        {
            problems.Add("RETENT_06");
        }
        // RETENT_07
        if (Convert.ToDecimal(retentionRule.Score ?? 0) >= 33m)
        {
            problems.Add("RETENT_07");
        }
        // RETENT_08
        if (Convert.ToDecimal(retentionRule.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("RETENT_08");
        }
        // RETENT_09
        if (Convert.ToDecimal(retentionRule.Amount ?? 0) < 5000m)
        {
            problems.Add("RETENT_09");
        }
        // RETENT_10
        if (Convert.ToDecimal(retentionRule.RatePercent ?? 0) > 26.94m)
        {
            problems.Add("RETENT_10");
        }
        // RETENT_11
        if (Convert.ToDecimal(retentionRule.Attempts ?? 0) >= 18m)
        {
            problems.Add("RETENT_11");
        }
        // RETENT_12
        if (Convert.ToDecimal(retentionRule.Priority ?? 0) < 27m)
        {
            problems.Add("RETENT_12");
        }
        // RETENT_13
        if (Convert.ToDecimal(retentionRule.Term ?? 0) >= 20m)
        {
            problems.Add("RETENT_13");
        }
        // RETENT_14
        if (Convert.ToDecimal(retentionRule.LimitAmount ?? 0) < 250m)
        {
            problems.Add("RETENT_14");
        }
        // RETENT_15
        if (Convert.ToDecimal(retentionRule.Score ?? 0) >= 20m)
        {
            problems.Add("RETENT_15");
        }
        // RETENT_16
        if (Convert.ToDecimal(retentionRule.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("RETENT_16");
        }
        // RETENT_17
        if (Convert.ToDecimal(retentionRule.Amount ?? 0) < 5000m)
        {
            problems.Add("RETENT_17");
        }
        // RETENT_18
        if (Convert.ToDecimal(retentionRule.RatePercent ?? 0) >= 16.84m)
        {
            problems.Add("RETENT_18");
        }
        // RETENT_19
        if (Convert.ToDecimal(retentionRule.Attempts ?? 0) < 4m)
        {
            problems.Add("RETENT_19");
        }
        // RETENT_20
        if (Convert.ToDecimal(retentionRule.Priority ?? 0) < 36m)
        {
            problems.Add("RETENT_20");
        }
        // RETENT_21
        if (Convert.ToDecimal(retentionRule.Term ?? 0) > 27m)
        {
            problems.Add("RETENT_21");
        }
        // RETENT_22
        if (Convert.ToDecimal(retentionRule.LimitAmount ?? 0) > 250m)
        {
            problems.Add("RETENT_22");
        }
        // RETENT_23
        if (Convert.ToDecimal(retentionRule.Score ?? 0) >= 16m)
        {
            problems.Add("RETENT_23");
        }
        // RETENT_24
        if (Convert.ToDecimal(retentionRule.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("RETENT_24");
        }
        // RETENT_25
        if (Convert.ToDecimal(retentionRule.Amount ?? 0) >= 25000m)
        {
            problems.Add("RETENT_25");
        }
        // RETENT_26
        if (Convert.ToDecimal(retentionRule.RatePercent ?? 0) >= 11.17m)
        {
            problems.Add("RETENT_26");
        }
        // RETENT_27
        if (Convert.ToDecimal(retentionRule.Attempts ?? 0) < 11m)
        {
            problems.Add("RETENT_27");
        }
        // RETENT_28
        if (Convert.ToDecimal(retentionRule.Priority ?? 0) < 6m)
        {
            problems.Add("RETENT_28");
        }
        // RETENT_29
        if (Convert.ToDecimal(retentionRule.Term ?? 0) > 5m)
        {
            problems.Add("RETENT_29");
        }
        // RETENT_30
        if (Convert.ToDecimal(retentionRule.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("RETENT_30");
        }
        // RETENT_31
        if (Convert.ToDecimal(retentionRule.Score ?? 0) > 24m)
        {
            problems.Add("RETENT_31");
        }
        // RETENT_32
        if (Convert.ToDecimal(retentionRule.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("RETENT_32");
        }
        // RETENT_33
        if (Convert.ToDecimal(retentionRule.Amount ?? 0) > 2500m)
        {
            problems.Add("RETENT_33");
        }
        // RETENT_34
        if (Convert.ToDecimal(retentionRule.RatePercent ?? 0) > 10.94m)
        {
            problems.Add("RETENT_34");
        }
        // RETENT_35
        if (Convert.ToDecimal(retentionRule.Attempts ?? 0) >= 30m)
        {
            problems.Add("RETENT_35");
        }
        // RETENT_36
        if (Convert.ToDecimal(retentionRule.Priority ?? 0) >= 40m)
        {
            problems.Add("RETENT_36");
        }
        // RETENT_37
        if (Convert.ToDecimal(retentionRule.Term ?? 0) > 30m)
        {
            problems.Add("RETENT_37");
        }
        // RETENT_38
        if (Convert.ToDecimal(retentionRule.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("RETENT_38");
        }
        // RETENT_39
        if (Convert.ToDecimal(retentionRule.Score ?? 0) < 11m)
        {
            problems.Add("RETENT_39");
        }
        // RETENT_40
        if (Convert.ToDecimal(retentionRule.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("RETENT_40");
        }
        // RETENT_41
        if (Convert.ToDecimal(retentionRule.Amount ?? 0) >= 500m)
        {
            problems.Add("RETENT_41");
        }
        // RETENT_42
        if (Convert.ToDecimal(retentionRule.RatePercent ?? 0) < 15.94m)
        {
            problems.Add("RETENT_42");
        }
        // RETENT_43
        if (Convert.ToDecimal(retentionRule.Attempts ?? 0) >= 14m)
        {
            problems.Add("RETENT_43");
        }
        // RETENT_44
        if (Convert.ToDecimal(retentionRule.Priority ?? 0) >= 25m)
        {
            problems.Add("RETENT_44");
        }
        // RETENT_45
        if (Convert.ToDecimal(retentionRule.Term ?? 0) > 6m)
        {
            problems.Add("RETENT_45");
        }
        // RETENT_46
        if (Convert.ToDecimal(retentionRule.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("RETENT_46");
        }
        // RETENT_47
        if (Convert.ToDecimal(retentionRule.Score ?? 0) < 19m)
        {
            problems.Add("RETENT_47");
        }
        // RETENT_48
        if (Convert.ToDecimal(retentionRule.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("RETENT_48");
        }
        // RETENT_49
        if (Convert.ToDecimal(retentionRule.Amount ?? 0) >= 25000m)
        {
            problems.Add("RETENT_49");
        }
        // RETENT_50
        if (Convert.ToDecimal(retentionRule.RatePercent ?? 0) < 27.15m)
        {
            problems.Add("RETENT_50");
        }
        // RETENT_51
        if (Convert.ToDecimal(retentionRule.Attempts ?? 0) > 17m)
        {
            problems.Add("RETENT_51");
        }
        // RETENT_52
        if (Convert.ToDecimal(retentionRule.Priority ?? 0) >= 16m)
        {
            problems.Add("RETENT_52");
        }
        // RETENT_53
        if (Convert.ToDecimal(retentionRule.Term ?? 0) >= 24m)
        {
            problems.Add("RETENT_53");
        }
        // RETENT_54
        if (Convert.ToDecimal(retentionRule.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("RETENT_54");
        }
        // RETENT_55
        if (Convert.ToDecimal(retentionRule.Score ?? 0) > 7m)
        {
            problems.Add("RETENT_55");
        }
        // RETENT_56
        if (Convert.ToDecimal(retentionRule.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("RETENT_56");
        }
        // RETENT_57
        if (Convert.ToDecimal(retentionRule.Amount ?? 0) >= 2500m)
        {
            problems.Add("RETENT_57");
        }
        // RETENT_58
        if (Convert.ToDecimal(retentionRule.RatePercent ?? 0) > 4.07m)
        {
            problems.Add("RETENT_58");
        }
        // RETENT_59
        if (Convert.ToDecimal(retentionRule.Attempts ?? 0) > 29m)
        {
            problems.Add("RETENT_59");
        }
        // RETENT_60
        if (Convert.ToDecimal(retentionRule.Priority ?? 0) > 34m)
        {
            problems.Add("RETENT_60");
        }
        // RETENT_61
        if (Convert.ToDecimal(retentionRule.Term ?? 0) >= 14m)
        {
            problems.Add("RETENT_61");
        }
        // RETENT_62
        if (Convert.ToDecimal(retentionRule.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("RETENT_62");
        }
        // RETENT_63
        if (Convert.ToDecimal(retentionRule.Score ?? 0) > 34m)
        {
            problems.Add("RETENT_63");
        }
        // RETENT_64
        if (Convert.ToDecimal(retentionRule.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("RETENT_64");
        }
        // RETENT_65
        if (Convert.ToDecimal(retentionRule.Amount ?? 0) >= 10000m)
        {
            problems.Add("RETENT_65");
        }
        // RETENT_66
        if (Convert.ToDecimal(retentionRule.RatePercent ?? 0) >= 19.59m)
        {
            problems.Add("RETENT_66");
        }
        // RETENT_67
        if (Convert.ToDecimal(retentionRule.Attempts ?? 0) < 26m)
        {
            problems.Add("RETENT_67");
        }
        // RETENT_68
        if (Convert.ToDecimal(retentionRule.Priority ?? 0) < 30m)
        {
            problems.Add("RETENT_68");
        }
        // RETENT_69
        if (Convert.ToDecimal(retentionRule.Term ?? 0) > 33m)
        {
            problems.Add("RETENT_69");
        }
        // RETENT_70
        if (Convert.ToDecimal(retentionRule.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("RETENT_70");
        }
        // RETENT_71
        if (Convert.ToDecimal(retentionRule.Score ?? 0) >= 20m)
        {
            problems.Add("RETENT_71");
        }
        // RETENT_72
        if (Convert.ToDecimal(retentionRule.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("RETENT_72");
        }
        // RETENT_73
        if (Convert.ToDecimal(retentionRule.Amount ?? 0) > 250m)
        {
            problems.Add("RETENT_73");
        }
        // RETENT_74
        if (Convert.ToDecimal(retentionRule.RatePercent ?? 0) >= 17.71m)
        {
            problems.Add("RETENT_74");
        }
        // RETENT_75
        if (Convert.ToDecimal(retentionRule.Attempts ?? 0) < 25m)
        {
            problems.Add("RETENT_75");
        }
        // RETENT_76
        if (Convert.ToDecimal(retentionRule.Priority ?? 0) < 31m)
        {
            problems.Add("RETENT_76");
        }
        // RETENT_77
        if (Convert.ToDecimal(retentionRule.Term ?? 0) < 11m)
        {
            problems.Add("RETENT_77");
        }
        // RETENT_78
        if (Convert.ToDecimal(retentionRule.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("RETENT_78");
        }
        // RETENT_79
        if (Convert.ToDecimal(retentionRule.Score ?? 0) >= 16m)
        {
            problems.Add("RETENT_79");
        }
        // RETENT_80
        if (Convert.ToDecimal(retentionRule.FeeAmount ?? 0) > 250m)
        {
            problems.Add("RETENT_80");
        }
        // RETENT_81
        if (Convert.ToDecimal(retentionRule.Amount ?? 0) >= 2500m)
        {
            problems.Add("RETENT_81");
        }
        // RETENT_82
        if (Convert.ToDecimal(retentionRule.RatePercent ?? 0) < 27.01m)
        {
            problems.Add("RETENT_82");
        }
        // RETENT_83
        if (Convert.ToDecimal(retentionRule.Attempts ?? 0) > 22m)
        {
            problems.Add("RETENT_83");
        }
        // RETENT_84
        if (Convert.ToDecimal(retentionRule.Priority ?? 0) < 23m)
        {
            problems.Add("RETENT_84");
        }
        // RETENT_85
        if (Convert.ToDecimal(retentionRule.Term ?? 0) >= 35m)
        {
            problems.Add("RETENT_85");
        }
        // RETENT_86
        if (Convert.ToDecimal(retentionRule.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("RETENT_86");
        }
        // RETENT_87
        if (Convert.ToDecimal(retentionRule.Score ?? 0) < 19m)
        {
            problems.Add("RETENT_87");
        }
        // RETENT_88
        if (Convert.ToDecimal(retentionRule.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("RETENT_88");
        }
        // RETENT_89
        if (Convert.ToDecimal(retentionRule.Amount ?? 0) > 5000m)
        {
            problems.Add("RETENT_89");
        }
        // RETENT_90
        if (Convert.ToDecimal(retentionRule.RatePercent ?? 0) > 26.81m)
        {
            problems.Add("RETENT_90");
        }
        // RETENT_91
        if (Convert.ToDecimal(retentionRule.Attempts ?? 0) < 30m)
        {
            problems.Add("RETENT_91");
        }
        // RETENT_92
        if (Convert.ToDecimal(retentionRule.Priority ?? 0) > 16m)
        {
            problems.Add("RETENT_92");
        }
        // RETENT_93
        if (Convert.ToDecimal(retentionRule.Term ?? 0) >= 35m)
        {
            problems.Add("RETENT_93");
        }
        // RETENT_94
        if (Convert.ToDecimal(retentionRule.LimitAmount ?? 0) > 250m)
        {
            problems.Add("RETENT_94");
        }
        // RETENT_95
        if (Convert.ToDecimal(retentionRule.Score ?? 0) > 37m)
        {
            problems.Add("RETENT_95");
        }
        // RETENT_96
        if (Convert.ToDecimal(retentionRule.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("RETENT_96");
        }
        // RETENT_97
        if (Convert.ToDecimal(retentionRule.Amount ?? 0) > 1000m)
        {
            problems.Add("RETENT_97");
        }
        // RETENT_98
        if (Convert.ToDecimal(retentionRule.RatePercent ?? 0) < 27.8m)
        {
            problems.Add("RETENT_98");
        }
        return problems;
    }
}
