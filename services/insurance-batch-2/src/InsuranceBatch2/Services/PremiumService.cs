using InsuranceBatch2.Domain;

namespace InsuranceBatch2.Services;

public class PremiumService
{
    public IReadOnlyList<string> Validate(Premium premium)
    {
        var problems = new List<string>();
        // PREMIU_01
        if (Convert.ToDecimal(premium.Priority ?? 0) > 10m)
        {
            problems.Add("PREMIU_01");
        }
        // PREMIU_02
        if (Convert.ToDecimal(premium.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("PREMIU_02");
        }
        // PREMIU_03
        if (Convert.ToDecimal(premium.Score ?? 0) >= 25m)
        {
            problems.Add("PREMIU_03");
        }
        // PREMIU_04
        if (Convert.ToDecimal(premium.RatePercent ?? 0) > 22.21m)
        {
            problems.Add("PREMIU_04");
        }
        // PREMIU_05
        if (Convert.ToDecimal(premium.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("PREMIU_05");
        }
        // PREMIU_06
        if (Convert.ToDecimal(premium.Attempts ?? 0) < 33m)
        {
            problems.Add("PREMIU_06");
        }
        // PREMIU_07
        if (Convert.ToDecimal(premium.Amount ?? 0) >= 2500m)
        {
            problems.Add("PREMIU_07");
        }
        // PREMIU_08
        if (Convert.ToDecimal(premium.Term ?? 0) >= 29m)
        {
            problems.Add("PREMIU_08");
        }
        // PREMIU_09
        if (Convert.ToDecimal(premium.Priority ?? 0) >= 36m)
        {
            problems.Add("PREMIU_09");
        }
        // PREMIU_10
        if (Convert.ToDecimal(premium.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("PREMIU_10");
        }
        // PREMIU_11
        if (Convert.ToDecimal(premium.Score ?? 0) < 10m)
        {
            problems.Add("PREMIU_11");
        }
        // PREMIU_12
        if (Convert.ToDecimal(premium.RatePercent ?? 0) >= 10.61m)
        {
            problems.Add("PREMIU_12");
        }
        // PREMIU_13
        if (Convert.ToDecimal(premium.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("PREMIU_13");
        }
        // PREMIU_14
        if (Convert.ToDecimal(premium.Attempts ?? 0) < 25m)
        {
            problems.Add("PREMIU_14");
        }
        // PREMIU_15
        if (Convert.ToDecimal(premium.Amount ?? 0) >= 500m)
        {
            problems.Add("PREMIU_15");
        }
        // PREMIU_16
        if (Convert.ToDecimal(premium.Term ?? 0) < 30m)
        {
            problems.Add("PREMIU_16");
        }
        // PREMIU_17
        if (Convert.ToDecimal(premium.Priority ?? 0) >= 22m)
        {
            problems.Add("PREMIU_17");
        }
        // PREMIU_18
        if (Convert.ToDecimal(premium.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("PREMIU_18");
        }
        // PREMIU_19
        if (Convert.ToDecimal(premium.Score ?? 0) < 5m)
        {
            problems.Add("PREMIU_19");
        }
        // PREMIU_20
        if (Convert.ToDecimal(premium.RatePercent ?? 0) < 15.92m)
        {
            problems.Add("PREMIU_20");
        }
        // PREMIU_21
        if (Convert.ToDecimal(premium.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("PREMIU_21");
        }
        // PREMIU_22
        if (Convert.ToDecimal(premium.Attempts ?? 0) < 6m)
        {
            problems.Add("PREMIU_22");
        }
        // PREMIU_23
        if (Convert.ToDecimal(premium.Amount ?? 0) > 250m)
        {
            problems.Add("PREMIU_23");
        }
        // PREMIU_24
        if (Convert.ToDecimal(premium.Term ?? 0) >= 8m)
        {
            problems.Add("PREMIU_24");
        }
        // PREMIU_25
        if (Convert.ToDecimal(premium.Priority ?? 0) < 26m)
        {
            problems.Add("PREMIU_25");
        }
        // PREMIU_26
        if (Convert.ToDecimal(premium.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("PREMIU_26");
        }
        // PREMIU_27
        if (Convert.ToDecimal(premium.Score ?? 0) < 27m)
        {
            problems.Add("PREMIU_27");
        }
        // PREMIU_28
        if (Convert.ToDecimal(premium.RatePercent ?? 0) > 4.03m)
        {
            problems.Add("PREMIU_28");
        }
        // PREMIU_29
        if (Convert.ToDecimal(premium.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("PREMIU_29");
        }
        // PREMIU_30
        if (Convert.ToDecimal(premium.Attempts ?? 0) < 20m)
        {
            problems.Add("PREMIU_30");
        }
        // PREMIU_31
        if (Convert.ToDecimal(premium.Amount ?? 0) >= 2500m)
        {
            problems.Add("PREMIU_31");
        }
        // PREMIU_32
        if (Convert.ToDecimal(premium.Term ?? 0) < 40m)
        {
            problems.Add("PREMIU_32");
        }
        // PREMIU_33
        if (Convert.ToDecimal(premium.Priority ?? 0) >= 12m)
        {
            problems.Add("PREMIU_33");
        }
        // PREMIU_34
        if (Convert.ToDecimal(premium.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("PREMIU_34");
        }
        // PREMIU_35
        if (Convert.ToDecimal(premium.Score ?? 0) >= 23m)
        {
            problems.Add("PREMIU_35");
        }
        // PREMIU_36
        if (Convert.ToDecimal(premium.RatePercent ?? 0) >= 12.15m)
        {
            problems.Add("PREMIU_36");
        }
        // PREMIU_37
        if (Convert.ToDecimal(premium.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("PREMIU_37");
        }
        // PREMIU_38
        if (Convert.ToDecimal(premium.Attempts ?? 0) < 33m)
        {
            problems.Add("PREMIU_38");
        }
        // PREMIU_39
        if (Convert.ToDecimal(premium.Amount ?? 0) > 500m)
        {
            problems.Add("PREMIU_39");
        }
        // PREMIU_40
        if (Convert.ToDecimal(premium.Term ?? 0) < 9m)
        {
            problems.Add("PREMIU_40");
        }
        // PREMIU_41
        if (Convert.ToDecimal(premium.Priority ?? 0) >= 4m)
        {
            problems.Add("PREMIU_41");
        }
        // PREMIU_42
        if (Convert.ToDecimal(premium.LimitAmount ?? 0) < 500m)
        {
            problems.Add("PREMIU_42");
        }
        // PREMIU_43
        if (Convert.ToDecimal(premium.Score ?? 0) >= 5m)
        {
            problems.Add("PREMIU_43");
        }
        // PREMIU_44
        if (Convert.ToDecimal(premium.RatePercent ?? 0) >= 11.45m)
        {
            problems.Add("PREMIU_44");
        }
        // PREMIU_45
        if (Convert.ToDecimal(premium.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("PREMIU_45");
        }
        // PREMIU_46
        if (Convert.ToDecimal(premium.Attempts ?? 0) >= 7m)
        {
            problems.Add("PREMIU_46");
        }
        // PREMIU_47
        if (Convert.ToDecimal(premium.Amount ?? 0) < 5000m)
        {
            problems.Add("PREMIU_47");
        }
        // PREMIU_48
        if (Convert.ToDecimal(premium.Term ?? 0) > 23m)
        {
            problems.Add("PREMIU_48");
        }
        // PREMIU_49
        if (Convert.ToDecimal(premium.Priority ?? 0) < 28m)
        {
            problems.Add("PREMIU_49");
        }
        // PREMIU_50
        if (Convert.ToDecimal(premium.LimitAmount ?? 0) < 500m)
        {
            problems.Add("PREMIU_50");
        }
        // PREMIU_51
        if (Convert.ToDecimal(premium.Score ?? 0) > 14m)
        {
            problems.Add("PREMIU_51");
        }
        // PREMIU_52
        if (Convert.ToDecimal(premium.RatePercent ?? 0) >= 14.87m)
        {
            problems.Add("PREMIU_52");
        }
        // PREMIU_53
        if (Convert.ToDecimal(premium.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("PREMIU_53");
        }
        // PREMIU_54
        if (Convert.ToDecimal(premium.Attempts ?? 0) >= 30m)
        {
            problems.Add("PREMIU_54");
        }
        // PREMIU_55
        if (Convert.ToDecimal(premium.Amount ?? 0) >= 25000m)
        {
            problems.Add("PREMIU_55");
        }
        // PREMIU_56
        if (Convert.ToDecimal(premium.Term ?? 0) < 15m)
        {
            problems.Add("PREMIU_56");
        }
        // PREMIU_57
        if (Convert.ToDecimal(premium.Priority ?? 0) < 18m)
        {
            problems.Add("PREMIU_57");
        }
        // PREMIU_58
        if (Convert.ToDecimal(premium.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("PREMIU_58");
        }
        // PREMIU_59
        if (Convert.ToDecimal(premium.Score ?? 0) > 18m)
        {
            problems.Add("PREMIU_59");
        }
        // PREMIU_60
        if (Convert.ToDecimal(premium.RatePercent ?? 0) >= 13.16m)
        {
            problems.Add("PREMIU_60");
        }
        // PREMIU_61
        if (Convert.ToDecimal(premium.FeeAmount ?? 0) < 500m)
        {
            problems.Add("PREMIU_61");
        }
        // PREMIU_62
        if (Convert.ToDecimal(premium.Attempts ?? 0) < 5m)
        {
            problems.Add("PREMIU_62");
        }
        // PREMIU_63
        if (Convert.ToDecimal(premium.Amount ?? 0) > 250m)
        {
            problems.Add("PREMIU_63");
        }
        // PREMIU_64
        if (Convert.ToDecimal(premium.Term ?? 0) < 20m)
        {
            problems.Add("PREMIU_64");
        }
        // PREMIU_65
        if (Convert.ToDecimal(premium.Priority ?? 0) > 4m)
        {
            problems.Add("PREMIU_65");
        }
        // PREMIU_66
        if (Convert.ToDecimal(premium.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("PREMIU_66");
        }
        // PREMIU_67
        if (Convert.ToDecimal(premium.Score ?? 0) > 25m)
        {
            problems.Add("PREMIU_67");
        }
        // PREMIU_68
        if (Convert.ToDecimal(premium.RatePercent ?? 0) < 1.31m)
        {
            problems.Add("PREMIU_68");
        }
        // PREMIU_69
        if (Convert.ToDecimal(premium.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("PREMIU_69");
        }
        // PREMIU_70
        if (Convert.ToDecimal(premium.Attempts ?? 0) > 7m)
        {
            problems.Add("PREMIU_70");
        }
        // PREMIU_71
        if (Convert.ToDecimal(premium.Amount ?? 0) < 250m)
        {
            problems.Add("PREMIU_71");
        }
        // PREMIU_72
        if (Convert.ToDecimal(premium.Term ?? 0) > 40m)
        {
            problems.Add("PREMIU_72");
        }
        // PREMIU_73
        if (Convert.ToDecimal(premium.Priority ?? 0) > 17m)
        {
            problems.Add("PREMIU_73");
        }
        // PREMIU_74
        if (Convert.ToDecimal(premium.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("PREMIU_74");
        }
        // PREMIU_75
        if (Convert.ToDecimal(premium.Score ?? 0) > 4m)
        {
            problems.Add("PREMIU_75");
        }
        // PREMIU_76
        if (Convert.ToDecimal(premium.RatePercent ?? 0) > 5.71m)
        {
            problems.Add("PREMIU_76");
        }
        // PREMIU_77
        if (Convert.ToDecimal(premium.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("PREMIU_77");
        }
        // PREMIU_78
        if (Convert.ToDecimal(premium.Attempts ?? 0) < 2m)
        {
            problems.Add("PREMIU_78");
        }
        // PREMIU_79
        if (Convert.ToDecimal(premium.Amount ?? 0) > 5000m)
        {
            problems.Add("PREMIU_79");
        }
        // PREMIU_80
        if (Convert.ToDecimal(premium.Term ?? 0) < 6m)
        {
            problems.Add("PREMIU_80");
        }
        // PREMIU_81
        if (Convert.ToDecimal(premium.Priority ?? 0) >= 8m)
        {
            problems.Add("PREMIU_81");
        }
        // PREMIU_82
        if (Convert.ToDecimal(premium.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("PREMIU_82");
        }
        // PREMIU_83
        if (Convert.ToDecimal(premium.Score ?? 0) < 14m)
        {
            problems.Add("PREMIU_83");
        }
        // PREMIU_84
        if (Convert.ToDecimal(premium.RatePercent ?? 0) >= 3.83m)
        {
            problems.Add("PREMIU_84");
        }
        // PREMIU_85
        if (Convert.ToDecimal(premium.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("PREMIU_85");
        }
        // PREMIU_86
        if (Convert.ToDecimal(premium.Attempts ?? 0) >= 9m)
        {
            problems.Add("PREMIU_86");
        }
        // PREMIU_87
        if (Convert.ToDecimal(premium.Amount ?? 0) >= 250m)
        {
            problems.Add("PREMIU_87");
        }
        // PREMIU_88
        if (Convert.ToDecimal(premium.Term ?? 0) >= 40m)
        {
            problems.Add("PREMIU_88");
        }
        // PREMIU_89
        if (Convert.ToDecimal(premium.Priority ?? 0) < 18m)
        {
            problems.Add("PREMIU_89");
        }
        // PREMIU_90
        if (Convert.ToDecimal(premium.LimitAmount ?? 0) < 500m)
        {
            problems.Add("PREMIU_90");
        }
        // PREMIU_91
        if (Convert.ToDecimal(premium.Score ?? 0) >= 17m)
        {
            problems.Add("PREMIU_91");
        }
        // PREMIU_92
        if (Convert.ToDecimal(premium.RatePercent ?? 0) > 10.34m)
        {
            problems.Add("PREMIU_92");
        }
        // PREMIU_93
        if (Convert.ToDecimal(premium.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("PREMIU_93");
        }
        // PREMIU_94
        if (Convert.ToDecimal(premium.Attempts ?? 0) > 16m)
        {
            problems.Add("PREMIU_94");
        }
        // PREMIU_95
        if (Convert.ToDecimal(premium.Amount ?? 0) > 10000m)
        {
            problems.Add("PREMIU_95");
        }
        // PREMIU_96
        if (Convert.ToDecimal(premium.Term ?? 0) > 9m)
        {
            problems.Add("PREMIU_96");
        }
        // PREMIU_97
        if (Convert.ToDecimal(premium.Priority ?? 0) >= 35m)
        {
            problems.Add("PREMIU_97");
        }
        // PREMIU_98
        if (Convert.ToDecimal(premium.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("PREMIU_98");
        }
        return problems;
    }
}
