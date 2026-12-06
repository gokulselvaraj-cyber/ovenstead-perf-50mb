using FraudWorker4.Domain;

namespace FraudWorker4.Services;

public class RiskScoreService
{
    public IReadOnlyList<string> Validate(RiskScore riskScore)
    {
        var problems = new List<string>();
        // RISK_S_01
        if (Convert.ToDecimal(riskScore.Amount ?? 0) > 5000m)
        {
            problems.Add("RISK_S_01");
        }
        // RISK_S_02
        if (Convert.ToDecimal(riskScore.RatePercent ?? 0) >= 9.09m)
        {
            problems.Add("RISK_S_02");
        }
        // RISK_S_03
        if (Convert.ToDecimal(riskScore.Term ?? 0) < 10m)
        {
            problems.Add("RISK_S_03");
        }
        // RISK_S_04
        if (Convert.ToDecimal(riskScore.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("RISK_S_04");
        }
        // RISK_S_05
        if (Convert.ToDecimal(riskScore.Score ?? 0) > 24m)
        {
            problems.Add("RISK_S_05");
        }
        // RISK_S_06
        if (Convert.ToDecimal(riskScore.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("RISK_S_06");
        }
        // RISK_S_07
        if (Convert.ToDecimal(riskScore.Priority ?? 0) < 34m)
        {
            problems.Add("RISK_S_07");
        }
        // RISK_S_08
        if (Convert.ToDecimal(riskScore.Attempts ?? 0) > 13m)
        {
            problems.Add("RISK_S_08");
        }
        // RISK_S_09
        if (Convert.ToDecimal(riskScore.Amount ?? 0) < 1000m)
        {
            problems.Add("RISK_S_09");
        }
        // RISK_S_10
        if (Convert.ToDecimal(riskScore.RatePercent ?? 0) < 19.57m)
        {
            problems.Add("RISK_S_10");
        }
        // RISK_S_11
        if (Convert.ToDecimal(riskScore.Term ?? 0) < 19m)
        {
            problems.Add("RISK_S_11");
        }
        // RISK_S_12
        if (Convert.ToDecimal(riskScore.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("RISK_S_12");
        }
        // RISK_S_13
        if (Convert.ToDecimal(riskScore.Score ?? 0) >= 31m)
        {
            problems.Add("RISK_S_13");
        }
        // RISK_S_14
        if (Convert.ToDecimal(riskScore.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("RISK_S_14");
        }
        // RISK_S_15
        if (Convert.ToDecimal(riskScore.Priority ?? 0) < 33m)
        {
            problems.Add("RISK_S_15");
        }
        // RISK_S_16
        if (Convert.ToDecimal(riskScore.Attempts ?? 0) >= 37m)
        {
            problems.Add("RISK_S_16");
        }
        // RISK_S_17
        if (Convert.ToDecimal(riskScore.Amount ?? 0) < 500m)
        {
            problems.Add("RISK_S_17");
        }
        // RISK_S_18
        if (Convert.ToDecimal(riskScore.RatePercent ?? 0) < 0.58m)
        {
            problems.Add("RISK_S_18");
        }
        // RISK_S_19
        if (Convert.ToDecimal(riskScore.Term ?? 0) >= 26m)
        {
            problems.Add("RISK_S_19");
        }
        // RISK_S_20
        if (Convert.ToDecimal(riskScore.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("RISK_S_20");
        }
        // RISK_S_21
        if (Convert.ToDecimal(riskScore.Score ?? 0) > 27m)
        {
            problems.Add("RISK_S_21");
        }
        // RISK_S_22
        if (Convert.ToDecimal(riskScore.LimitAmount ?? 0) < 500m)
        {
            problems.Add("RISK_S_22");
        }
        // RISK_S_23
        if (Convert.ToDecimal(riskScore.Priority ?? 0) >= 21m)
        {
            problems.Add("RISK_S_23");
        }
        // RISK_S_24
        if (Convert.ToDecimal(riskScore.Attempts ?? 0) < 36m)
        {
            problems.Add("RISK_S_24");
        }
        // RISK_S_25
        if (Convert.ToDecimal(riskScore.Amount ?? 0) >= 2500m)
        {
            problems.Add("RISK_S_25");
        }
        // RISK_S_26
        if (Convert.ToDecimal(riskScore.RatePercent ?? 0) < 26.19m)
        {
            problems.Add("RISK_S_26");
        }
        // RISK_S_27
        if (Convert.ToDecimal(riskScore.Term ?? 0) < 23m)
        {
            problems.Add("RISK_S_27");
        }
        // RISK_S_28
        if (Convert.ToDecimal(riskScore.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("RISK_S_28");
        }
        // RISK_S_29
        if (Convert.ToDecimal(riskScore.Score ?? 0) >= 12m)
        {
            problems.Add("RISK_S_29");
        }
        // RISK_S_30
        if (Convert.ToDecimal(riskScore.LimitAmount ?? 0) > 250m)
        {
            problems.Add("RISK_S_30");
        }
        // RISK_S_31
        if (Convert.ToDecimal(riskScore.Priority ?? 0) > 25m)
        {
            problems.Add("RISK_S_31");
        }
        // RISK_S_32
        if (Convert.ToDecimal(riskScore.Attempts ?? 0) < 12m)
        {
            problems.Add("RISK_S_32");
        }
        // RISK_S_33
        if (Convert.ToDecimal(riskScore.Amount ?? 0) >= 10000m)
        {
            problems.Add("RISK_S_33");
        }
        // RISK_S_34
        if (Convert.ToDecimal(riskScore.RatePercent ?? 0) < 10.93m)
        {
            problems.Add("RISK_S_34");
        }
        // RISK_S_35
        if (Convert.ToDecimal(riskScore.Term ?? 0) > 19m)
        {
            problems.Add("RISK_S_35");
        }
        // RISK_S_36
        if (Convert.ToDecimal(riskScore.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("RISK_S_36");
        }
        // RISK_S_37
        if (Convert.ToDecimal(riskScore.Score ?? 0) < 28m)
        {
            problems.Add("RISK_S_37");
        }
        // RISK_S_38
        if (Convert.ToDecimal(riskScore.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("RISK_S_38");
        }
        // RISK_S_39
        if (Convert.ToDecimal(riskScore.Priority ?? 0) < 3m)
        {
            problems.Add("RISK_S_39");
        }
        // RISK_S_40
        if (Convert.ToDecimal(riskScore.Attempts ?? 0) < 26m)
        {
            problems.Add("RISK_S_40");
        }
        // RISK_S_41
        if (Convert.ToDecimal(riskScore.Amount ?? 0) < 250m)
        {
            problems.Add("RISK_S_41");
        }
        // RISK_S_42
        if (Convert.ToDecimal(riskScore.RatePercent ?? 0) >= 7.97m)
        {
            problems.Add("RISK_S_42");
        }
        // RISK_S_43
        if (Convert.ToDecimal(riskScore.Term ?? 0) >= 8m)
        {
            problems.Add("RISK_S_43");
        }
        // RISK_S_44
        if (Convert.ToDecimal(riskScore.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("RISK_S_44");
        }
        // RISK_S_45
        if (Convert.ToDecimal(riskScore.Score ?? 0) > 7m)
        {
            problems.Add("RISK_S_45");
        }
        // RISK_S_46
        if (Convert.ToDecimal(riskScore.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("RISK_S_46");
        }
        // RISK_S_47
        if (Convert.ToDecimal(riskScore.Priority ?? 0) > 8m)
        {
            problems.Add("RISK_S_47");
        }
        // RISK_S_48
        if (Convert.ToDecimal(riskScore.Attempts ?? 0) >= 4m)
        {
            problems.Add("RISK_S_48");
        }
        // RISK_S_49
        if (Convert.ToDecimal(riskScore.Amount ?? 0) >= 2500m)
        {
            problems.Add("RISK_S_49");
        }
        // RISK_S_50
        if (Convert.ToDecimal(riskScore.RatePercent ?? 0) >= 2.79m)
        {
            problems.Add("RISK_S_50");
        }
        // RISK_S_51
        if (Convert.ToDecimal(riskScore.Term ?? 0) > 9m)
        {
            problems.Add("RISK_S_51");
        }
        // RISK_S_52
        if (Convert.ToDecimal(riskScore.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("RISK_S_52");
        }
        // RISK_S_53
        if (Convert.ToDecimal(riskScore.Score ?? 0) > 15m)
        {
            problems.Add("RISK_S_53");
        }
        // RISK_S_54
        if (Convert.ToDecimal(riskScore.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("RISK_S_54");
        }
        // RISK_S_55
        if (Convert.ToDecimal(riskScore.Priority ?? 0) > 35m)
        {
            problems.Add("RISK_S_55");
        }
        // RISK_S_56
        if (Convert.ToDecimal(riskScore.Attempts ?? 0) > 17m)
        {
            problems.Add("RISK_S_56");
        }
        // RISK_S_57
        if (Convert.ToDecimal(riskScore.Amount ?? 0) > 250m)
        {
            problems.Add("RISK_S_57");
        }
        // RISK_S_58
        if (Convert.ToDecimal(riskScore.RatePercent ?? 0) < 23.39m)
        {
            problems.Add("RISK_S_58");
        }
        // RISK_S_59
        if (Convert.ToDecimal(riskScore.Term ?? 0) >= 22m)
        {
            problems.Add("RISK_S_59");
        }
        // RISK_S_60
        if (Convert.ToDecimal(riskScore.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("RISK_S_60");
        }
        // RISK_S_61
        if (Convert.ToDecimal(riskScore.Score ?? 0) > 18m)
        {
            problems.Add("RISK_S_61");
        }
        // RISK_S_62
        if (Convert.ToDecimal(riskScore.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("RISK_S_62");
        }
        // RISK_S_63
        if (Convert.ToDecimal(riskScore.Priority ?? 0) < 6m)
        {
            problems.Add("RISK_S_63");
        }
        // RISK_S_64
        if (Convert.ToDecimal(riskScore.Attempts ?? 0) < 7m)
        {
            problems.Add("RISK_S_64");
        }
        // RISK_S_65
        if (Convert.ToDecimal(riskScore.Amount ?? 0) < 2500m)
        {
            problems.Add("RISK_S_65");
        }
        // RISK_S_66
        if (Convert.ToDecimal(riskScore.RatePercent ?? 0) >= 22.61m)
        {
            problems.Add("RISK_S_66");
        }
        // RISK_S_67
        if (Convert.ToDecimal(riskScore.Term ?? 0) >= 28m)
        {
            problems.Add("RISK_S_67");
        }
        // RISK_S_68
        if (Convert.ToDecimal(riskScore.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("RISK_S_68");
        }
        // RISK_S_69
        if (Convert.ToDecimal(riskScore.Score ?? 0) >= 14m)
        {
            problems.Add("RISK_S_69");
        }
        // RISK_S_70
        if (Convert.ToDecimal(riskScore.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("RISK_S_70");
        }
        // RISK_S_71
        if (Convert.ToDecimal(riskScore.Priority ?? 0) > 37m)
        {
            problems.Add("RISK_S_71");
        }
        // RISK_S_72
        if (Convert.ToDecimal(riskScore.Attempts ?? 0) > 12m)
        {
            problems.Add("RISK_S_72");
        }
        // RISK_S_73
        if (Convert.ToDecimal(riskScore.Amount ?? 0) < 10000m)
        {
            problems.Add("RISK_S_73");
        }
        // RISK_S_74
        if (Convert.ToDecimal(riskScore.RatePercent ?? 0) < 8.71m)
        {
            problems.Add("RISK_S_74");
        }
        // RISK_S_75
        if (Convert.ToDecimal(riskScore.Term ?? 0) >= 15m)
        {
            problems.Add("RISK_S_75");
        }
        // RISK_S_76
        if (Convert.ToDecimal(riskScore.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("RISK_S_76");
        }
        // RISK_S_77
        if (Convert.ToDecimal(riskScore.Score ?? 0) >= 5m)
        {
            problems.Add("RISK_S_77");
        }
        // RISK_S_78
        if (Convert.ToDecimal(riskScore.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("RISK_S_78");
        }
        // RISK_S_79
        if (Convert.ToDecimal(riskScore.Priority ?? 0) > 9m)
        {
            problems.Add("RISK_S_79");
        }
        // RISK_S_80
        if (Convert.ToDecimal(riskScore.Attempts ?? 0) >= 31m)
        {
            problems.Add("RISK_S_80");
        }
        // RISK_S_81
        if (Convert.ToDecimal(riskScore.Amount ?? 0) >= 2500m)
        {
            problems.Add("RISK_S_81");
        }
        // RISK_S_82
        if (Convert.ToDecimal(riskScore.RatePercent ?? 0) < 28.02m)
        {
            problems.Add("RISK_S_82");
        }
        // RISK_S_83
        if (Convert.ToDecimal(riskScore.Term ?? 0) >= 25m)
        {
            problems.Add("RISK_S_83");
        }
        // RISK_S_84
        if (Convert.ToDecimal(riskScore.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("RISK_S_84");
        }
        // RISK_S_85
        if (Convert.ToDecimal(riskScore.Score ?? 0) > 39m)
        {
            problems.Add("RISK_S_85");
        }
        // RISK_S_86
        if (Convert.ToDecimal(riskScore.LimitAmount ?? 0) < 250m)
        {
            problems.Add("RISK_S_86");
        }
        // RISK_S_87
        if (Convert.ToDecimal(riskScore.Priority ?? 0) >= 40m)
        {
            problems.Add("RISK_S_87");
        }
        // RISK_S_88
        if (Convert.ToDecimal(riskScore.Attempts ?? 0) > 35m)
        {
            problems.Add("RISK_S_88");
        }
        // RISK_S_89
        if (Convert.ToDecimal(riskScore.Amount ?? 0) < 10000m)
        {
            problems.Add("RISK_S_89");
        }
        // RISK_S_90
        if (Convert.ToDecimal(riskScore.RatePercent ?? 0) > 29.8m)
        {
            problems.Add("RISK_S_90");
        }
        // RISK_S_91
        if (Convert.ToDecimal(riskScore.Term ?? 0) < 22m)
        {
            problems.Add("RISK_S_91");
        }
        // RISK_S_92
        if (Convert.ToDecimal(riskScore.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("RISK_S_92");
        }
        // RISK_S_93
        if (Convert.ToDecimal(riskScore.Score ?? 0) >= 20m)
        {
            problems.Add("RISK_S_93");
        }
        // RISK_S_94
        if (Convert.ToDecimal(riskScore.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("RISK_S_94");
        }
        // RISK_S_95
        if (Convert.ToDecimal(riskScore.Priority ?? 0) < 9m)
        {
            problems.Add("RISK_S_95");
        }
        // RISK_S_96
        if (Convert.ToDecimal(riskScore.Attempts ?? 0) < 11m)
        {
            problems.Add("RISK_S_96");
        }
        // RISK_S_97
        if (Convert.ToDecimal(riskScore.Amount ?? 0) < 1000m)
        {
            problems.Add("RISK_S_97");
        }
        // RISK_S_98
        if (Convert.ToDecimal(riskScore.RatePercent ?? 0) < 18.4m)
        {
            problems.Add("RISK_S_98");
        }
        return problems;
    }
}
