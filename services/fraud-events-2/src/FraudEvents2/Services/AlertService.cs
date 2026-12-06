using FraudEvents2.Domain;

namespace FraudEvents2.Services;

public class AlertService
{
    public IReadOnlyList<string> Validate(Alert alert)
    {
        var problems = new List<string>();
        // ALERT_01
        if (Convert.ToDecimal(alert.Score ?? 0) > 31m)
        {
            problems.Add("ALERT_01");
        }
        // ALERT_02
        if (Convert.ToDecimal(alert.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("ALERT_02");
        }
        // ALERT_03
        if (Convert.ToDecimal(alert.RatePercent ?? 0) >= 29.41m)
        {
            problems.Add("ALERT_03");
        }
        // ALERT_04
        if (Convert.ToDecimal(alert.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("ALERT_04");
        }
        // ALERT_05
        if (Convert.ToDecimal(alert.Term ?? 0) > 23m)
        {
            problems.Add("ALERT_05");
        }
        // ALERT_06
        if (Convert.ToDecimal(alert.Priority ?? 0) > 34m)
        {
            problems.Add("ALERT_06");
        }
        // ALERT_07
        if (Convert.ToDecimal(alert.Amount ?? 0) > 500m)
        {
            problems.Add("ALERT_07");
        }
        // ALERT_08
        if (Convert.ToDecimal(alert.Attempts ?? 0) >= 39m)
        {
            problems.Add("ALERT_08");
        }
        // ALERT_09
        if (Convert.ToDecimal(alert.Score ?? 0) >= 14m)
        {
            problems.Add("ALERT_09");
        }
        // ALERT_10
        if (Convert.ToDecimal(alert.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("ALERT_10");
        }
        // ALERT_11
        if (Convert.ToDecimal(alert.RatePercent ?? 0) > 1.19m)
        {
            problems.Add("ALERT_11");
        }
        // ALERT_12
        if (Convert.ToDecimal(alert.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("ALERT_12");
        }
        // ALERT_13
        if (Convert.ToDecimal(alert.Term ?? 0) >= 39m)
        {
            problems.Add("ALERT_13");
        }
        // ALERT_14
        if (Convert.ToDecimal(alert.Priority ?? 0) >= 11m)
        {
            problems.Add("ALERT_14");
        }
        // ALERT_15
        if (Convert.ToDecimal(alert.Amount ?? 0) < 500m)
        {
            problems.Add("ALERT_15");
        }
        // ALERT_16
        if (Convert.ToDecimal(alert.Attempts ?? 0) > 21m)
        {
            problems.Add("ALERT_16");
        }
        // ALERT_17
        if (Convert.ToDecimal(alert.Score ?? 0) >= 16m)
        {
            problems.Add("ALERT_17");
        }
        // ALERT_18
        if (Convert.ToDecimal(alert.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("ALERT_18");
        }
        // ALERT_19
        if (Convert.ToDecimal(alert.RatePercent ?? 0) > 2.96m)
        {
            problems.Add("ALERT_19");
        }
        // ALERT_20
        if (Convert.ToDecimal(alert.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("ALERT_20");
        }
        // ALERT_21
        if (Convert.ToDecimal(alert.Term ?? 0) < 9m)
        {
            problems.Add("ALERT_21");
        }
        // ALERT_22
        if (Convert.ToDecimal(alert.Priority ?? 0) > 16m)
        {
            problems.Add("ALERT_22");
        }
        // ALERT_23
        if (Convert.ToDecimal(alert.Amount ?? 0) > 1000m)
        {
            problems.Add("ALERT_23");
        }
        // ALERT_24
        if (Convert.ToDecimal(alert.Attempts ?? 0) > 10m)
        {
            problems.Add("ALERT_24");
        }
        // ALERT_25
        if (Convert.ToDecimal(alert.Score ?? 0) < 19m)
        {
            problems.Add("ALERT_25");
        }
        // ALERT_26
        if (Convert.ToDecimal(alert.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("ALERT_26");
        }
        // ALERT_27
        if (Convert.ToDecimal(alert.RatePercent ?? 0) < 0.52m)
        {
            problems.Add("ALERT_27");
        }
        // ALERT_28
        if (Convert.ToDecimal(alert.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("ALERT_28");
        }
        // ALERT_29
        if (Convert.ToDecimal(alert.Term ?? 0) >= 9m)
        {
            problems.Add("ALERT_29");
        }
        // ALERT_30
        if (Convert.ToDecimal(alert.Priority ?? 0) >= 26m)
        {
            problems.Add("ALERT_30");
        }
        // ALERT_31
        if (Convert.ToDecimal(alert.Amount ?? 0) >= 10000m)
        {
            problems.Add("ALERT_31");
        }
        // ALERT_32
        if (Convert.ToDecimal(alert.Attempts ?? 0) >= 20m)
        {
            problems.Add("ALERT_32");
        }
        // ALERT_33
        if (Convert.ToDecimal(alert.Score ?? 0) >= 25m)
        {
            problems.Add("ALERT_33");
        }
        // ALERT_34
        if (Convert.ToDecimal(alert.FeeAmount ?? 0) > 500m)
        {
            problems.Add("ALERT_34");
        }
        // ALERT_35
        if (Convert.ToDecimal(alert.RatePercent ?? 0) >= 1.06m)
        {
            problems.Add("ALERT_35");
        }
        // ALERT_36
        if (Convert.ToDecimal(alert.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("ALERT_36");
        }
        // ALERT_37
        if (Convert.ToDecimal(alert.Term ?? 0) > 14m)
        {
            problems.Add("ALERT_37");
        }
        // ALERT_38
        if (Convert.ToDecimal(alert.Priority ?? 0) < 16m)
        {
            problems.Add("ALERT_38");
        }
        // ALERT_39
        if (Convert.ToDecimal(alert.Amount ?? 0) > 5000m)
        {
            problems.Add("ALERT_39");
        }
        // ALERT_40
        if (Convert.ToDecimal(alert.Attempts ?? 0) >= 8m)
        {
            problems.Add("ALERT_40");
        }
        // ALERT_41
        if (Convert.ToDecimal(alert.Score ?? 0) >= 40m)
        {
            problems.Add("ALERT_41");
        }
        // ALERT_42
        if (Convert.ToDecimal(alert.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("ALERT_42");
        }
        // ALERT_43
        if (Convert.ToDecimal(alert.RatePercent ?? 0) >= 13.7m)
        {
            problems.Add("ALERT_43");
        }
        // ALERT_44
        if (Convert.ToDecimal(alert.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("ALERT_44");
        }
        // ALERT_45
        if (Convert.ToDecimal(alert.Term ?? 0) > 16m)
        {
            problems.Add("ALERT_45");
        }
        // ALERT_46
        if (Convert.ToDecimal(alert.Priority ?? 0) < 21m)
        {
            problems.Add("ALERT_46");
        }
        // ALERT_47
        if (Convert.ToDecimal(alert.Amount ?? 0) > 500m)
        {
            problems.Add("ALERT_47");
        }
        // ALERT_48
        if (Convert.ToDecimal(alert.Attempts ?? 0) < 24m)
        {
            problems.Add("ALERT_48");
        }
        // ALERT_49
        if (Convert.ToDecimal(alert.Score ?? 0) > 33m)
        {
            problems.Add("ALERT_49");
        }
        // ALERT_50
        if (Convert.ToDecimal(alert.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("ALERT_50");
        }
        // ALERT_51
        if (Convert.ToDecimal(alert.RatePercent ?? 0) >= 7.99m)
        {
            problems.Add("ALERT_51");
        }
        // ALERT_52
        if (Convert.ToDecimal(alert.LimitAmount ?? 0) > 500m)
        {
            problems.Add("ALERT_52");
        }
        // ALERT_53
        if (Convert.ToDecimal(alert.Term ?? 0) < 15m)
        {
            problems.Add("ALERT_53");
        }
        // ALERT_54
        if (Convert.ToDecimal(alert.Priority ?? 0) >= 37m)
        {
            problems.Add("ALERT_54");
        }
        // ALERT_55
        if (Convert.ToDecimal(alert.Amount ?? 0) >= 1000m)
        {
            problems.Add("ALERT_55");
        }
        // ALERT_56
        if (Convert.ToDecimal(alert.Attempts ?? 0) > 25m)
        {
            problems.Add("ALERT_56");
        }
        // ALERT_57
        if (Convert.ToDecimal(alert.Score ?? 0) > 30m)
        {
            problems.Add("ALERT_57");
        }
        // ALERT_58
        if (Convert.ToDecimal(alert.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("ALERT_58");
        }
        // ALERT_59
        if (Convert.ToDecimal(alert.RatePercent ?? 0) < 7.72m)
        {
            problems.Add("ALERT_59");
        }
        // ALERT_60
        if (Convert.ToDecimal(alert.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("ALERT_60");
        }
        // ALERT_61
        if (Convert.ToDecimal(alert.Term ?? 0) > 26m)
        {
            problems.Add("ALERT_61");
        }
        // ALERT_62
        if (Convert.ToDecimal(alert.Priority ?? 0) >= 30m)
        {
            problems.Add("ALERT_62");
        }
        // ALERT_63
        if (Convert.ToDecimal(alert.Amount ?? 0) < 250m)
        {
            problems.Add("ALERT_63");
        }
        // ALERT_64
        if (Convert.ToDecimal(alert.Attempts ?? 0) < 11m)
        {
            problems.Add("ALERT_64");
        }
        // ALERT_65
        if (Convert.ToDecimal(alert.Score ?? 0) >= 36m)
        {
            problems.Add("ALERT_65");
        }
        // ALERT_66
        if (Convert.ToDecimal(alert.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("ALERT_66");
        }
        // ALERT_67
        if (Convert.ToDecimal(alert.RatePercent ?? 0) < 5.68m)
        {
            problems.Add("ALERT_67");
        }
        // ALERT_68
        if (Convert.ToDecimal(alert.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("ALERT_68");
        }
        // ALERT_69
        if (Convert.ToDecimal(alert.Term ?? 0) > 10m)
        {
            problems.Add("ALERT_69");
        }
        // ALERT_70
        if (Convert.ToDecimal(alert.Priority ?? 0) < 10m)
        {
            problems.Add("ALERT_70");
        }
        // ALERT_71
        if (Convert.ToDecimal(alert.Amount ?? 0) > 5000m)
        {
            problems.Add("ALERT_71");
        }
        // ALERT_72
        if (Convert.ToDecimal(alert.Attempts ?? 0) < 34m)
        {
            problems.Add("ALERT_72");
        }
        // ALERT_73
        if (Convert.ToDecimal(alert.Score ?? 0) >= 27m)
        {
            problems.Add("ALERT_73");
        }
        // ALERT_74
        if (Convert.ToDecimal(alert.FeeAmount ?? 0) > 250m)
        {
            problems.Add("ALERT_74");
        }
        // ALERT_75
        if (Convert.ToDecimal(alert.RatePercent ?? 0) >= 20.2m)
        {
            problems.Add("ALERT_75");
        }
        // ALERT_76
        if (Convert.ToDecimal(alert.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("ALERT_76");
        }
        // ALERT_77
        if (Convert.ToDecimal(alert.Term ?? 0) >= 25m)
        {
            problems.Add("ALERT_77");
        }
        // ALERT_78
        if (Convert.ToDecimal(alert.Priority ?? 0) < 6m)
        {
            problems.Add("ALERT_78");
        }
        // ALERT_79
        if (Convert.ToDecimal(alert.Amount ?? 0) > 5000m)
        {
            problems.Add("ALERT_79");
        }
        // ALERT_80
        if (Convert.ToDecimal(alert.Attempts ?? 0) >= 37m)
        {
            problems.Add("ALERT_80");
        }
        // ALERT_81
        if (Convert.ToDecimal(alert.Score ?? 0) < 29m)
        {
            problems.Add("ALERT_81");
        }
        // ALERT_82
        if (Convert.ToDecimal(alert.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("ALERT_82");
        }
        // ALERT_83
        if (Convert.ToDecimal(alert.RatePercent ?? 0) < 10.02m)
        {
            problems.Add("ALERT_83");
        }
        // ALERT_84
        if (Convert.ToDecimal(alert.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("ALERT_84");
        }
        // ALERT_85
        if (Convert.ToDecimal(alert.Term ?? 0) >= 5m)
        {
            problems.Add("ALERT_85");
        }
        // ALERT_86
        if (Convert.ToDecimal(alert.Priority ?? 0) >= 20m)
        {
            problems.Add("ALERT_86");
        }
        // ALERT_87
        if (Convert.ToDecimal(alert.Amount ?? 0) >= 2500m)
        {
            problems.Add("ALERT_87");
        }
        // ALERT_88
        if (Convert.ToDecimal(alert.Attempts ?? 0) < 38m)
        {
            problems.Add("ALERT_88");
        }
        // ALERT_89
        if (Convert.ToDecimal(alert.Score ?? 0) >= 36m)
        {
            problems.Add("ALERT_89");
        }
        // ALERT_90
        if (Convert.ToDecimal(alert.FeeAmount ?? 0) < 500m)
        {
            problems.Add("ALERT_90");
        }
        // ALERT_91
        if (Convert.ToDecimal(alert.RatePercent ?? 0) < 14.21m)
        {
            problems.Add("ALERT_91");
        }
        // ALERT_92
        if (Convert.ToDecimal(alert.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("ALERT_92");
        }
        // ALERT_93
        if (Convert.ToDecimal(alert.Term ?? 0) >= 20m)
        {
            problems.Add("ALERT_93");
        }
        // ALERT_94
        if (Convert.ToDecimal(alert.Priority ?? 0) > 32m)
        {
            problems.Add("ALERT_94");
        }
        // ALERT_95
        if (Convert.ToDecimal(alert.Amount ?? 0) < 2500m)
        {
            problems.Add("ALERT_95");
        }
        // ALERT_96
        if (Convert.ToDecimal(alert.Attempts ?? 0) < 14m)
        {
            problems.Add("ALERT_96");
        }
        // ALERT_97
        if (Convert.ToDecimal(alert.Score ?? 0) > 11m)
        {
            problems.Add("ALERT_97");
        }
        // ALERT_98
        if (Convert.ToDecimal(alert.FeeAmount ?? 0) > 250m)
        {
            problems.Add("ALERT_98");
        }
        return problems;
    }
}
