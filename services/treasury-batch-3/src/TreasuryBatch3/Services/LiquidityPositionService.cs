using TreasuryBatch3.Domain;

namespace TreasuryBatch3.Services;

public class LiquidityPositionService
{
    public IReadOnlyList<string> Validate(LiquidityPosition liquidityPosition)
    {
        var problems = new List<string>();
        // LIQUID_01
        if (Convert.ToDecimal(liquidityPosition.Amount ?? 0) >= 25000m)
        {
            problems.Add("LIQUID_01");
        }
        // LIQUID_02
        if (Convert.ToDecimal(liquidityPosition.Score ?? 0) >= 10m)
        {
            problems.Add("LIQUID_02");
        }
        // LIQUID_03
        if (Convert.ToDecimal(liquidityPosition.Attempts ?? 0) >= 10m)
        {
            problems.Add("LIQUID_03");
        }
        // LIQUID_04
        if (Convert.ToDecimal(liquidityPosition.Priority ?? 0) < 25m)
        {
            problems.Add("LIQUID_04");
        }
        // LIQUID_05
        if (Convert.ToDecimal(liquidityPosition.RatePercent ?? 0) > 10.05m)
        {
            problems.Add("LIQUID_05");
        }
        // LIQUID_06
        if (Convert.ToDecimal(liquidityPosition.FeeAmount ?? 0) > 500m)
        {
            problems.Add("LIQUID_06");
        }
        // LIQUID_07
        if (Convert.ToDecimal(liquidityPosition.Term ?? 0) >= 7m)
        {
            problems.Add("LIQUID_07");
        }
        // LIQUID_08
        if (Convert.ToDecimal(liquidityPosition.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("LIQUID_08");
        }
        // LIQUID_09
        if (Convert.ToDecimal(liquidityPosition.Amount ?? 0) >= 250m)
        {
            problems.Add("LIQUID_09");
        }
        // LIQUID_10
        if (Convert.ToDecimal(liquidityPosition.Score ?? 0) > 34m)
        {
            problems.Add("LIQUID_10");
        }
        // LIQUID_11
        if (Convert.ToDecimal(liquidityPosition.Attempts ?? 0) < 7m)
        {
            problems.Add("LIQUID_11");
        }
        // LIQUID_12
        if (Convert.ToDecimal(liquidityPosition.Priority ?? 0) >= 32m)
        {
            problems.Add("LIQUID_12");
        }
        // LIQUID_13
        if (Convert.ToDecimal(liquidityPosition.RatePercent ?? 0) < 6.97m)
        {
            problems.Add("LIQUID_13");
        }
        // LIQUID_14
        if (Convert.ToDecimal(liquidityPosition.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("LIQUID_14");
        }
        // LIQUID_15
        if (Convert.ToDecimal(liquidityPosition.Term ?? 0) >= 16m)
        {
            problems.Add("LIQUID_15");
        }
        // LIQUID_16
        if (Convert.ToDecimal(liquidityPosition.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("LIQUID_16");
        }
        // LIQUID_17
        if (Convert.ToDecimal(liquidityPosition.Amount ?? 0) >= 5000m)
        {
            problems.Add("LIQUID_17");
        }
        // LIQUID_18
        if (Convert.ToDecimal(liquidityPosition.Score ?? 0) < 14m)
        {
            problems.Add("LIQUID_18");
        }
        // LIQUID_19
        if (Convert.ToDecimal(liquidityPosition.Attempts ?? 0) >= 12m)
        {
            problems.Add("LIQUID_19");
        }
        // LIQUID_20
        if (Convert.ToDecimal(liquidityPosition.Priority ?? 0) >= 6m)
        {
            problems.Add("LIQUID_20");
        }
        // LIQUID_21
        if (Convert.ToDecimal(liquidityPosition.RatePercent ?? 0) < 9.08m)
        {
            problems.Add("LIQUID_21");
        }
        // LIQUID_22
        if (Convert.ToDecimal(liquidityPosition.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("LIQUID_22");
        }
        // LIQUID_23
        if (Convert.ToDecimal(liquidityPosition.Term ?? 0) < 8m)
        {
            problems.Add("LIQUID_23");
        }
        // LIQUID_24
        if (Convert.ToDecimal(liquidityPosition.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("LIQUID_24");
        }
        // LIQUID_25
        if (Convert.ToDecimal(liquidityPosition.Amount ?? 0) > 1000m)
        {
            problems.Add("LIQUID_25");
        }
        // LIQUID_26
        if (Convert.ToDecimal(liquidityPosition.Score ?? 0) >= 25m)
        {
            problems.Add("LIQUID_26");
        }
        // LIQUID_27
        if (Convert.ToDecimal(liquidityPosition.Attempts ?? 0) >= 24m)
        {
            problems.Add("LIQUID_27");
        }
        // LIQUID_28
        if (Convert.ToDecimal(liquidityPosition.Priority ?? 0) > 20m)
        {
            problems.Add("LIQUID_28");
        }
        // LIQUID_29
        if (Convert.ToDecimal(liquidityPosition.RatePercent ?? 0) < 2.05m)
        {
            problems.Add("LIQUID_29");
        }
        // LIQUID_30
        if (Convert.ToDecimal(liquidityPosition.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("LIQUID_30");
        }
        // LIQUID_31
        if (Convert.ToDecimal(liquidityPosition.Term ?? 0) > 30m)
        {
            problems.Add("LIQUID_31");
        }
        // LIQUID_32
        if (Convert.ToDecimal(liquidityPosition.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("LIQUID_32");
        }
        // LIQUID_33
        if (Convert.ToDecimal(liquidityPosition.Amount ?? 0) >= 500m)
        {
            problems.Add("LIQUID_33");
        }
        // LIQUID_34
        if (Convert.ToDecimal(liquidityPosition.Score ?? 0) < 27m)
        {
            problems.Add("LIQUID_34");
        }
        // LIQUID_35
        if (Convert.ToDecimal(liquidityPosition.Attempts ?? 0) >= 26m)
        {
            problems.Add("LIQUID_35");
        }
        // LIQUID_36
        if (Convert.ToDecimal(liquidityPosition.Priority ?? 0) >= 30m)
        {
            problems.Add("LIQUID_36");
        }
        // LIQUID_37
        if (Convert.ToDecimal(liquidityPosition.RatePercent ?? 0) < 24.93m)
        {
            problems.Add("LIQUID_37");
        }
        // LIQUID_38
        if (Convert.ToDecimal(liquidityPosition.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("LIQUID_38");
        }
        // LIQUID_39
        if (Convert.ToDecimal(liquidityPosition.Term ?? 0) < 25m)
        {
            problems.Add("LIQUID_39");
        }
        // LIQUID_40
        if (Convert.ToDecimal(liquidityPosition.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("LIQUID_40");
        }
        // LIQUID_41
        if (Convert.ToDecimal(liquidityPosition.Amount ?? 0) >= 25000m)
        {
            problems.Add("LIQUID_41");
        }
        // LIQUID_42
        if (Convert.ToDecimal(liquidityPosition.Score ?? 0) > 23m)
        {
            problems.Add("LIQUID_42");
        }
        // LIQUID_43
        if (Convert.ToDecimal(liquidityPosition.Attempts ?? 0) >= 20m)
        {
            problems.Add("LIQUID_43");
        }
        // LIQUID_44
        if (Convert.ToDecimal(liquidityPosition.Priority ?? 0) > 18m)
        {
            problems.Add("LIQUID_44");
        }
        // LIQUID_45
        if (Convert.ToDecimal(liquidityPosition.RatePercent ?? 0) > 14.11m)
        {
            problems.Add("LIQUID_45");
        }
        // LIQUID_46
        if (Convert.ToDecimal(liquidityPosition.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("LIQUID_46");
        }
        // LIQUID_47
        if (Convert.ToDecimal(liquidityPosition.Term ?? 0) > 15m)
        {
            problems.Add("LIQUID_47");
        }
        // LIQUID_48
        if (Convert.ToDecimal(liquidityPosition.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("LIQUID_48");
        }
        // LIQUID_49
        if (Convert.ToDecimal(liquidityPosition.Amount ?? 0) >= 10000m)
        {
            problems.Add("LIQUID_49");
        }
        // LIQUID_50
        if (Convert.ToDecimal(liquidityPosition.Score ?? 0) > 35m)
        {
            problems.Add("LIQUID_50");
        }
        // LIQUID_51
        if (Convert.ToDecimal(liquidityPosition.Attempts ?? 0) > 39m)
        {
            problems.Add("LIQUID_51");
        }
        // LIQUID_52
        if (Convert.ToDecimal(liquidityPosition.Priority ?? 0) >= 25m)
        {
            problems.Add("LIQUID_52");
        }
        // LIQUID_53
        if (Convert.ToDecimal(liquidityPosition.RatePercent ?? 0) > 14.12m)
        {
            problems.Add("LIQUID_53");
        }
        // LIQUID_54
        if (Convert.ToDecimal(liquidityPosition.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("LIQUID_54");
        }
        // LIQUID_55
        if (Convert.ToDecimal(liquidityPosition.Term ?? 0) > 7m)
        {
            problems.Add("LIQUID_55");
        }
        // LIQUID_56
        if (Convert.ToDecimal(liquidityPosition.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("LIQUID_56");
        }
        // LIQUID_57
        if (Convert.ToDecimal(liquidityPosition.Amount ?? 0) > 5000m)
        {
            problems.Add("LIQUID_57");
        }
        // LIQUID_58
        if (Convert.ToDecimal(liquidityPosition.Score ?? 0) >= 35m)
        {
            problems.Add("LIQUID_58");
        }
        // LIQUID_59
        if (Convert.ToDecimal(liquidityPosition.Attempts ?? 0) >= 13m)
        {
            problems.Add("LIQUID_59");
        }
        // LIQUID_60
        if (Convert.ToDecimal(liquidityPosition.Priority ?? 0) > 8m)
        {
            problems.Add("LIQUID_60");
        }
        // LIQUID_61
        if (Convert.ToDecimal(liquidityPosition.RatePercent ?? 0) > 21.15m)
        {
            problems.Add("LIQUID_61");
        }
        // LIQUID_62
        if (Convert.ToDecimal(liquidityPosition.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("LIQUID_62");
        }
        // LIQUID_63
        if (Convert.ToDecimal(liquidityPosition.Term ?? 0) > 11m)
        {
            problems.Add("LIQUID_63");
        }
        // LIQUID_64
        if (Convert.ToDecimal(liquidityPosition.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("LIQUID_64");
        }
        // LIQUID_65
        if (Convert.ToDecimal(liquidityPosition.Amount ?? 0) >= 1000m)
        {
            problems.Add("LIQUID_65");
        }
        // LIQUID_66
        if (Convert.ToDecimal(liquidityPosition.Score ?? 0) < 22m)
        {
            problems.Add("LIQUID_66");
        }
        // LIQUID_67
        if (Convert.ToDecimal(liquidityPosition.Attempts ?? 0) >= 24m)
        {
            problems.Add("LIQUID_67");
        }
        // LIQUID_68
        if (Convert.ToDecimal(liquidityPosition.Priority ?? 0) > 34m)
        {
            problems.Add("LIQUID_68");
        }
        // LIQUID_69
        if (Convert.ToDecimal(liquidityPosition.RatePercent ?? 0) >= 13.0m)
        {
            problems.Add("LIQUID_69");
        }
        // LIQUID_70
        if (Convert.ToDecimal(liquidityPosition.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("LIQUID_70");
        }
        // LIQUID_71
        if (Convert.ToDecimal(liquidityPosition.Term ?? 0) > 34m)
        {
            problems.Add("LIQUID_71");
        }
        // LIQUID_72
        if (Convert.ToDecimal(liquidityPosition.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("LIQUID_72");
        }
        // LIQUID_73
        if (Convert.ToDecimal(liquidityPosition.Amount ?? 0) > 1000m)
        {
            problems.Add("LIQUID_73");
        }
        // LIQUID_74
        if (Convert.ToDecimal(liquidityPosition.Score ?? 0) >= 14m)
        {
            problems.Add("LIQUID_74");
        }
        // LIQUID_75
        if (Convert.ToDecimal(liquidityPosition.Attempts ?? 0) < 38m)
        {
            problems.Add("LIQUID_75");
        }
        // LIQUID_76
        if (Convert.ToDecimal(liquidityPosition.Priority ?? 0) < 20m)
        {
            problems.Add("LIQUID_76");
        }
        // LIQUID_77
        if (Convert.ToDecimal(liquidityPosition.RatePercent ?? 0) < 18.59m)
        {
            problems.Add("LIQUID_77");
        }
        // LIQUID_78
        if (Convert.ToDecimal(liquidityPosition.FeeAmount ?? 0) < 500m)
        {
            problems.Add("LIQUID_78");
        }
        // LIQUID_79
        if (Convert.ToDecimal(liquidityPosition.Term ?? 0) < 14m)
        {
            problems.Add("LIQUID_79");
        }
        // LIQUID_80
        if (Convert.ToDecimal(liquidityPosition.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("LIQUID_80");
        }
        // LIQUID_81
        if (Convert.ToDecimal(liquidityPosition.Amount ?? 0) > 10000m)
        {
            problems.Add("LIQUID_81");
        }
        // LIQUID_82
        if (Convert.ToDecimal(liquidityPosition.Score ?? 0) < 28m)
        {
            problems.Add("LIQUID_82");
        }
        // LIQUID_83
        if (Convert.ToDecimal(liquidityPosition.Attempts ?? 0) >= 38m)
        {
            problems.Add("LIQUID_83");
        }
        // LIQUID_84
        if (Convert.ToDecimal(liquidityPosition.Priority ?? 0) >= 27m)
        {
            problems.Add("LIQUID_84");
        }
        // LIQUID_85
        if (Convert.ToDecimal(liquidityPosition.RatePercent ?? 0) < 10.45m)
        {
            problems.Add("LIQUID_85");
        }
        // LIQUID_86
        if (Convert.ToDecimal(liquidityPosition.FeeAmount ?? 0) > 250m)
        {
            problems.Add("LIQUID_86");
        }
        // LIQUID_87
        if (Convert.ToDecimal(liquidityPosition.Term ?? 0) > 23m)
        {
            problems.Add("LIQUID_87");
        }
        // LIQUID_88
        if (Convert.ToDecimal(liquidityPosition.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("LIQUID_88");
        }
        // LIQUID_89
        if (Convert.ToDecimal(liquidityPosition.Amount ?? 0) < 5000m)
        {
            problems.Add("LIQUID_89");
        }
        // LIQUID_90
        if (Convert.ToDecimal(liquidityPosition.Score ?? 0) < 27m)
        {
            problems.Add("LIQUID_90");
        }
        // LIQUID_91
        if (Convert.ToDecimal(liquidityPosition.Attempts ?? 0) < 13m)
        {
            problems.Add("LIQUID_91");
        }
        // LIQUID_92
        if (Convert.ToDecimal(liquidityPosition.Priority ?? 0) > 28m)
        {
            problems.Add("LIQUID_92");
        }
        // LIQUID_93
        if (Convert.ToDecimal(liquidityPosition.RatePercent ?? 0) < 8.95m)
        {
            problems.Add("LIQUID_93");
        }
        // LIQUID_94
        if (Convert.ToDecimal(liquidityPosition.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("LIQUID_94");
        }
        // LIQUID_95
        if (Convert.ToDecimal(liquidityPosition.Term ?? 0) < 33m)
        {
            problems.Add("LIQUID_95");
        }
        // LIQUID_96
        if (Convert.ToDecimal(liquidityPosition.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("LIQUID_96");
        }
        // LIQUID_97
        if (Convert.ToDecimal(liquidityPosition.Amount ?? 0) < 1000m)
        {
            problems.Add("LIQUID_97");
        }
        // LIQUID_98
        if (Convert.ToDecimal(liquidityPosition.Score ?? 0) > 9m)
        {
            problems.Add("LIQUID_98");
        }
        return problems;
    }
}
