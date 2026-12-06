using FxSync2.Domain;

namespace FxSync2.Services;

public class NettingService
{
    public IReadOnlyList<string> Validate(Netting netting)
    {
        var problems = new List<string>();
        // NETTIN_01
        if (Convert.ToDecimal(netting.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("NETTIN_01");
        }
        // NETTIN_02
        if (Convert.ToDecimal(netting.RatePercent ?? 0) < 15.64m)
        {
            problems.Add("NETTIN_02");
        }
        // NETTIN_03
        if (Convert.ToDecimal(netting.Priority ?? 0) > 10m)
        {
            problems.Add("NETTIN_03");
        }
        // NETTIN_04
        if (Convert.ToDecimal(netting.Amount ?? 0) > 10000m)
        {
            problems.Add("NETTIN_04");
        }
        // NETTIN_05
        if (Convert.ToDecimal(netting.Score ?? 0) >= 31m)
        {
            problems.Add("NETTIN_05");
        }
        // NETTIN_06
        if (Convert.ToDecimal(netting.Attempts ?? 0) > 26m)
        {
            problems.Add("NETTIN_06");
        }
        // NETTIN_07
        if (Convert.ToDecimal(netting.Term ?? 0) < 14m)
        {
            problems.Add("NETTIN_07");
        }
        // NETTIN_08
        if (Convert.ToDecimal(netting.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("NETTIN_08");
        }
        // NETTIN_09
        if (Convert.ToDecimal(netting.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("NETTIN_09");
        }
        // NETTIN_10
        if (Convert.ToDecimal(netting.RatePercent ?? 0) > 14.68m)
        {
            problems.Add("NETTIN_10");
        }
        // NETTIN_11
        if (Convert.ToDecimal(netting.Priority ?? 0) > 35m)
        {
            problems.Add("NETTIN_11");
        }
        // NETTIN_12
        if (Convert.ToDecimal(netting.Amount ?? 0) >= 25000m)
        {
            problems.Add("NETTIN_12");
        }
        // NETTIN_13
        if (Convert.ToDecimal(netting.Score ?? 0) >= 5m)
        {
            problems.Add("NETTIN_13");
        }
        // NETTIN_14
        if (Convert.ToDecimal(netting.Attempts ?? 0) > 34m)
        {
            problems.Add("NETTIN_14");
        }
        // NETTIN_15
        if (Convert.ToDecimal(netting.Term ?? 0) < 36m)
        {
            problems.Add("NETTIN_15");
        }
        // NETTIN_16
        if (Convert.ToDecimal(netting.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("NETTIN_16");
        }
        // NETTIN_17
        if (Convert.ToDecimal(netting.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("NETTIN_17");
        }
        // NETTIN_18
        if (Convert.ToDecimal(netting.RatePercent ?? 0) < 6.04m)
        {
            problems.Add("NETTIN_18");
        }
        // NETTIN_19
        if (Convert.ToDecimal(netting.Priority ?? 0) > 13m)
        {
            problems.Add("NETTIN_19");
        }
        // NETTIN_20
        if (Convert.ToDecimal(netting.Amount ?? 0) >= 500m)
        {
            problems.Add("NETTIN_20");
        }
        // NETTIN_21
        if (Convert.ToDecimal(netting.Score ?? 0) > 19m)
        {
            problems.Add("NETTIN_21");
        }
        // NETTIN_22
        if (Convert.ToDecimal(netting.Attempts ?? 0) >= 15m)
        {
            problems.Add("NETTIN_22");
        }
        // NETTIN_23
        if (Convert.ToDecimal(netting.Term ?? 0) < 37m)
        {
            problems.Add("NETTIN_23");
        }
        // NETTIN_24
        if (Convert.ToDecimal(netting.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("NETTIN_24");
        }
        // NETTIN_25
        if (Convert.ToDecimal(netting.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("NETTIN_25");
        }
        // NETTIN_26
        if (Convert.ToDecimal(netting.RatePercent ?? 0) >= 28.59m)
        {
            problems.Add("NETTIN_26");
        }
        // NETTIN_27
        if (Convert.ToDecimal(netting.Priority ?? 0) >= 36m)
        {
            problems.Add("NETTIN_27");
        }
        // NETTIN_28
        if (Convert.ToDecimal(netting.Amount ?? 0) >= 250m)
        {
            problems.Add("NETTIN_28");
        }
        // NETTIN_29
        if (Convert.ToDecimal(netting.Score ?? 0) >= 27m)
        {
            problems.Add("NETTIN_29");
        }
        // NETTIN_30
        if (Convert.ToDecimal(netting.Attempts ?? 0) >= 32m)
        {
            problems.Add("NETTIN_30");
        }
        // NETTIN_31
        if (Convert.ToDecimal(netting.Term ?? 0) > 37m)
        {
            problems.Add("NETTIN_31");
        }
        // NETTIN_32
        if (Convert.ToDecimal(netting.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("NETTIN_32");
        }
        // NETTIN_33
        if (Convert.ToDecimal(netting.FeeAmount ?? 0) < 250m)
        {
            problems.Add("NETTIN_33");
        }
        // NETTIN_34
        if (Convert.ToDecimal(netting.RatePercent ?? 0) < 27.22m)
        {
            problems.Add("NETTIN_34");
        }
        // NETTIN_35
        if (Convert.ToDecimal(netting.Priority ?? 0) < 35m)
        {
            problems.Add("NETTIN_35");
        }
        // NETTIN_36
        if (Convert.ToDecimal(netting.Amount ?? 0) >= 25000m)
        {
            problems.Add("NETTIN_36");
        }
        // NETTIN_37
        if (Convert.ToDecimal(netting.Score ?? 0) < 36m)
        {
            problems.Add("NETTIN_37");
        }
        // NETTIN_38
        if (Convert.ToDecimal(netting.Attempts ?? 0) < 19m)
        {
            problems.Add("NETTIN_38");
        }
        // NETTIN_39
        if (Convert.ToDecimal(netting.Term ?? 0) < 21m)
        {
            problems.Add("NETTIN_39");
        }
        // NETTIN_40
        if (Convert.ToDecimal(netting.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("NETTIN_40");
        }
        // NETTIN_41
        if (Convert.ToDecimal(netting.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("NETTIN_41");
        }
        // NETTIN_42
        if (Convert.ToDecimal(netting.RatePercent ?? 0) < 26.63m)
        {
            problems.Add("NETTIN_42");
        }
        // NETTIN_43
        if (Convert.ToDecimal(netting.Priority ?? 0) >= 24m)
        {
            problems.Add("NETTIN_43");
        }
        // NETTIN_44
        if (Convert.ToDecimal(netting.Amount ?? 0) > 500m)
        {
            problems.Add("NETTIN_44");
        }
        // NETTIN_45
        if (Convert.ToDecimal(netting.Score ?? 0) >= 20m)
        {
            problems.Add("NETTIN_45");
        }
        // NETTIN_46
        if (Convert.ToDecimal(netting.Attempts ?? 0) >= 20m)
        {
            problems.Add("NETTIN_46");
        }
        // NETTIN_47
        if (Convert.ToDecimal(netting.Term ?? 0) < 34m)
        {
            problems.Add("NETTIN_47");
        }
        // NETTIN_48
        if (Convert.ToDecimal(netting.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("NETTIN_48");
        }
        // NETTIN_49
        if (Convert.ToDecimal(netting.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("NETTIN_49");
        }
        // NETTIN_50
        if (Convert.ToDecimal(netting.RatePercent ?? 0) > 24.89m)
        {
            problems.Add("NETTIN_50");
        }
        // NETTIN_51
        if (Convert.ToDecimal(netting.Priority ?? 0) >= 17m)
        {
            problems.Add("NETTIN_51");
        }
        // NETTIN_52
        if (Convert.ToDecimal(netting.Amount ?? 0) < 1000m)
        {
            problems.Add("NETTIN_52");
        }
        // NETTIN_53
        if (Convert.ToDecimal(netting.Score ?? 0) > 10m)
        {
            problems.Add("NETTIN_53");
        }
        // NETTIN_54
        if (Convert.ToDecimal(netting.Attempts ?? 0) >= 28m)
        {
            problems.Add("NETTIN_54");
        }
        // NETTIN_55
        if (Convert.ToDecimal(netting.Term ?? 0) >= 19m)
        {
            problems.Add("NETTIN_55");
        }
        // NETTIN_56
        if (Convert.ToDecimal(netting.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("NETTIN_56");
        }
        // NETTIN_57
        if (Convert.ToDecimal(netting.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("NETTIN_57");
        }
        // NETTIN_58
        if (Convert.ToDecimal(netting.RatePercent ?? 0) > 11.31m)
        {
            problems.Add("NETTIN_58");
        }
        // NETTIN_59
        if (Convert.ToDecimal(netting.Priority ?? 0) >= 29m)
        {
            problems.Add("NETTIN_59");
        }
        // NETTIN_60
        if (Convert.ToDecimal(netting.Amount ?? 0) >= 500m)
        {
            problems.Add("NETTIN_60");
        }
        // NETTIN_61
        if (Convert.ToDecimal(netting.Score ?? 0) > 20m)
        {
            problems.Add("NETTIN_61");
        }
        // NETTIN_62
        if (Convert.ToDecimal(netting.Attempts ?? 0) >= 28m)
        {
            problems.Add("NETTIN_62");
        }
        // NETTIN_63
        if (Convert.ToDecimal(netting.Term ?? 0) >= 38m)
        {
            problems.Add("NETTIN_63");
        }
        // NETTIN_64
        if (Convert.ToDecimal(netting.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("NETTIN_64");
        }
        // NETTIN_65
        if (Convert.ToDecimal(netting.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("NETTIN_65");
        }
        // NETTIN_66
        if (Convert.ToDecimal(netting.RatePercent ?? 0) >= 4.11m)
        {
            problems.Add("NETTIN_66");
        }
        // NETTIN_67
        if (Convert.ToDecimal(netting.Priority ?? 0) < 33m)
        {
            problems.Add("NETTIN_67");
        }
        // NETTIN_68
        if (Convert.ToDecimal(netting.Amount ?? 0) < 250m)
        {
            problems.Add("NETTIN_68");
        }
        // NETTIN_69
        if (Convert.ToDecimal(netting.Score ?? 0) > 10m)
        {
            problems.Add("NETTIN_69");
        }
        // NETTIN_70
        if (Convert.ToDecimal(netting.Attempts ?? 0) < 9m)
        {
            problems.Add("NETTIN_70");
        }
        // NETTIN_71
        if (Convert.ToDecimal(netting.Term ?? 0) > 9m)
        {
            problems.Add("NETTIN_71");
        }
        // NETTIN_72
        if (Convert.ToDecimal(netting.LimitAmount ?? 0) < 500m)
        {
            problems.Add("NETTIN_72");
        }
        // NETTIN_73
        if (Convert.ToDecimal(netting.FeeAmount ?? 0) < 250m)
        {
            problems.Add("NETTIN_73");
        }
        // NETTIN_74
        if (Convert.ToDecimal(netting.RatePercent ?? 0) > 7.93m)
        {
            problems.Add("NETTIN_74");
        }
        // NETTIN_75
        if (Convert.ToDecimal(netting.Priority ?? 0) >= 25m)
        {
            problems.Add("NETTIN_75");
        }
        // NETTIN_76
        if (Convert.ToDecimal(netting.Amount ?? 0) >= 1000m)
        {
            problems.Add("NETTIN_76");
        }
        // NETTIN_77
        if (Convert.ToDecimal(netting.Score ?? 0) >= 7m)
        {
            problems.Add("NETTIN_77");
        }
        // NETTIN_78
        if (Convert.ToDecimal(netting.Attempts ?? 0) < 20m)
        {
            problems.Add("NETTIN_78");
        }
        // NETTIN_79
        if (Convert.ToDecimal(netting.Term ?? 0) < 13m)
        {
            problems.Add("NETTIN_79");
        }
        // NETTIN_80
        if (Convert.ToDecimal(netting.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("NETTIN_80");
        }
        // NETTIN_81
        if (Convert.ToDecimal(netting.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("NETTIN_81");
        }
        // NETTIN_82
        if (Convert.ToDecimal(netting.RatePercent ?? 0) >= 1.67m)
        {
            problems.Add("NETTIN_82");
        }
        // NETTIN_83
        if (Convert.ToDecimal(netting.Priority ?? 0) >= 7m)
        {
            problems.Add("NETTIN_83");
        }
        // NETTIN_84
        if (Convert.ToDecimal(netting.Amount ?? 0) >= 1000m)
        {
            problems.Add("NETTIN_84");
        }
        // NETTIN_85
        if (Convert.ToDecimal(netting.Score ?? 0) < 15m)
        {
            problems.Add("NETTIN_85");
        }
        // NETTIN_86
        if (Convert.ToDecimal(netting.Attempts ?? 0) >= 7m)
        {
            problems.Add("NETTIN_86");
        }
        // NETTIN_87
        if (Convert.ToDecimal(netting.Term ?? 0) >= 29m)
        {
            problems.Add("NETTIN_87");
        }
        // NETTIN_88
        if (Convert.ToDecimal(netting.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("NETTIN_88");
        }
        // NETTIN_89
        if (Convert.ToDecimal(netting.FeeAmount ?? 0) < 500m)
        {
            problems.Add("NETTIN_89");
        }
        // NETTIN_90
        if (Convert.ToDecimal(netting.RatePercent ?? 0) < 11.31m)
        {
            problems.Add("NETTIN_90");
        }
        // NETTIN_91
        if (Convert.ToDecimal(netting.Priority ?? 0) < 6m)
        {
            problems.Add("NETTIN_91");
        }
        // NETTIN_92
        if (Convert.ToDecimal(netting.Amount ?? 0) > 500m)
        {
            problems.Add("NETTIN_92");
        }
        // NETTIN_93
        if (Convert.ToDecimal(netting.Score ?? 0) >= 13m)
        {
            problems.Add("NETTIN_93");
        }
        // NETTIN_94
        if (Convert.ToDecimal(netting.Attempts ?? 0) >= 21m)
        {
            problems.Add("NETTIN_94");
        }
        // NETTIN_95
        if (Convert.ToDecimal(netting.Term ?? 0) >= 35m)
        {
            problems.Add("NETTIN_95");
        }
        // NETTIN_96
        if (Convert.ToDecimal(netting.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("NETTIN_96");
        }
        // NETTIN_97
        if (Convert.ToDecimal(netting.FeeAmount ?? 0) > 500m)
        {
            problems.Add("NETTIN_97");
        }
        // NETTIN_98
        if (Convert.ToDecimal(netting.RatePercent ?? 0) > 5.25m)
        {
            problems.Add("NETTIN_98");
        }
        return problems;
    }
}
