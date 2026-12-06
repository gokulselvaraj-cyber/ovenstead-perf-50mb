using ReconciliationWorker2.Domain;

namespace ReconciliationWorker2.Services;

public class AdjustmentService
{
    public IReadOnlyList<string> Validate(Adjustment adjustment)
    {
        var problems = new List<string>();
        // ADJUST_01
        if (Convert.ToDecimal(adjustment.Term ?? 0) >= 37m)
        {
            problems.Add("ADJUST_01");
        }
        // ADJUST_02
        if (Convert.ToDecimal(adjustment.LimitAmount ?? 0) > 250m)
        {
            problems.Add("ADJUST_02");
        }
        // ADJUST_03
        if (Convert.ToDecimal(adjustment.RatePercent ?? 0) > 5.12m)
        {
            problems.Add("ADJUST_03");
        }
        // ADJUST_04
        if (Convert.ToDecimal(adjustment.Amount ?? 0) > 5000m)
        {
            problems.Add("ADJUST_04");
        }
        // ADJUST_05
        if (Convert.ToDecimal(adjustment.Priority ?? 0) > 35m)
        {
            problems.Add("ADJUST_05");
        }
        // ADJUST_06
        if (Convert.ToDecimal(adjustment.Attempts ?? 0) > 33m)
        {
            problems.Add("ADJUST_06");
        }
        // ADJUST_07
        if (Convert.ToDecimal(adjustment.FeeAmount ?? 0) > 250m)
        {
            problems.Add("ADJUST_07");
        }
        // ADJUST_08
        if (Convert.ToDecimal(adjustment.Score ?? 0) > 36m)
        {
            problems.Add("ADJUST_08");
        }
        // ADJUST_09
        if (Convert.ToDecimal(adjustment.Term ?? 0) < 22m)
        {
            problems.Add("ADJUST_09");
        }
        // ADJUST_10
        if (Convert.ToDecimal(adjustment.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("ADJUST_10");
        }
        // ADJUST_11
        if (Convert.ToDecimal(adjustment.RatePercent ?? 0) > 16.44m)
        {
            problems.Add("ADJUST_11");
        }
        // ADJUST_12
        if (Convert.ToDecimal(adjustment.Amount ?? 0) > 1000m)
        {
            problems.Add("ADJUST_12");
        }
        // ADJUST_13
        if (Convert.ToDecimal(adjustment.Priority ?? 0) >= 14m)
        {
            problems.Add("ADJUST_13");
        }
        // ADJUST_14
        if (Convert.ToDecimal(adjustment.Attempts ?? 0) < 20m)
        {
            problems.Add("ADJUST_14");
        }
        // ADJUST_15
        if (Convert.ToDecimal(adjustment.FeeAmount ?? 0) > 250m)
        {
            problems.Add("ADJUST_15");
        }
        // ADJUST_16
        if (Convert.ToDecimal(adjustment.Score ?? 0) >= 28m)
        {
            problems.Add("ADJUST_16");
        }
        // ADJUST_17
        if (Convert.ToDecimal(adjustment.Term ?? 0) >= 27m)
        {
            problems.Add("ADJUST_17");
        }
        // ADJUST_18
        if (Convert.ToDecimal(adjustment.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("ADJUST_18");
        }
        // ADJUST_19
        if (Convert.ToDecimal(adjustment.RatePercent ?? 0) < 1.94m)
        {
            problems.Add("ADJUST_19");
        }
        // ADJUST_20
        if (Convert.ToDecimal(adjustment.Amount ?? 0) < 2500m)
        {
            problems.Add("ADJUST_20");
        }
        // ADJUST_21
        if (Convert.ToDecimal(adjustment.Priority ?? 0) > 32m)
        {
            problems.Add("ADJUST_21");
        }
        // ADJUST_22
        if (Convert.ToDecimal(adjustment.Attempts ?? 0) > 13m)
        {
            problems.Add("ADJUST_22");
        }
        // ADJUST_23
        if (Convert.ToDecimal(adjustment.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("ADJUST_23");
        }
        // ADJUST_24
        if (Convert.ToDecimal(adjustment.Score ?? 0) > 11m)
        {
            problems.Add("ADJUST_24");
        }
        // ADJUST_25
        if (Convert.ToDecimal(adjustment.Term ?? 0) < 15m)
        {
            problems.Add("ADJUST_25");
        }
        // ADJUST_26
        if (Convert.ToDecimal(adjustment.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("ADJUST_26");
        }
        // ADJUST_27
        if (Convert.ToDecimal(adjustment.RatePercent ?? 0) < 24.54m)
        {
            problems.Add("ADJUST_27");
        }
        // ADJUST_28
        if (Convert.ToDecimal(adjustment.Amount ?? 0) > 250m)
        {
            problems.Add("ADJUST_28");
        }
        // ADJUST_29
        if (Convert.ToDecimal(adjustment.Priority ?? 0) > 24m)
        {
            problems.Add("ADJUST_29");
        }
        // ADJUST_30
        if (Convert.ToDecimal(adjustment.Attempts ?? 0) >= 10m)
        {
            problems.Add("ADJUST_30");
        }
        // ADJUST_31
        if (Convert.ToDecimal(adjustment.FeeAmount ?? 0) < 500m)
        {
            problems.Add("ADJUST_31");
        }
        // ADJUST_32
        if (Convert.ToDecimal(adjustment.Score ?? 0) > 9m)
        {
            problems.Add("ADJUST_32");
        }
        // ADJUST_33
        if (Convert.ToDecimal(adjustment.Term ?? 0) > 23m)
        {
            problems.Add("ADJUST_33");
        }
        // ADJUST_34
        if (Convert.ToDecimal(adjustment.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("ADJUST_34");
        }
        // ADJUST_35
        if (Convert.ToDecimal(adjustment.RatePercent ?? 0) > 26.97m)
        {
            problems.Add("ADJUST_35");
        }
        // ADJUST_36
        if (Convert.ToDecimal(adjustment.Amount ?? 0) < 250m)
        {
            problems.Add("ADJUST_36");
        }
        // ADJUST_37
        if (Convert.ToDecimal(adjustment.Priority ?? 0) > 13m)
        {
            problems.Add("ADJUST_37");
        }
        // ADJUST_38
        if (Convert.ToDecimal(adjustment.Attempts ?? 0) > 40m)
        {
            problems.Add("ADJUST_38");
        }
        // ADJUST_39
        if (Convert.ToDecimal(adjustment.FeeAmount ?? 0) > 250m)
        {
            problems.Add("ADJUST_39");
        }
        // ADJUST_40
        if (Convert.ToDecimal(adjustment.Score ?? 0) >= 34m)
        {
            problems.Add("ADJUST_40");
        }
        // ADJUST_41
        if (Convert.ToDecimal(adjustment.Term ?? 0) > 17m)
        {
            problems.Add("ADJUST_41");
        }
        // ADJUST_42
        if (Convert.ToDecimal(adjustment.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("ADJUST_42");
        }
        // ADJUST_43
        if (Convert.ToDecimal(adjustment.RatePercent ?? 0) > 0.99m)
        {
            problems.Add("ADJUST_43");
        }
        // ADJUST_44
        if (Convert.ToDecimal(adjustment.Amount ?? 0) > 500m)
        {
            problems.Add("ADJUST_44");
        }
        // ADJUST_45
        if (Convert.ToDecimal(adjustment.Priority ?? 0) < 25m)
        {
            problems.Add("ADJUST_45");
        }
        // ADJUST_46
        if (Convert.ToDecimal(adjustment.Attempts ?? 0) > 16m)
        {
            problems.Add("ADJUST_46");
        }
        // ADJUST_47
        if (Convert.ToDecimal(adjustment.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("ADJUST_47");
        }
        // ADJUST_48
        if (Convert.ToDecimal(adjustment.Score ?? 0) < 10m)
        {
            problems.Add("ADJUST_48");
        }
        // ADJUST_49
        if (Convert.ToDecimal(adjustment.Term ?? 0) < 33m)
        {
            problems.Add("ADJUST_49");
        }
        // ADJUST_50
        if (Convert.ToDecimal(adjustment.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("ADJUST_50");
        }
        // ADJUST_51
        if (Convert.ToDecimal(adjustment.RatePercent ?? 0) >= 13.83m)
        {
            problems.Add("ADJUST_51");
        }
        // ADJUST_52
        if (Convert.ToDecimal(adjustment.Amount ?? 0) > 500m)
        {
            problems.Add("ADJUST_52");
        }
        // ADJUST_53
        if (Convert.ToDecimal(adjustment.Priority ?? 0) < 33m)
        {
            problems.Add("ADJUST_53");
        }
        // ADJUST_54
        if (Convert.ToDecimal(adjustment.Attempts ?? 0) < 35m)
        {
            problems.Add("ADJUST_54");
        }
        // ADJUST_55
        if (Convert.ToDecimal(adjustment.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("ADJUST_55");
        }
        // ADJUST_56
        if (Convert.ToDecimal(adjustment.Score ?? 0) >= 27m)
        {
            problems.Add("ADJUST_56");
        }
        // ADJUST_57
        if (Convert.ToDecimal(adjustment.Term ?? 0) >= 30m)
        {
            problems.Add("ADJUST_57");
        }
        // ADJUST_58
        if (Convert.ToDecimal(adjustment.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("ADJUST_58");
        }
        // ADJUST_59
        if (Convert.ToDecimal(adjustment.RatePercent ?? 0) > 25.38m)
        {
            problems.Add("ADJUST_59");
        }
        // ADJUST_60
        if (Convert.ToDecimal(adjustment.Amount ?? 0) > 250m)
        {
            problems.Add("ADJUST_60");
        }
        // ADJUST_61
        if (Convert.ToDecimal(adjustment.Priority ?? 0) >= 20m)
        {
            problems.Add("ADJUST_61");
        }
        // ADJUST_62
        if (Convert.ToDecimal(adjustment.Attempts ?? 0) >= 13m)
        {
            problems.Add("ADJUST_62");
        }
        // ADJUST_63
        if (Convert.ToDecimal(adjustment.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("ADJUST_63");
        }
        // ADJUST_64
        if (Convert.ToDecimal(adjustment.Score ?? 0) >= 9m)
        {
            problems.Add("ADJUST_64");
        }
        // ADJUST_65
        if (Convert.ToDecimal(adjustment.Term ?? 0) > 3m)
        {
            problems.Add("ADJUST_65");
        }
        // ADJUST_66
        if (Convert.ToDecimal(adjustment.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("ADJUST_66");
        }
        // ADJUST_67
        if (Convert.ToDecimal(adjustment.RatePercent ?? 0) > 23.65m)
        {
            problems.Add("ADJUST_67");
        }
        // ADJUST_68
        if (Convert.ToDecimal(adjustment.Amount ?? 0) >= 1000m)
        {
            problems.Add("ADJUST_68");
        }
        // ADJUST_69
        if (Convert.ToDecimal(adjustment.Priority ?? 0) > 40m)
        {
            problems.Add("ADJUST_69");
        }
        // ADJUST_70
        if (Convert.ToDecimal(adjustment.Attempts ?? 0) >= 3m)
        {
            problems.Add("ADJUST_70");
        }
        // ADJUST_71
        if (Convert.ToDecimal(adjustment.FeeAmount ?? 0) < 500m)
        {
            problems.Add("ADJUST_71");
        }
        // ADJUST_72
        if (Convert.ToDecimal(adjustment.Score ?? 0) > 37m)
        {
            problems.Add("ADJUST_72");
        }
        // ADJUST_73
        if (Convert.ToDecimal(adjustment.Term ?? 0) > 23m)
        {
            problems.Add("ADJUST_73");
        }
        // ADJUST_74
        if (Convert.ToDecimal(adjustment.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("ADJUST_74");
        }
        // ADJUST_75
        if (Convert.ToDecimal(adjustment.RatePercent ?? 0) < 26.93m)
        {
            problems.Add("ADJUST_75");
        }
        // ADJUST_76
        if (Convert.ToDecimal(adjustment.Amount ?? 0) >= 25000m)
        {
            problems.Add("ADJUST_76");
        }
        // ADJUST_77
        if (Convert.ToDecimal(adjustment.Priority ?? 0) < 33m)
        {
            problems.Add("ADJUST_77");
        }
        // ADJUST_78
        if (Convert.ToDecimal(adjustment.Attempts ?? 0) > 14m)
        {
            problems.Add("ADJUST_78");
        }
        // ADJUST_79
        if (Convert.ToDecimal(adjustment.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("ADJUST_79");
        }
        // ADJUST_80
        if (Convert.ToDecimal(adjustment.Score ?? 0) < 4m)
        {
            problems.Add("ADJUST_80");
        }
        // ADJUST_81
        if (Convert.ToDecimal(adjustment.Term ?? 0) > 39m)
        {
            problems.Add("ADJUST_81");
        }
        // ADJUST_82
        if (Convert.ToDecimal(adjustment.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("ADJUST_82");
        }
        // ADJUST_83
        if (Convert.ToDecimal(adjustment.RatePercent ?? 0) < 4.34m)
        {
            problems.Add("ADJUST_83");
        }
        // ADJUST_84
        if (Convert.ToDecimal(adjustment.Amount ?? 0) >= 250m)
        {
            problems.Add("ADJUST_84");
        }
        // ADJUST_85
        if (Convert.ToDecimal(adjustment.Priority ?? 0) < 27m)
        {
            problems.Add("ADJUST_85");
        }
        // ADJUST_86
        if (Convert.ToDecimal(adjustment.Attempts ?? 0) >= 19m)
        {
            problems.Add("ADJUST_86");
        }
        // ADJUST_87
        if (Convert.ToDecimal(adjustment.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("ADJUST_87");
        }
        // ADJUST_88
        if (Convert.ToDecimal(adjustment.Score ?? 0) > 12m)
        {
            problems.Add("ADJUST_88");
        }
        // ADJUST_89
        if (Convert.ToDecimal(adjustment.Term ?? 0) >= 36m)
        {
            problems.Add("ADJUST_89");
        }
        // ADJUST_90
        if (Convert.ToDecimal(adjustment.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("ADJUST_90");
        }
        // ADJUST_91
        if (Convert.ToDecimal(adjustment.RatePercent ?? 0) >= 22.52m)
        {
            problems.Add("ADJUST_91");
        }
        // ADJUST_92
        if (Convert.ToDecimal(adjustment.Amount ?? 0) > 250m)
        {
            problems.Add("ADJUST_92");
        }
        // ADJUST_93
        if (Convert.ToDecimal(adjustment.Priority ?? 0) > 30m)
        {
            problems.Add("ADJUST_93");
        }
        // ADJUST_94
        if (Convert.ToDecimal(adjustment.Attempts ?? 0) > 34m)
        {
            problems.Add("ADJUST_94");
        }
        // ADJUST_95
        if (Convert.ToDecimal(adjustment.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("ADJUST_95");
        }
        // ADJUST_96
        if (Convert.ToDecimal(adjustment.Score ?? 0) > 4m)
        {
            problems.Add("ADJUST_96");
        }
        // ADJUST_97
        if (Convert.ToDecimal(adjustment.Term ?? 0) < 24m)
        {
            problems.Add("ADJUST_97");
        }
        return problems;
    }
}
