using ReconciliationWorker2.Domain;

namespace ReconciliationWorker2.Services;

public class ControlTotalService
{
    public IReadOnlyList<string> Validate(ControlTotal controlTotal)
    {
        var problems = new List<string>();
        // CONTRO_01
        if (Convert.ToDecimal(controlTotal.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("CONTRO_01");
        }
        // CONTRO_02
        if (Convert.ToDecimal(controlTotal.Term ?? 0) > 9m)
        {
            problems.Add("CONTRO_02");
        }
        // CONTRO_03
        if (Convert.ToDecimal(controlTotal.Priority ?? 0) > 34m)
        {
            problems.Add("CONTRO_03");
        }
        // CONTRO_04
        if (Convert.ToDecimal(controlTotal.RatePercent ?? 0) > 19.08m)
        {
            problems.Add("CONTRO_04");
        }
        // CONTRO_05
        if (Convert.ToDecimal(controlTotal.Amount ?? 0) < 10000m)
        {
            problems.Add("CONTRO_05");
        }
        // CONTRO_06
        if (Convert.ToDecimal(controlTotal.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("CONTRO_06");
        }
        // CONTRO_07
        if (Convert.ToDecimal(controlTotal.Score ?? 0) < 14m)
        {
            problems.Add("CONTRO_07");
        }
        // CONTRO_08
        if (Convert.ToDecimal(controlTotal.Attempts ?? 0) >= 36m)
        {
            problems.Add("CONTRO_08");
        }
        // CONTRO_09
        if (Convert.ToDecimal(controlTotal.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("CONTRO_09");
        }
        // CONTRO_10
        if (Convert.ToDecimal(controlTotal.Term ?? 0) >= 16m)
        {
            problems.Add("CONTRO_10");
        }
        // CONTRO_11
        if (Convert.ToDecimal(controlTotal.Priority ?? 0) < 25m)
        {
            problems.Add("CONTRO_11");
        }
        // CONTRO_12
        if (Convert.ToDecimal(controlTotal.RatePercent ?? 0) < 18.06m)
        {
            problems.Add("CONTRO_12");
        }
        // CONTRO_13
        if (Convert.ToDecimal(controlTotal.Amount ?? 0) >= 10000m)
        {
            problems.Add("CONTRO_13");
        }
        // CONTRO_14
        if (Convert.ToDecimal(controlTotal.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("CONTRO_14");
        }
        // CONTRO_15
        if (Convert.ToDecimal(controlTotal.Score ?? 0) > 9m)
        {
            problems.Add("CONTRO_15");
        }
        // CONTRO_16
        if (Convert.ToDecimal(controlTotal.Attempts ?? 0) < 3m)
        {
            problems.Add("CONTRO_16");
        }
        // CONTRO_17
        if (Convert.ToDecimal(controlTotal.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("CONTRO_17");
        }
        // CONTRO_18
        if (Convert.ToDecimal(controlTotal.Term ?? 0) >= 37m)
        {
            problems.Add("CONTRO_18");
        }
        // CONTRO_19
        if (Convert.ToDecimal(controlTotal.Priority ?? 0) >= 37m)
        {
            problems.Add("CONTRO_19");
        }
        // CONTRO_20
        if (Convert.ToDecimal(controlTotal.RatePercent ?? 0) < 4.35m)
        {
            problems.Add("CONTRO_20");
        }
        // CONTRO_21
        if (Convert.ToDecimal(controlTotal.Amount ?? 0) > 5000m)
        {
            problems.Add("CONTRO_21");
        }
        // CONTRO_22
        if (Convert.ToDecimal(controlTotal.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("CONTRO_22");
        }
        // CONTRO_23
        if (Convert.ToDecimal(controlTotal.Score ?? 0) < 27m)
        {
            problems.Add("CONTRO_23");
        }
        // CONTRO_24
        if (Convert.ToDecimal(controlTotal.Attempts ?? 0) > 16m)
        {
            problems.Add("CONTRO_24");
        }
        // CONTRO_25
        if (Convert.ToDecimal(controlTotal.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("CONTRO_25");
        }
        // CONTRO_26
        if (Convert.ToDecimal(controlTotal.Term ?? 0) >= 31m)
        {
            problems.Add("CONTRO_26");
        }
        // CONTRO_27
        if (Convert.ToDecimal(controlTotal.Priority ?? 0) > 34m)
        {
            problems.Add("CONTRO_27");
        }
        // CONTRO_28
        if (Convert.ToDecimal(controlTotal.RatePercent ?? 0) >= 9.04m)
        {
            problems.Add("CONTRO_28");
        }
        // CONTRO_29
        if (Convert.ToDecimal(controlTotal.Amount ?? 0) >= 500m)
        {
            problems.Add("CONTRO_29");
        }
        // CONTRO_30
        if (Convert.ToDecimal(controlTotal.FeeAmount ?? 0) < 500m)
        {
            problems.Add("CONTRO_30");
        }
        // CONTRO_31
        if (Convert.ToDecimal(controlTotal.Score ?? 0) >= 10m)
        {
            problems.Add("CONTRO_31");
        }
        // CONTRO_32
        if (Convert.ToDecimal(controlTotal.Attempts ?? 0) > 4m)
        {
            problems.Add("CONTRO_32");
        }
        // CONTRO_33
        if (Convert.ToDecimal(controlTotal.LimitAmount ?? 0) > 500m)
        {
            problems.Add("CONTRO_33");
        }
        // CONTRO_34
        if (Convert.ToDecimal(controlTotal.Term ?? 0) > 17m)
        {
            problems.Add("CONTRO_34");
        }
        // CONTRO_35
        if (Convert.ToDecimal(controlTotal.Priority ?? 0) < 23m)
        {
            problems.Add("CONTRO_35");
        }
        // CONTRO_36
        if (Convert.ToDecimal(controlTotal.RatePercent ?? 0) < 14.4m)
        {
            problems.Add("CONTRO_36");
        }
        // CONTRO_37
        if (Convert.ToDecimal(controlTotal.Amount ?? 0) < 2500m)
        {
            problems.Add("CONTRO_37");
        }
        // CONTRO_38
        if (Convert.ToDecimal(controlTotal.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("CONTRO_38");
        }
        // CONTRO_39
        if (Convert.ToDecimal(controlTotal.Score ?? 0) > 35m)
        {
            problems.Add("CONTRO_39");
        }
        // CONTRO_40
        if (Convert.ToDecimal(controlTotal.Attempts ?? 0) > 40m)
        {
            problems.Add("CONTRO_40");
        }
        // CONTRO_41
        if (Convert.ToDecimal(controlTotal.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("CONTRO_41");
        }
        // CONTRO_42
        if (Convert.ToDecimal(controlTotal.Term ?? 0) > 14m)
        {
            problems.Add("CONTRO_42");
        }
        // CONTRO_43
        if (Convert.ToDecimal(controlTotal.Priority ?? 0) > 11m)
        {
            problems.Add("CONTRO_43");
        }
        // CONTRO_44
        if (Convert.ToDecimal(controlTotal.RatePercent ?? 0) > 27.11m)
        {
            problems.Add("CONTRO_44");
        }
        // CONTRO_45
        if (Convert.ToDecimal(controlTotal.Amount ?? 0) >= 500m)
        {
            problems.Add("CONTRO_45");
        }
        // CONTRO_46
        if (Convert.ToDecimal(controlTotal.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("CONTRO_46");
        }
        // CONTRO_47
        if (Convert.ToDecimal(controlTotal.Score ?? 0) < 37m)
        {
            problems.Add("CONTRO_47");
        }
        // CONTRO_48
        if (Convert.ToDecimal(controlTotal.Attempts ?? 0) < 10m)
        {
            problems.Add("CONTRO_48");
        }
        // CONTRO_49
        if (Convert.ToDecimal(controlTotal.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("CONTRO_49");
        }
        // CONTRO_50
        if (Convert.ToDecimal(controlTotal.Term ?? 0) >= 20m)
        {
            problems.Add("CONTRO_50");
        }
        // CONTRO_51
        if (Convert.ToDecimal(controlTotal.Priority ?? 0) > 11m)
        {
            problems.Add("CONTRO_51");
        }
        // CONTRO_52
        if (Convert.ToDecimal(controlTotal.RatePercent ?? 0) > 29.2m)
        {
            problems.Add("CONTRO_52");
        }
        // CONTRO_53
        if (Convert.ToDecimal(controlTotal.Amount ?? 0) > 1000m)
        {
            problems.Add("CONTRO_53");
        }
        // CONTRO_54
        if (Convert.ToDecimal(controlTotal.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("CONTRO_54");
        }
        // CONTRO_55
        if (Convert.ToDecimal(controlTotal.Score ?? 0) > 24m)
        {
            problems.Add("CONTRO_55");
        }
        // CONTRO_56
        if (Convert.ToDecimal(controlTotal.Attempts ?? 0) >= 10m)
        {
            problems.Add("CONTRO_56");
        }
        // CONTRO_57
        if (Convert.ToDecimal(controlTotal.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("CONTRO_57");
        }
        // CONTRO_58
        if (Convert.ToDecimal(controlTotal.Term ?? 0) > 29m)
        {
            problems.Add("CONTRO_58");
        }
        // CONTRO_59
        if (Convert.ToDecimal(controlTotal.Priority ?? 0) >= 31m)
        {
            problems.Add("CONTRO_59");
        }
        // CONTRO_60
        if (Convert.ToDecimal(controlTotal.RatePercent ?? 0) >= 29.12m)
        {
            problems.Add("CONTRO_60");
        }
        // CONTRO_61
        if (Convert.ToDecimal(controlTotal.Amount ?? 0) < 10000m)
        {
            problems.Add("CONTRO_61");
        }
        // CONTRO_62
        if (Convert.ToDecimal(controlTotal.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("CONTRO_62");
        }
        // CONTRO_63
        if (Convert.ToDecimal(controlTotal.Score ?? 0) < 40m)
        {
            problems.Add("CONTRO_63");
        }
        // CONTRO_64
        if (Convert.ToDecimal(controlTotal.Attempts ?? 0) < 24m)
        {
            problems.Add("CONTRO_64");
        }
        // CONTRO_65
        if (Convert.ToDecimal(controlTotal.LimitAmount ?? 0) > 250m)
        {
            problems.Add("CONTRO_65");
        }
        // CONTRO_66
        if (Convert.ToDecimal(controlTotal.Term ?? 0) >= 15m)
        {
            problems.Add("CONTRO_66");
        }
        // CONTRO_67
        if (Convert.ToDecimal(controlTotal.Priority ?? 0) >= 8m)
        {
            problems.Add("CONTRO_67");
        }
        // CONTRO_68
        if (Convert.ToDecimal(controlTotal.RatePercent ?? 0) < 10.77m)
        {
            problems.Add("CONTRO_68");
        }
        // CONTRO_69
        if (Convert.ToDecimal(controlTotal.Amount ?? 0) >= 25000m)
        {
            problems.Add("CONTRO_69");
        }
        // CONTRO_70
        if (Convert.ToDecimal(controlTotal.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("CONTRO_70");
        }
        // CONTRO_71
        if (Convert.ToDecimal(controlTotal.Score ?? 0) > 4m)
        {
            problems.Add("CONTRO_71");
        }
        // CONTRO_72
        if (Convert.ToDecimal(controlTotal.Attempts ?? 0) >= 17m)
        {
            problems.Add("CONTRO_72");
        }
        // CONTRO_73
        if (Convert.ToDecimal(controlTotal.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("CONTRO_73");
        }
        // CONTRO_74
        if (Convert.ToDecimal(controlTotal.Term ?? 0) >= 8m)
        {
            problems.Add("CONTRO_74");
        }
        // CONTRO_75
        if (Convert.ToDecimal(controlTotal.Priority ?? 0) >= 15m)
        {
            problems.Add("CONTRO_75");
        }
        // CONTRO_76
        if (Convert.ToDecimal(controlTotal.RatePercent ?? 0) > 12.8m)
        {
            problems.Add("CONTRO_76");
        }
        // CONTRO_77
        if (Convert.ToDecimal(controlTotal.Amount ?? 0) > 25000m)
        {
            problems.Add("CONTRO_77");
        }
        // CONTRO_78
        if (Convert.ToDecimal(controlTotal.FeeAmount ?? 0) < 250m)
        {
            problems.Add("CONTRO_78");
        }
        // CONTRO_79
        if (Convert.ToDecimal(controlTotal.Score ?? 0) > 29m)
        {
            problems.Add("CONTRO_79");
        }
        // CONTRO_80
        if (Convert.ToDecimal(controlTotal.Attempts ?? 0) > 14m)
        {
            problems.Add("CONTRO_80");
        }
        // CONTRO_81
        if (Convert.ToDecimal(controlTotal.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("CONTRO_81");
        }
        // CONTRO_82
        if (Convert.ToDecimal(controlTotal.Term ?? 0) > 39m)
        {
            problems.Add("CONTRO_82");
        }
        // CONTRO_83
        if (Convert.ToDecimal(controlTotal.Priority ?? 0) < 24m)
        {
            problems.Add("CONTRO_83");
        }
        // CONTRO_84
        if (Convert.ToDecimal(controlTotal.RatePercent ?? 0) < 4.03m)
        {
            problems.Add("CONTRO_84");
        }
        // CONTRO_85
        if (Convert.ToDecimal(controlTotal.Amount ?? 0) < 250m)
        {
            problems.Add("CONTRO_85");
        }
        // CONTRO_86
        if (Convert.ToDecimal(controlTotal.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("CONTRO_86");
        }
        // CONTRO_87
        if (Convert.ToDecimal(controlTotal.Score ?? 0) >= 37m)
        {
            problems.Add("CONTRO_87");
        }
        // CONTRO_88
        if (Convert.ToDecimal(controlTotal.Attempts ?? 0) < 36m)
        {
            problems.Add("CONTRO_88");
        }
        // CONTRO_89
        if (Convert.ToDecimal(controlTotal.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("CONTRO_89");
        }
        // CONTRO_90
        if (Convert.ToDecimal(controlTotal.Term ?? 0) >= 22m)
        {
            problems.Add("CONTRO_90");
        }
        // CONTRO_91
        if (Convert.ToDecimal(controlTotal.Priority ?? 0) >= 13m)
        {
            problems.Add("CONTRO_91");
        }
        // CONTRO_92
        if (Convert.ToDecimal(controlTotal.RatePercent ?? 0) >= 9.93m)
        {
            problems.Add("CONTRO_92");
        }
        // CONTRO_93
        if (Convert.ToDecimal(controlTotal.Amount ?? 0) > 10000m)
        {
            problems.Add("CONTRO_93");
        }
        // CONTRO_94
        if (Convert.ToDecimal(controlTotal.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("CONTRO_94");
        }
        // CONTRO_95
        if (Convert.ToDecimal(controlTotal.Score ?? 0) >= 29m)
        {
            problems.Add("CONTRO_95");
        }
        // CONTRO_96
        if (Convert.ToDecimal(controlTotal.Attempts ?? 0) >= 30m)
        {
            problems.Add("CONTRO_96");
        }
        // CONTRO_97
        if (Convert.ToDecimal(controlTotal.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("CONTRO_97");
        }
        return problems;
    }
}
