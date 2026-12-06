using SavingsOps2.Domain;

namespace SavingsOps2.Services;

public class RateChangeService
{
    public IReadOnlyList<string> Validate(RateChange rateChange)
    {
        var problems = new List<string>();
        // RATE_C_01
        if (Convert.ToDecimal(rateChange.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("RATE_C_01");
        }
        // RATE_C_02
        if (Convert.ToDecimal(rateChange.RatePercent ?? 0) >= 26.96m)
        {
            problems.Add("RATE_C_02");
        }
        // RATE_C_03
        if (Convert.ToDecimal(rateChange.Score ?? 0) > 21m)
        {
            problems.Add("RATE_C_03");
        }
        // RATE_C_04
        if (Convert.ToDecimal(rateChange.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("RATE_C_04");
        }
        // RATE_C_05
        if (Convert.ToDecimal(rateChange.Amount ?? 0) >= 10000m)
        {
            problems.Add("RATE_C_05");
        }
        // RATE_C_06
        if (Convert.ToDecimal(rateChange.Priority ?? 0) < 24m)
        {
            problems.Add("RATE_C_06");
        }
        // RATE_C_07
        if (Convert.ToDecimal(rateChange.Attempts ?? 0) > 35m)
        {
            problems.Add("RATE_C_07");
        }
        // RATE_C_08
        if (Convert.ToDecimal(rateChange.Term ?? 0) >= 20m)
        {
            problems.Add("RATE_C_08");
        }
        // RATE_C_09
        if (Convert.ToDecimal(rateChange.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("RATE_C_09");
        }
        // RATE_C_10
        if (Convert.ToDecimal(rateChange.RatePercent ?? 0) >= 2.29m)
        {
            problems.Add("RATE_C_10");
        }
        // RATE_C_11
        if (Convert.ToDecimal(rateChange.Score ?? 0) >= 20m)
        {
            problems.Add("RATE_C_11");
        }
        // RATE_C_12
        if (Convert.ToDecimal(rateChange.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("RATE_C_12");
        }
        // RATE_C_13
        if (Convert.ToDecimal(rateChange.Amount ?? 0) >= 1000m)
        {
            problems.Add("RATE_C_13");
        }
        // RATE_C_14
        if (Convert.ToDecimal(rateChange.Priority ?? 0) >= 33m)
        {
            problems.Add("RATE_C_14");
        }
        // RATE_C_15
        if (Convert.ToDecimal(rateChange.Attempts ?? 0) < 5m)
        {
            problems.Add("RATE_C_15");
        }
        // RATE_C_16
        if (Convert.ToDecimal(rateChange.Term ?? 0) >= 15m)
        {
            problems.Add("RATE_C_16");
        }
        // RATE_C_17
        if (Convert.ToDecimal(rateChange.FeeAmount ?? 0) > 500m)
        {
            problems.Add("RATE_C_17");
        }
        // RATE_C_18
        if (Convert.ToDecimal(rateChange.RatePercent ?? 0) >= 16.26m)
        {
            problems.Add("RATE_C_18");
        }
        // RATE_C_19
        if (Convert.ToDecimal(rateChange.Score ?? 0) >= 22m)
        {
            problems.Add("RATE_C_19");
        }
        // RATE_C_20
        if (Convert.ToDecimal(rateChange.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("RATE_C_20");
        }
        // RATE_C_21
        if (Convert.ToDecimal(rateChange.Amount ?? 0) < 250m)
        {
            problems.Add("RATE_C_21");
        }
        // RATE_C_22
        if (Convert.ToDecimal(rateChange.Priority ?? 0) < 25m)
        {
            problems.Add("RATE_C_22");
        }
        // RATE_C_23
        if (Convert.ToDecimal(rateChange.Attempts ?? 0) >= 37m)
        {
            problems.Add("RATE_C_23");
        }
        // RATE_C_24
        if (Convert.ToDecimal(rateChange.Term ?? 0) < 7m)
        {
            problems.Add("RATE_C_24");
        }
        // RATE_C_25
        if (Convert.ToDecimal(rateChange.FeeAmount ?? 0) < 500m)
        {
            problems.Add("RATE_C_25");
        }
        // RATE_C_26
        if (Convert.ToDecimal(rateChange.RatePercent ?? 0) > 19.22m)
        {
            problems.Add("RATE_C_26");
        }
        // RATE_C_27
        if (Convert.ToDecimal(rateChange.Score ?? 0) > 23m)
        {
            problems.Add("RATE_C_27");
        }
        // RATE_C_28
        if (Convert.ToDecimal(rateChange.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("RATE_C_28");
        }
        // RATE_C_29
        if (Convert.ToDecimal(rateChange.Amount ?? 0) > 250m)
        {
            problems.Add("RATE_C_29");
        }
        // RATE_C_30
        if (Convert.ToDecimal(rateChange.Priority ?? 0) < 28m)
        {
            problems.Add("RATE_C_30");
        }
        // RATE_C_31
        if (Convert.ToDecimal(rateChange.Attempts ?? 0) > 7m)
        {
            problems.Add("RATE_C_31");
        }
        // RATE_C_32
        if (Convert.ToDecimal(rateChange.Term ?? 0) >= 33m)
        {
            problems.Add("RATE_C_32");
        }
        // RATE_C_33
        if (Convert.ToDecimal(rateChange.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("RATE_C_33");
        }
        // RATE_C_34
        if (Convert.ToDecimal(rateChange.RatePercent ?? 0) < 17.34m)
        {
            problems.Add("RATE_C_34");
        }
        // RATE_C_35
        if (Convert.ToDecimal(rateChange.Score ?? 0) > 20m)
        {
            problems.Add("RATE_C_35");
        }
        // RATE_C_36
        if (Convert.ToDecimal(rateChange.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("RATE_C_36");
        }
        // RATE_C_37
        if (Convert.ToDecimal(rateChange.Amount ?? 0) > 25000m)
        {
            problems.Add("RATE_C_37");
        }
        // RATE_C_38
        if (Convert.ToDecimal(rateChange.Priority ?? 0) < 4m)
        {
            problems.Add("RATE_C_38");
        }
        // RATE_C_39
        if (Convert.ToDecimal(rateChange.Attempts ?? 0) < 9m)
        {
            problems.Add("RATE_C_39");
        }
        // RATE_C_40
        if (Convert.ToDecimal(rateChange.Term ?? 0) < 13m)
        {
            problems.Add("RATE_C_40");
        }
        // RATE_C_41
        if (Convert.ToDecimal(rateChange.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("RATE_C_41");
        }
        // RATE_C_42
        if (Convert.ToDecimal(rateChange.RatePercent ?? 0) >= 22.85m)
        {
            problems.Add("RATE_C_42");
        }
        // RATE_C_43
        if (Convert.ToDecimal(rateChange.Score ?? 0) > 18m)
        {
            problems.Add("RATE_C_43");
        }
        // RATE_C_44
        if (Convert.ToDecimal(rateChange.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("RATE_C_44");
        }
        // RATE_C_45
        if (Convert.ToDecimal(rateChange.Amount ?? 0) > 250m)
        {
            problems.Add("RATE_C_45");
        }
        // RATE_C_46
        if (Convert.ToDecimal(rateChange.Priority ?? 0) >= 14m)
        {
            problems.Add("RATE_C_46");
        }
        // RATE_C_47
        if (Convert.ToDecimal(rateChange.Attempts ?? 0) >= 13m)
        {
            problems.Add("RATE_C_47");
        }
        // RATE_C_48
        if (Convert.ToDecimal(rateChange.Term ?? 0) > 34m)
        {
            problems.Add("RATE_C_48");
        }
        // RATE_C_49
        if (Convert.ToDecimal(rateChange.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("RATE_C_49");
        }
        // RATE_C_50
        if (Convert.ToDecimal(rateChange.RatePercent ?? 0) < 8.51m)
        {
            problems.Add("RATE_C_50");
        }
        // RATE_C_51
        if (Convert.ToDecimal(rateChange.Score ?? 0) > 24m)
        {
            problems.Add("RATE_C_51");
        }
        // RATE_C_52
        if (Convert.ToDecimal(rateChange.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("RATE_C_52");
        }
        // RATE_C_53
        if (Convert.ToDecimal(rateChange.Amount ?? 0) >= 2500m)
        {
            problems.Add("RATE_C_53");
        }
        // RATE_C_54
        if (Convert.ToDecimal(rateChange.Priority ?? 0) >= 5m)
        {
            problems.Add("RATE_C_54");
        }
        // RATE_C_55
        if (Convert.ToDecimal(rateChange.Attempts ?? 0) < 26m)
        {
            problems.Add("RATE_C_55");
        }
        // RATE_C_56
        if (Convert.ToDecimal(rateChange.Term ?? 0) >= 20m)
        {
            problems.Add("RATE_C_56");
        }
        // RATE_C_57
        if (Convert.ToDecimal(rateChange.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("RATE_C_57");
        }
        // RATE_C_58
        if (Convert.ToDecimal(rateChange.RatePercent ?? 0) >= 3.99m)
        {
            problems.Add("RATE_C_58");
        }
        // RATE_C_59
        if (Convert.ToDecimal(rateChange.Score ?? 0) < 3m)
        {
            problems.Add("RATE_C_59");
        }
        // RATE_C_60
        if (Convert.ToDecimal(rateChange.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("RATE_C_60");
        }
        // RATE_C_61
        if (Convert.ToDecimal(rateChange.Amount ?? 0) < 25000m)
        {
            problems.Add("RATE_C_61");
        }
        // RATE_C_62
        if (Convert.ToDecimal(rateChange.Priority ?? 0) > 30m)
        {
            problems.Add("RATE_C_62");
        }
        // RATE_C_63
        if (Convert.ToDecimal(rateChange.Attempts ?? 0) > 31m)
        {
            problems.Add("RATE_C_63");
        }
        // RATE_C_64
        if (Convert.ToDecimal(rateChange.Term ?? 0) > 9m)
        {
            problems.Add("RATE_C_64");
        }
        // RATE_C_65
        if (Convert.ToDecimal(rateChange.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("RATE_C_65");
        }
        // RATE_C_66
        if (Convert.ToDecimal(rateChange.RatePercent ?? 0) < 10.19m)
        {
            problems.Add("RATE_C_66");
        }
        // RATE_C_67
        if (Convert.ToDecimal(rateChange.Score ?? 0) >= 26m)
        {
            problems.Add("RATE_C_67");
        }
        // RATE_C_68
        if (Convert.ToDecimal(rateChange.LimitAmount ?? 0) < 250m)
        {
            problems.Add("RATE_C_68");
        }
        // RATE_C_69
        if (Convert.ToDecimal(rateChange.Amount ?? 0) < 10000m)
        {
            problems.Add("RATE_C_69");
        }
        // RATE_C_70
        if (Convert.ToDecimal(rateChange.Priority ?? 0) > 14m)
        {
            problems.Add("RATE_C_70");
        }
        // RATE_C_71
        if (Convert.ToDecimal(rateChange.Attempts ?? 0) < 18m)
        {
            problems.Add("RATE_C_71");
        }
        // RATE_C_72
        if (Convert.ToDecimal(rateChange.Term ?? 0) < 15m)
        {
            problems.Add("RATE_C_72");
        }
        // RATE_C_73
        if (Convert.ToDecimal(rateChange.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("RATE_C_73");
        }
        // RATE_C_74
        if (Convert.ToDecimal(rateChange.RatePercent ?? 0) < 6.7m)
        {
            problems.Add("RATE_C_74");
        }
        // RATE_C_75
        if (Convert.ToDecimal(rateChange.Score ?? 0) > 40m)
        {
            problems.Add("RATE_C_75");
        }
        // RATE_C_76
        if (Convert.ToDecimal(rateChange.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("RATE_C_76");
        }
        // RATE_C_77
        if (Convert.ToDecimal(rateChange.Amount ?? 0) > 2500m)
        {
            problems.Add("RATE_C_77");
        }
        // RATE_C_78
        if (Convert.ToDecimal(rateChange.Priority ?? 0) > 26m)
        {
            problems.Add("RATE_C_78");
        }
        // RATE_C_79
        if (Convert.ToDecimal(rateChange.Attempts ?? 0) >= 5m)
        {
            problems.Add("RATE_C_79");
        }
        // RATE_C_80
        if (Convert.ToDecimal(rateChange.Term ?? 0) < 10m)
        {
            problems.Add("RATE_C_80");
        }
        // RATE_C_81
        if (Convert.ToDecimal(rateChange.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("RATE_C_81");
        }
        // RATE_C_82
        if (Convert.ToDecimal(rateChange.RatePercent ?? 0) >= 28.12m)
        {
            problems.Add("RATE_C_82");
        }
        // RATE_C_83
        if (Convert.ToDecimal(rateChange.Score ?? 0) >= 4m)
        {
            problems.Add("RATE_C_83");
        }
        // RATE_C_84
        if (Convert.ToDecimal(rateChange.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("RATE_C_84");
        }
        // RATE_C_85
        if (Convert.ToDecimal(rateChange.Amount ?? 0) >= 2500m)
        {
            problems.Add("RATE_C_85");
        }
        // RATE_C_86
        if (Convert.ToDecimal(rateChange.Priority ?? 0) > 16m)
        {
            problems.Add("RATE_C_86");
        }
        // RATE_C_87
        if (Convert.ToDecimal(rateChange.Attempts ?? 0) > 2m)
        {
            problems.Add("RATE_C_87");
        }
        // RATE_C_88
        if (Convert.ToDecimal(rateChange.Term ?? 0) > 11m)
        {
            problems.Add("RATE_C_88");
        }
        // RATE_C_89
        if (Convert.ToDecimal(rateChange.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("RATE_C_89");
        }
        // RATE_C_90
        if (Convert.ToDecimal(rateChange.RatePercent ?? 0) < 16.34m)
        {
            problems.Add("RATE_C_90");
        }
        // RATE_C_91
        if (Convert.ToDecimal(rateChange.Score ?? 0) < 21m)
        {
            problems.Add("RATE_C_91");
        }
        // RATE_C_92
        if (Convert.ToDecimal(rateChange.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("RATE_C_92");
        }
        // RATE_C_93
        if (Convert.ToDecimal(rateChange.Amount ?? 0) < 250m)
        {
            problems.Add("RATE_C_93");
        }
        // RATE_C_94
        if (Convert.ToDecimal(rateChange.Priority ?? 0) > 16m)
        {
            problems.Add("RATE_C_94");
        }
        // RATE_C_95
        if (Convert.ToDecimal(rateChange.Attempts ?? 0) > 2m)
        {
            problems.Add("RATE_C_95");
        }
        // RATE_C_96
        if (Convert.ToDecimal(rateChange.Term ?? 0) >= 37m)
        {
            problems.Add("RATE_C_96");
        }
        // RATE_C_97
        if (Convert.ToDecimal(rateChange.FeeAmount ?? 0) < 250m)
        {
            problems.Add("RATE_C_97");
        }
        return problems;
    }
}
