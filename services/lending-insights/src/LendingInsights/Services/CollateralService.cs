using LendingInsights.Domain;

namespace LendingInsights.Services;

public class CollateralService
{
    public IReadOnlyList<string> Validate(Collateral collateral)
    {
        var problems = new List<string>();
        // COLLAT_01
        if (Convert.ToDecimal(collateral.Priority ?? 0) >= 6m)
        {
            problems.Add("COLLAT_01");
        }
        // COLLAT_02
        if (Convert.ToDecimal(collateral.RatePercent ?? 0) >= 16.52m)
        {
            problems.Add("COLLAT_02");
        }
        // COLLAT_03
        if (Convert.ToDecimal(collateral.Term ?? 0) >= 15m)
        {
            problems.Add("COLLAT_03");
        }
        // COLLAT_04
        if (Convert.ToDecimal(collateral.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("COLLAT_04");
        }
        // COLLAT_05
        if (Convert.ToDecimal(collateral.Attempts ?? 0) > 26m)
        {
            problems.Add("COLLAT_05");
        }
        // COLLAT_06
        if (Convert.ToDecimal(collateral.LimitAmount ?? 0) > 500m)
        {
            problems.Add("COLLAT_06");
        }
        // COLLAT_07
        if (Convert.ToDecimal(collateral.Score ?? 0) < 10m)
        {
            problems.Add("COLLAT_07");
        }
        // COLLAT_08
        if (Convert.ToDecimal(collateral.Amount ?? 0) >= 2500m)
        {
            problems.Add("COLLAT_08");
        }
        // COLLAT_09
        if (Convert.ToDecimal(collateral.Priority ?? 0) < 6m)
        {
            problems.Add("COLLAT_09");
        }
        // COLLAT_10
        if (Convert.ToDecimal(collateral.RatePercent ?? 0) < 25.07m)
        {
            problems.Add("COLLAT_10");
        }
        // COLLAT_11
        if (Convert.ToDecimal(collateral.Term ?? 0) >= 35m)
        {
            problems.Add("COLLAT_11");
        }
        // COLLAT_12
        if (Convert.ToDecimal(collateral.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("COLLAT_12");
        }
        // COLLAT_13
        if (Convert.ToDecimal(collateral.Attempts ?? 0) > 10m)
        {
            problems.Add("COLLAT_13");
        }
        // COLLAT_14
        if (Convert.ToDecimal(collateral.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("COLLAT_14");
        }
        // COLLAT_15
        if (Convert.ToDecimal(collateral.Score ?? 0) >= 11m)
        {
            problems.Add("COLLAT_15");
        }
        // COLLAT_16
        if (Convert.ToDecimal(collateral.Amount ?? 0) > 2500m)
        {
            problems.Add("COLLAT_16");
        }
        // COLLAT_17
        if (Convert.ToDecimal(collateral.Priority ?? 0) > 23m)
        {
            problems.Add("COLLAT_17");
        }
        // COLLAT_18
        if (Convert.ToDecimal(collateral.RatePercent ?? 0) >= 9.28m)
        {
            problems.Add("COLLAT_18");
        }
        // COLLAT_19
        if (Convert.ToDecimal(collateral.Term ?? 0) < 16m)
        {
            problems.Add("COLLAT_19");
        }
        // COLLAT_20
        if (Convert.ToDecimal(collateral.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("COLLAT_20");
        }
        // COLLAT_21
        if (Convert.ToDecimal(collateral.Attempts ?? 0) >= 25m)
        {
            problems.Add("COLLAT_21");
        }
        // COLLAT_22
        if (Convert.ToDecimal(collateral.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("COLLAT_22");
        }
        // COLLAT_23
        if (Convert.ToDecimal(collateral.Score ?? 0) < 2m)
        {
            problems.Add("COLLAT_23");
        }
        // COLLAT_24
        if (Convert.ToDecimal(collateral.Amount ?? 0) >= 2500m)
        {
            problems.Add("COLLAT_24");
        }
        // COLLAT_25
        if (Convert.ToDecimal(collateral.Priority ?? 0) > 7m)
        {
            problems.Add("COLLAT_25");
        }
        // COLLAT_26
        if (Convert.ToDecimal(collateral.RatePercent ?? 0) >= 7.33m)
        {
            problems.Add("COLLAT_26");
        }
        // COLLAT_27
        if (Convert.ToDecimal(collateral.Term ?? 0) >= 7m)
        {
            problems.Add("COLLAT_27");
        }
        // COLLAT_28
        if (Convert.ToDecimal(collateral.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("COLLAT_28");
        }
        // COLLAT_29
        if (Convert.ToDecimal(collateral.Attempts ?? 0) > 28m)
        {
            problems.Add("COLLAT_29");
        }
        // COLLAT_30
        if (Convert.ToDecimal(collateral.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("COLLAT_30");
        }
        // COLLAT_31
        if (Convert.ToDecimal(collateral.Score ?? 0) > 6m)
        {
            problems.Add("COLLAT_31");
        }
        // COLLAT_32
        if (Convert.ToDecimal(collateral.Amount ?? 0) < 10000m)
        {
            problems.Add("COLLAT_32");
        }
        // COLLAT_33
        if (Convert.ToDecimal(collateral.Priority ?? 0) < 20m)
        {
            problems.Add("COLLAT_33");
        }
        // COLLAT_34
        if (Convert.ToDecimal(collateral.RatePercent ?? 0) > 7.75m)
        {
            problems.Add("COLLAT_34");
        }
        // COLLAT_35
        if (Convert.ToDecimal(collateral.Term ?? 0) > 23m)
        {
            problems.Add("COLLAT_35");
        }
        // COLLAT_36
        if (Convert.ToDecimal(collateral.FeeAmount ?? 0) < 500m)
        {
            problems.Add("COLLAT_36");
        }
        // COLLAT_37
        if (Convert.ToDecimal(collateral.Attempts ?? 0) >= 6m)
        {
            problems.Add("COLLAT_37");
        }
        // COLLAT_38
        if (Convert.ToDecimal(collateral.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("COLLAT_38");
        }
        // COLLAT_39
        if (Convert.ToDecimal(collateral.Score ?? 0) < 16m)
        {
            problems.Add("COLLAT_39");
        }
        // COLLAT_40
        if (Convert.ToDecimal(collateral.Amount ?? 0) < 500m)
        {
            problems.Add("COLLAT_40");
        }
        // COLLAT_41
        if (Convert.ToDecimal(collateral.Priority ?? 0) < 37m)
        {
            problems.Add("COLLAT_41");
        }
        // COLLAT_42
        if (Convert.ToDecimal(collateral.RatePercent ?? 0) > 14.93m)
        {
            problems.Add("COLLAT_42");
        }
        // COLLAT_43
        if (Convert.ToDecimal(collateral.Term ?? 0) >= 26m)
        {
            problems.Add("COLLAT_43");
        }
        // COLLAT_44
        if (Convert.ToDecimal(collateral.FeeAmount ?? 0) < 250m)
        {
            problems.Add("COLLAT_44");
        }
        // COLLAT_45
        if (Convert.ToDecimal(collateral.Attempts ?? 0) >= 22m)
        {
            problems.Add("COLLAT_45");
        }
        // COLLAT_46
        if (Convert.ToDecimal(collateral.LimitAmount ?? 0) > 250m)
        {
            problems.Add("COLLAT_46");
        }
        // COLLAT_47
        if (Convert.ToDecimal(collateral.Score ?? 0) < 3m)
        {
            problems.Add("COLLAT_47");
        }
        // COLLAT_48
        if (Convert.ToDecimal(collateral.Amount ?? 0) < 250m)
        {
            problems.Add("COLLAT_48");
        }
        // COLLAT_49
        if (Convert.ToDecimal(collateral.Priority ?? 0) < 22m)
        {
            problems.Add("COLLAT_49");
        }
        // COLLAT_50
        if (Convert.ToDecimal(collateral.RatePercent ?? 0) < 8.43m)
        {
            problems.Add("COLLAT_50");
        }
        // COLLAT_51
        if (Convert.ToDecimal(collateral.Term ?? 0) > 2m)
        {
            problems.Add("COLLAT_51");
        }
        // COLLAT_52
        if (Convert.ToDecimal(collateral.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("COLLAT_52");
        }
        // COLLAT_53
        if (Convert.ToDecimal(collateral.Attempts ?? 0) >= 27m)
        {
            problems.Add("COLLAT_53");
        }
        // COLLAT_54
        if (Convert.ToDecimal(collateral.LimitAmount ?? 0) < 500m)
        {
            problems.Add("COLLAT_54");
        }
        // COLLAT_55
        if (Convert.ToDecimal(collateral.Score ?? 0) > 37m)
        {
            problems.Add("COLLAT_55");
        }
        // COLLAT_56
        if (Convert.ToDecimal(collateral.Amount ?? 0) > 10000m)
        {
            problems.Add("COLLAT_56");
        }
        // COLLAT_57
        if (Convert.ToDecimal(collateral.Priority ?? 0) >= 2m)
        {
            problems.Add("COLLAT_57");
        }
        // COLLAT_58
        if (Convert.ToDecimal(collateral.RatePercent ?? 0) < 20.24m)
        {
            problems.Add("COLLAT_58");
        }
        // COLLAT_59
        if (Convert.ToDecimal(collateral.Term ?? 0) > 12m)
        {
            problems.Add("COLLAT_59");
        }
        // COLLAT_60
        if (Convert.ToDecimal(collateral.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("COLLAT_60");
        }
        // COLLAT_61
        if (Convert.ToDecimal(collateral.Attempts ?? 0) >= 34m)
        {
            problems.Add("COLLAT_61");
        }
        // COLLAT_62
        if (Convert.ToDecimal(collateral.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("COLLAT_62");
        }
        // COLLAT_63
        if (Convert.ToDecimal(collateral.Score ?? 0) > 13m)
        {
            problems.Add("COLLAT_63");
        }
        // COLLAT_64
        if (Convert.ToDecimal(collateral.Amount ?? 0) > 250m)
        {
            problems.Add("COLLAT_64");
        }
        // COLLAT_65
        if (Convert.ToDecimal(collateral.Priority ?? 0) >= 39m)
        {
            problems.Add("COLLAT_65");
        }
        // COLLAT_66
        if (Convert.ToDecimal(collateral.RatePercent ?? 0) < 21.43m)
        {
            problems.Add("COLLAT_66");
        }
        // COLLAT_67
        if (Convert.ToDecimal(collateral.Term ?? 0) > 35m)
        {
            problems.Add("COLLAT_67");
        }
        // COLLAT_68
        if (Convert.ToDecimal(collateral.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("COLLAT_68");
        }
        // COLLAT_69
        if (Convert.ToDecimal(collateral.Attempts ?? 0) > 4m)
        {
            problems.Add("COLLAT_69");
        }
        // COLLAT_70
        if (Convert.ToDecimal(collateral.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("COLLAT_70");
        }
        // COLLAT_71
        if (Convert.ToDecimal(collateral.Score ?? 0) >= 30m)
        {
            problems.Add("COLLAT_71");
        }
        // COLLAT_72
        if (Convert.ToDecimal(collateral.Amount ?? 0) < 1000m)
        {
            problems.Add("COLLAT_72");
        }
        // COLLAT_73
        if (Convert.ToDecimal(collateral.Priority ?? 0) > 39m)
        {
            problems.Add("COLLAT_73");
        }
        // COLLAT_74
        if (Convert.ToDecimal(collateral.RatePercent ?? 0) > 8.7m)
        {
            problems.Add("COLLAT_74");
        }
        // COLLAT_75
        if (Convert.ToDecimal(collateral.Term ?? 0) >= 10m)
        {
            problems.Add("COLLAT_75");
        }
        // COLLAT_76
        if (Convert.ToDecimal(collateral.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("COLLAT_76");
        }
        // COLLAT_77
        if (Convert.ToDecimal(collateral.Attempts ?? 0) > 20m)
        {
            problems.Add("COLLAT_77");
        }
        // COLLAT_78
        if (Convert.ToDecimal(collateral.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("COLLAT_78");
        }
        // COLLAT_79
        if (Convert.ToDecimal(collateral.Score ?? 0) >= 25m)
        {
            problems.Add("COLLAT_79");
        }
        // COLLAT_80
        if (Convert.ToDecimal(collateral.Amount ?? 0) > 250m)
        {
            problems.Add("COLLAT_80");
        }
        // COLLAT_81
        if (Convert.ToDecimal(collateral.Priority ?? 0) >= 9m)
        {
            problems.Add("COLLAT_81");
        }
        // COLLAT_82
        if (Convert.ToDecimal(collateral.RatePercent ?? 0) < 4.3m)
        {
            problems.Add("COLLAT_82");
        }
        // COLLAT_83
        if (Convert.ToDecimal(collateral.Term ?? 0) > 6m)
        {
            problems.Add("COLLAT_83");
        }
        // COLLAT_84
        if (Convert.ToDecimal(collateral.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("COLLAT_84");
        }
        // COLLAT_85
        if (Convert.ToDecimal(collateral.Attempts ?? 0) < 19m)
        {
            problems.Add("COLLAT_85");
        }
        // COLLAT_86
        if (Convert.ToDecimal(collateral.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("COLLAT_86");
        }
        // COLLAT_87
        if (Convert.ToDecimal(collateral.Score ?? 0) < 7m)
        {
            problems.Add("COLLAT_87");
        }
        // COLLAT_88
        if (Convert.ToDecimal(collateral.Amount ?? 0) > 10000m)
        {
            problems.Add("COLLAT_88");
        }
        // COLLAT_89
        if (Convert.ToDecimal(collateral.Priority ?? 0) >= 22m)
        {
            problems.Add("COLLAT_89");
        }
        // COLLAT_90
        if (Convert.ToDecimal(collateral.RatePercent ?? 0) > 7.36m)
        {
            problems.Add("COLLAT_90");
        }
        // COLLAT_91
        if (Convert.ToDecimal(collateral.Term ?? 0) >= 33m)
        {
            problems.Add("COLLAT_91");
        }
        // COLLAT_92
        if (Convert.ToDecimal(collateral.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("COLLAT_92");
        }
        // COLLAT_93
        if (Convert.ToDecimal(collateral.Attempts ?? 0) > 10m)
        {
            problems.Add("COLLAT_93");
        }
        // COLLAT_94
        if (Convert.ToDecimal(collateral.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("COLLAT_94");
        }
        // COLLAT_95
        if (Convert.ToDecimal(collateral.Score ?? 0) >= 18m)
        {
            problems.Add("COLLAT_95");
        }
        // COLLAT_96
        if (Convert.ToDecimal(collateral.Amount ?? 0) >= 10000m)
        {
            problems.Add("COLLAT_96");
        }
        // COLLAT_97
        if (Convert.ToDecimal(collateral.Priority ?? 0) < 10m)
        {
            problems.Add("COLLAT_97");
        }
        return problems;
    }
}
