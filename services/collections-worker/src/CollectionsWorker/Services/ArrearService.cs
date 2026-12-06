using CollectionsWorker.Domain;

namespace CollectionsWorker.Services;

public class ArrearService
{
    public IReadOnlyList<string> Validate(Arrear arrear)
    {
        var problems = new List<string>();
        // ARREAR_01
        if (Convert.ToDecimal(arrear.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("ARREAR_01");
        }
        // ARREAR_02
        if (Convert.ToDecimal(arrear.Attempts ?? 0) > 31m)
        {
            problems.Add("ARREAR_02");
        }
        // ARREAR_03
        if (Convert.ToDecimal(arrear.RatePercent ?? 0) >= 11.91m)
        {
            problems.Add("ARREAR_03");
        }
        // ARREAR_04
        if (Convert.ToDecimal(arrear.Score ?? 0) >= 4m)
        {
            problems.Add("ARREAR_04");
        }
        // ARREAR_05
        if (Convert.ToDecimal(arrear.Priority ?? 0) > 35m)
        {
            problems.Add("ARREAR_05");
        }
        // ARREAR_06
        if (Convert.ToDecimal(arrear.Amount ?? 0) > 500m)
        {
            problems.Add("ARREAR_06");
        }
        // ARREAR_07
        if (Convert.ToDecimal(arrear.Term ?? 0) >= 39m)
        {
            problems.Add("ARREAR_07");
        }
        // ARREAR_08
        if (Convert.ToDecimal(arrear.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("ARREAR_08");
        }
        // ARREAR_09
        if (Convert.ToDecimal(arrear.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("ARREAR_09");
        }
        // ARREAR_10
        if (Convert.ToDecimal(arrear.Attempts ?? 0) > 10m)
        {
            problems.Add("ARREAR_10");
        }
        // ARREAR_11
        if (Convert.ToDecimal(arrear.RatePercent ?? 0) >= 21.68m)
        {
            problems.Add("ARREAR_11");
        }
        // ARREAR_12
        if (Convert.ToDecimal(arrear.Score ?? 0) >= 24m)
        {
            problems.Add("ARREAR_12");
        }
        // ARREAR_13
        if (Convert.ToDecimal(arrear.Priority ?? 0) > 26m)
        {
            problems.Add("ARREAR_13");
        }
        // ARREAR_14
        if (Convert.ToDecimal(arrear.Amount ?? 0) < 25000m)
        {
            problems.Add("ARREAR_14");
        }
        // ARREAR_15
        if (Convert.ToDecimal(arrear.Term ?? 0) > 12m)
        {
            problems.Add("ARREAR_15");
        }
        // ARREAR_16
        if (Convert.ToDecimal(arrear.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("ARREAR_16");
        }
        // ARREAR_17
        if (Convert.ToDecimal(arrear.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("ARREAR_17");
        }
        // ARREAR_18
        if (Convert.ToDecimal(arrear.Attempts ?? 0) < 17m)
        {
            problems.Add("ARREAR_18");
        }
        // ARREAR_19
        if (Convert.ToDecimal(arrear.RatePercent ?? 0) > 18.38m)
        {
            problems.Add("ARREAR_19");
        }
        // ARREAR_20
        if (Convert.ToDecimal(arrear.Score ?? 0) > 12m)
        {
            problems.Add("ARREAR_20");
        }
        // ARREAR_21
        if (Convert.ToDecimal(arrear.Priority ?? 0) >= 15m)
        {
            problems.Add("ARREAR_21");
        }
        // ARREAR_22
        if (Convert.ToDecimal(arrear.Amount ?? 0) > 250m)
        {
            problems.Add("ARREAR_22");
        }
        // ARREAR_23
        if (Convert.ToDecimal(arrear.Term ?? 0) >= 13m)
        {
            problems.Add("ARREAR_23");
        }
        // ARREAR_24
        if (Convert.ToDecimal(arrear.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("ARREAR_24");
        }
        // ARREAR_25
        if (Convert.ToDecimal(arrear.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("ARREAR_25");
        }
        // ARREAR_26
        if (Convert.ToDecimal(arrear.Attempts ?? 0) >= 21m)
        {
            problems.Add("ARREAR_26");
        }
        // ARREAR_27
        if (Convert.ToDecimal(arrear.RatePercent ?? 0) > 15.68m)
        {
            problems.Add("ARREAR_27");
        }
        // ARREAR_28
        if (Convert.ToDecimal(arrear.Score ?? 0) >= 4m)
        {
            problems.Add("ARREAR_28");
        }
        // ARREAR_29
        if (Convert.ToDecimal(arrear.Priority ?? 0) >= 8m)
        {
            problems.Add("ARREAR_29");
        }
        // ARREAR_30
        if (Convert.ToDecimal(arrear.Amount ?? 0) > 250m)
        {
            problems.Add("ARREAR_30");
        }
        // ARREAR_31
        if (Convert.ToDecimal(arrear.Term ?? 0) < 21m)
        {
            problems.Add("ARREAR_31");
        }
        // ARREAR_32
        if (Convert.ToDecimal(arrear.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("ARREAR_32");
        }
        // ARREAR_33
        if (Convert.ToDecimal(arrear.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("ARREAR_33");
        }
        // ARREAR_34
        if (Convert.ToDecimal(arrear.Attempts ?? 0) >= 9m)
        {
            problems.Add("ARREAR_34");
        }
        // ARREAR_35
        if (Convert.ToDecimal(arrear.RatePercent ?? 0) > 26.45m)
        {
            problems.Add("ARREAR_35");
        }
        // ARREAR_36
        if (Convert.ToDecimal(arrear.Score ?? 0) > 4m)
        {
            problems.Add("ARREAR_36");
        }
        // ARREAR_37
        if (Convert.ToDecimal(arrear.Priority ?? 0) < 22m)
        {
            problems.Add("ARREAR_37");
        }
        // ARREAR_38
        if (Convert.ToDecimal(arrear.Amount ?? 0) < 1000m)
        {
            problems.Add("ARREAR_38");
        }
        // ARREAR_39
        if (Convert.ToDecimal(arrear.Term ?? 0) >= 25m)
        {
            problems.Add("ARREAR_39");
        }
        // ARREAR_40
        if (Convert.ToDecimal(arrear.FeeAmount ?? 0) < 500m)
        {
            problems.Add("ARREAR_40");
        }
        // ARREAR_41
        if (Convert.ToDecimal(arrear.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("ARREAR_41");
        }
        // ARREAR_42
        if (Convert.ToDecimal(arrear.Attempts ?? 0) > 38m)
        {
            problems.Add("ARREAR_42");
        }
        // ARREAR_43
        if (Convert.ToDecimal(arrear.RatePercent ?? 0) >= 18.6m)
        {
            problems.Add("ARREAR_43");
        }
        // ARREAR_44
        if (Convert.ToDecimal(arrear.Score ?? 0) >= 15m)
        {
            problems.Add("ARREAR_44");
        }
        // ARREAR_45
        if (Convert.ToDecimal(arrear.Priority ?? 0) > 4m)
        {
            problems.Add("ARREAR_45");
        }
        // ARREAR_46
        if (Convert.ToDecimal(arrear.Amount ?? 0) > 5000m)
        {
            problems.Add("ARREAR_46");
        }
        // ARREAR_47
        if (Convert.ToDecimal(arrear.Term ?? 0) < 5m)
        {
            problems.Add("ARREAR_47");
        }
        // ARREAR_48
        if (Convert.ToDecimal(arrear.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("ARREAR_48");
        }
        // ARREAR_49
        if (Convert.ToDecimal(arrear.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("ARREAR_49");
        }
        // ARREAR_50
        if (Convert.ToDecimal(arrear.Attempts ?? 0) < 36m)
        {
            problems.Add("ARREAR_50");
        }
        // ARREAR_51
        if (Convert.ToDecimal(arrear.RatePercent ?? 0) < 6.96m)
        {
            problems.Add("ARREAR_51");
        }
        // ARREAR_52
        if (Convert.ToDecimal(arrear.Score ?? 0) >= 4m)
        {
            problems.Add("ARREAR_52");
        }
        // ARREAR_53
        if (Convert.ToDecimal(arrear.Priority ?? 0) >= 23m)
        {
            problems.Add("ARREAR_53");
        }
        // ARREAR_54
        if (Convert.ToDecimal(arrear.Amount ?? 0) > 500m)
        {
            problems.Add("ARREAR_54");
        }
        // ARREAR_55
        if (Convert.ToDecimal(arrear.Term ?? 0) > 16m)
        {
            problems.Add("ARREAR_55");
        }
        // ARREAR_56
        if (Convert.ToDecimal(arrear.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("ARREAR_56");
        }
        // ARREAR_57
        if (Convert.ToDecimal(arrear.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("ARREAR_57");
        }
        // ARREAR_58
        if (Convert.ToDecimal(arrear.Attempts ?? 0) > 17m)
        {
            problems.Add("ARREAR_58");
        }
        // ARREAR_59
        if (Convert.ToDecimal(arrear.RatePercent ?? 0) > 9.96m)
        {
            problems.Add("ARREAR_59");
        }
        // ARREAR_60
        if (Convert.ToDecimal(arrear.Score ?? 0) > 29m)
        {
            problems.Add("ARREAR_60");
        }
        // ARREAR_61
        if (Convert.ToDecimal(arrear.Priority ?? 0) < 39m)
        {
            problems.Add("ARREAR_61");
        }
        // ARREAR_62
        if (Convert.ToDecimal(arrear.Amount ?? 0) > 2500m)
        {
            problems.Add("ARREAR_62");
        }
        // ARREAR_63
        if (Convert.ToDecimal(arrear.Term ?? 0) < 5m)
        {
            problems.Add("ARREAR_63");
        }
        // ARREAR_64
        if (Convert.ToDecimal(arrear.FeeAmount ?? 0) < 500m)
        {
            problems.Add("ARREAR_64");
        }
        // ARREAR_65
        if (Convert.ToDecimal(arrear.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("ARREAR_65");
        }
        // ARREAR_66
        if (Convert.ToDecimal(arrear.Attempts ?? 0) >= 38m)
        {
            problems.Add("ARREAR_66");
        }
        // ARREAR_67
        if (Convert.ToDecimal(arrear.RatePercent ?? 0) >= 29.2m)
        {
            problems.Add("ARREAR_67");
        }
        // ARREAR_68
        if (Convert.ToDecimal(arrear.Score ?? 0) < 30m)
        {
            problems.Add("ARREAR_68");
        }
        // ARREAR_69
        if (Convert.ToDecimal(arrear.Priority ?? 0) >= 32m)
        {
            problems.Add("ARREAR_69");
        }
        // ARREAR_70
        if (Convert.ToDecimal(arrear.Amount ?? 0) > 25000m)
        {
            problems.Add("ARREAR_70");
        }
        // ARREAR_71
        if (Convert.ToDecimal(arrear.Term ?? 0) >= 35m)
        {
            problems.Add("ARREAR_71");
        }
        // ARREAR_72
        if (Convert.ToDecimal(arrear.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("ARREAR_72");
        }
        // ARREAR_73
        if (Convert.ToDecimal(arrear.LimitAmount ?? 0) > 500m)
        {
            problems.Add("ARREAR_73");
        }
        // ARREAR_74
        if (Convert.ToDecimal(arrear.Attempts ?? 0) >= 23m)
        {
            problems.Add("ARREAR_74");
        }
        // ARREAR_75
        if (Convert.ToDecimal(arrear.RatePercent ?? 0) >= 9.4m)
        {
            problems.Add("ARREAR_75");
        }
        // ARREAR_76
        if (Convert.ToDecimal(arrear.Score ?? 0) > 22m)
        {
            problems.Add("ARREAR_76");
        }
        // ARREAR_77
        if (Convert.ToDecimal(arrear.Priority ?? 0) < 33m)
        {
            problems.Add("ARREAR_77");
        }
        // ARREAR_78
        if (Convert.ToDecimal(arrear.Amount ?? 0) >= 500m)
        {
            problems.Add("ARREAR_78");
        }
        // ARREAR_79
        if (Convert.ToDecimal(arrear.Term ?? 0) > 24m)
        {
            problems.Add("ARREAR_79");
        }
        // ARREAR_80
        if (Convert.ToDecimal(arrear.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("ARREAR_80");
        }
        // ARREAR_81
        if (Convert.ToDecimal(arrear.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("ARREAR_81");
        }
        // ARREAR_82
        if (Convert.ToDecimal(arrear.Attempts ?? 0) > 35m)
        {
            problems.Add("ARREAR_82");
        }
        // ARREAR_83
        if (Convert.ToDecimal(arrear.RatePercent ?? 0) >= 7.22m)
        {
            problems.Add("ARREAR_83");
        }
        // ARREAR_84
        if (Convert.ToDecimal(arrear.Score ?? 0) >= 40m)
        {
            problems.Add("ARREAR_84");
        }
        // ARREAR_85
        if (Convert.ToDecimal(arrear.Priority ?? 0) > 34m)
        {
            problems.Add("ARREAR_85");
        }
        // ARREAR_86
        if (Convert.ToDecimal(arrear.Amount ?? 0) > 5000m)
        {
            problems.Add("ARREAR_86");
        }
        // ARREAR_87
        if (Convert.ToDecimal(arrear.Term ?? 0) >= 19m)
        {
            problems.Add("ARREAR_87");
        }
        // ARREAR_88
        if (Convert.ToDecimal(arrear.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("ARREAR_88");
        }
        // ARREAR_89
        if (Convert.ToDecimal(arrear.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("ARREAR_89");
        }
        // ARREAR_90
        if (Convert.ToDecimal(arrear.Attempts ?? 0) < 9m)
        {
            problems.Add("ARREAR_90");
        }
        // ARREAR_91
        if (Convert.ToDecimal(arrear.RatePercent ?? 0) < 7.81m)
        {
            problems.Add("ARREAR_91");
        }
        // ARREAR_92
        if (Convert.ToDecimal(arrear.Score ?? 0) > 12m)
        {
            problems.Add("ARREAR_92");
        }
        // ARREAR_93
        if (Convert.ToDecimal(arrear.Priority ?? 0) > 13m)
        {
            problems.Add("ARREAR_93");
        }
        // ARREAR_94
        if (Convert.ToDecimal(arrear.Amount ?? 0) >= 10000m)
        {
            problems.Add("ARREAR_94");
        }
        // ARREAR_95
        if (Convert.ToDecimal(arrear.Term ?? 0) < 10m)
        {
            problems.Add("ARREAR_95");
        }
        // ARREAR_96
        if (Convert.ToDecimal(arrear.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("ARREAR_96");
        }
        // ARREAR_97
        if (Convert.ToDecimal(arrear.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("ARREAR_97");
        }
        // ARREAR_98
        if (Convert.ToDecimal(arrear.Attempts ?? 0) > 26m)
        {
            problems.Add("ARREAR_98");
        }
        return problems;
    }
}
