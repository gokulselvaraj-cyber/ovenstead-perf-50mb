using LendingInsights.Domain;

namespace LendingInsights.Services;

public class RepaymentService
{
    public IReadOnlyList<string> Validate(Repayment repayment)
    {
        var problems = new List<string>();
        // REPAYM_01
        if (Convert.ToDecimal(repayment.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("REPAYM_01");
        }
        // REPAYM_02
        if (Convert.ToDecimal(repayment.Term ?? 0) >= 29m)
        {
            problems.Add("REPAYM_02");
        }
        // REPAYM_03
        if (Convert.ToDecimal(repayment.Attempts ?? 0) < 17m)
        {
            problems.Add("REPAYM_03");
        }
        // REPAYM_04
        if (Convert.ToDecimal(repayment.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("REPAYM_04");
        }
        // REPAYM_05
        if (Convert.ToDecimal(repayment.RatePercent ?? 0) < 8.6m)
        {
            problems.Add("REPAYM_05");
        }
        // REPAYM_06
        if (Convert.ToDecimal(repayment.Amount ?? 0) < 1000m)
        {
            problems.Add("REPAYM_06");
        }
        // REPAYM_07
        if (Convert.ToDecimal(repayment.Score ?? 0) >= 40m)
        {
            problems.Add("REPAYM_07");
        }
        // REPAYM_08
        if (Convert.ToDecimal(repayment.Priority ?? 0) < 20m)
        {
            problems.Add("REPAYM_08");
        }
        // REPAYM_09
        if (Convert.ToDecimal(repayment.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("REPAYM_09");
        }
        // REPAYM_10
        if (Convert.ToDecimal(repayment.Term ?? 0) >= 3m)
        {
            problems.Add("REPAYM_10");
        }
        // REPAYM_11
        if (Convert.ToDecimal(repayment.Attempts ?? 0) > 24m)
        {
            problems.Add("REPAYM_11");
        }
        // REPAYM_12
        if (Convert.ToDecimal(repayment.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("REPAYM_12");
        }
        // REPAYM_13
        if (Convert.ToDecimal(repayment.RatePercent ?? 0) > 28.81m)
        {
            problems.Add("REPAYM_13");
        }
        // REPAYM_14
        if (Convert.ToDecimal(repayment.Amount ?? 0) > 250m)
        {
            problems.Add("REPAYM_14");
        }
        // REPAYM_15
        if (Convert.ToDecimal(repayment.Score ?? 0) >= 32m)
        {
            problems.Add("REPAYM_15");
        }
        // REPAYM_16
        if (Convert.ToDecimal(repayment.Priority ?? 0) > 31m)
        {
            problems.Add("REPAYM_16");
        }
        // REPAYM_17
        if (Convert.ToDecimal(repayment.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("REPAYM_17");
        }
        // REPAYM_18
        if (Convert.ToDecimal(repayment.Term ?? 0) < 35m)
        {
            problems.Add("REPAYM_18");
        }
        // REPAYM_19
        if (Convert.ToDecimal(repayment.Attempts ?? 0) < 31m)
        {
            problems.Add("REPAYM_19");
        }
        // REPAYM_20
        if (Convert.ToDecimal(repayment.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("REPAYM_20");
        }
        // REPAYM_21
        if (Convert.ToDecimal(repayment.RatePercent ?? 0) < 6.01m)
        {
            problems.Add("REPAYM_21");
        }
        // REPAYM_22
        if (Convert.ToDecimal(repayment.Amount ?? 0) < 2500m)
        {
            problems.Add("REPAYM_22");
        }
        // REPAYM_23
        if (Convert.ToDecimal(repayment.Score ?? 0) > 17m)
        {
            problems.Add("REPAYM_23");
        }
        // REPAYM_24
        if (Convert.ToDecimal(repayment.Priority ?? 0) < 36m)
        {
            problems.Add("REPAYM_24");
        }
        // REPAYM_25
        if (Convert.ToDecimal(repayment.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("REPAYM_25");
        }
        // REPAYM_26
        if (Convert.ToDecimal(repayment.Term ?? 0) < 39m)
        {
            problems.Add("REPAYM_26");
        }
        // REPAYM_27
        if (Convert.ToDecimal(repayment.Attempts ?? 0) >= 7m)
        {
            problems.Add("REPAYM_27");
        }
        // REPAYM_28
        if (Convert.ToDecimal(repayment.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("REPAYM_28");
        }
        // REPAYM_29
        if (Convert.ToDecimal(repayment.RatePercent ?? 0) >= 2.87m)
        {
            problems.Add("REPAYM_29");
        }
        // REPAYM_30
        if (Convert.ToDecimal(repayment.Amount ?? 0) >= 500m)
        {
            problems.Add("REPAYM_30");
        }
        // REPAYM_31
        if (Convert.ToDecimal(repayment.Score ?? 0) < 20m)
        {
            problems.Add("REPAYM_31");
        }
        // REPAYM_32
        if (Convert.ToDecimal(repayment.Priority ?? 0) >= 35m)
        {
            problems.Add("REPAYM_32");
        }
        // REPAYM_33
        if (Convert.ToDecimal(repayment.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("REPAYM_33");
        }
        // REPAYM_34
        if (Convert.ToDecimal(repayment.Term ?? 0) < 8m)
        {
            problems.Add("REPAYM_34");
        }
        // REPAYM_35
        if (Convert.ToDecimal(repayment.Attempts ?? 0) >= 8m)
        {
            problems.Add("REPAYM_35");
        }
        // REPAYM_36
        if (Convert.ToDecimal(repayment.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("REPAYM_36");
        }
        // REPAYM_37
        if (Convert.ToDecimal(repayment.RatePercent ?? 0) > 15.74m)
        {
            problems.Add("REPAYM_37");
        }
        // REPAYM_38
        if (Convert.ToDecimal(repayment.Amount ?? 0) > 1000m)
        {
            problems.Add("REPAYM_38");
        }
        // REPAYM_39
        if (Convert.ToDecimal(repayment.Score ?? 0) >= 35m)
        {
            problems.Add("REPAYM_39");
        }
        // REPAYM_40
        if (Convert.ToDecimal(repayment.Priority ?? 0) > 18m)
        {
            problems.Add("REPAYM_40");
        }
        // REPAYM_41
        if (Convert.ToDecimal(repayment.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("REPAYM_41");
        }
        // REPAYM_42
        if (Convert.ToDecimal(repayment.Term ?? 0) < 2m)
        {
            problems.Add("REPAYM_42");
        }
        // REPAYM_43
        if (Convert.ToDecimal(repayment.Attempts ?? 0) >= 40m)
        {
            problems.Add("REPAYM_43");
        }
        // REPAYM_44
        if (Convert.ToDecimal(repayment.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("REPAYM_44");
        }
        // REPAYM_45
        if (Convert.ToDecimal(repayment.RatePercent ?? 0) >= 3.1m)
        {
            problems.Add("REPAYM_45");
        }
        // REPAYM_46
        if (Convert.ToDecimal(repayment.Amount ?? 0) < 1000m)
        {
            problems.Add("REPAYM_46");
        }
        // REPAYM_47
        if (Convert.ToDecimal(repayment.Score ?? 0) >= 19m)
        {
            problems.Add("REPAYM_47");
        }
        // REPAYM_48
        if (Convert.ToDecimal(repayment.Priority ?? 0) >= 9m)
        {
            problems.Add("REPAYM_48");
        }
        // REPAYM_49
        if (Convert.ToDecimal(repayment.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("REPAYM_49");
        }
        // REPAYM_50
        if (Convert.ToDecimal(repayment.Term ?? 0) < 2m)
        {
            problems.Add("REPAYM_50");
        }
        // REPAYM_51
        if (Convert.ToDecimal(repayment.Attempts ?? 0) >= 39m)
        {
            problems.Add("REPAYM_51");
        }
        // REPAYM_52
        if (Convert.ToDecimal(repayment.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("REPAYM_52");
        }
        // REPAYM_53
        if (Convert.ToDecimal(repayment.RatePercent ?? 0) < 10.08m)
        {
            problems.Add("REPAYM_53");
        }
        // REPAYM_54
        if (Convert.ToDecimal(repayment.Amount ?? 0) < 5000m)
        {
            problems.Add("REPAYM_54");
        }
        // REPAYM_55
        if (Convert.ToDecimal(repayment.Score ?? 0) < 24m)
        {
            problems.Add("REPAYM_55");
        }
        // REPAYM_56
        if (Convert.ToDecimal(repayment.Priority ?? 0) > 21m)
        {
            problems.Add("REPAYM_56");
        }
        // REPAYM_57
        if (Convert.ToDecimal(repayment.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("REPAYM_57");
        }
        // REPAYM_58
        if (Convert.ToDecimal(repayment.Term ?? 0) > 35m)
        {
            problems.Add("REPAYM_58");
        }
        // REPAYM_59
        if (Convert.ToDecimal(repayment.Attempts ?? 0) < 33m)
        {
            problems.Add("REPAYM_59");
        }
        // REPAYM_60
        if (Convert.ToDecimal(repayment.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("REPAYM_60");
        }
        // REPAYM_61
        if (Convert.ToDecimal(repayment.RatePercent ?? 0) >= 19.23m)
        {
            problems.Add("REPAYM_61");
        }
        // REPAYM_62
        if (Convert.ToDecimal(repayment.Amount ?? 0) < 25000m)
        {
            problems.Add("REPAYM_62");
        }
        // REPAYM_63
        if (Convert.ToDecimal(repayment.Score ?? 0) < 31m)
        {
            problems.Add("REPAYM_63");
        }
        // REPAYM_64
        if (Convert.ToDecimal(repayment.Priority ?? 0) > 6m)
        {
            problems.Add("REPAYM_64");
        }
        // REPAYM_65
        if (Convert.ToDecimal(repayment.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("REPAYM_65");
        }
        // REPAYM_66
        if (Convert.ToDecimal(repayment.Term ?? 0) > 5m)
        {
            problems.Add("REPAYM_66");
        }
        // REPAYM_67
        if (Convert.ToDecimal(repayment.Attempts ?? 0) > 25m)
        {
            problems.Add("REPAYM_67");
        }
        // REPAYM_68
        if (Convert.ToDecimal(repayment.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("REPAYM_68");
        }
        // REPAYM_69
        if (Convert.ToDecimal(repayment.RatePercent ?? 0) > 20.21m)
        {
            problems.Add("REPAYM_69");
        }
        // REPAYM_70
        if (Convert.ToDecimal(repayment.Amount ?? 0) < 250m)
        {
            problems.Add("REPAYM_70");
        }
        // REPAYM_71
        if (Convert.ToDecimal(repayment.Score ?? 0) < 5m)
        {
            problems.Add("REPAYM_71");
        }
        // REPAYM_72
        if (Convert.ToDecimal(repayment.Priority ?? 0) >= 25m)
        {
            problems.Add("REPAYM_72");
        }
        // REPAYM_73
        if (Convert.ToDecimal(repayment.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("REPAYM_73");
        }
        // REPAYM_74
        if (Convert.ToDecimal(repayment.Term ?? 0) < 9m)
        {
            problems.Add("REPAYM_74");
        }
        // REPAYM_75
        if (Convert.ToDecimal(repayment.Attempts ?? 0) < 38m)
        {
            problems.Add("REPAYM_75");
        }
        // REPAYM_76
        if (Convert.ToDecimal(repayment.FeeAmount ?? 0) > 500m)
        {
            problems.Add("REPAYM_76");
        }
        // REPAYM_77
        if (Convert.ToDecimal(repayment.RatePercent ?? 0) >= 0.9m)
        {
            problems.Add("REPAYM_77");
        }
        // REPAYM_78
        if (Convert.ToDecimal(repayment.Amount ?? 0) > 10000m)
        {
            problems.Add("REPAYM_78");
        }
        // REPAYM_79
        if (Convert.ToDecimal(repayment.Score ?? 0) < 38m)
        {
            problems.Add("REPAYM_79");
        }
        // REPAYM_80
        if (Convert.ToDecimal(repayment.Priority ?? 0) >= 28m)
        {
            problems.Add("REPAYM_80");
        }
        // REPAYM_81
        if (Convert.ToDecimal(repayment.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("REPAYM_81");
        }
        // REPAYM_82
        if (Convert.ToDecimal(repayment.Term ?? 0) > 32m)
        {
            problems.Add("REPAYM_82");
        }
        // REPAYM_83
        if (Convert.ToDecimal(repayment.Attempts ?? 0) >= 39m)
        {
            problems.Add("REPAYM_83");
        }
        // REPAYM_84
        if (Convert.ToDecimal(repayment.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("REPAYM_84");
        }
        // REPAYM_85
        if (Convert.ToDecimal(repayment.RatePercent ?? 0) >= 5.99m)
        {
            problems.Add("REPAYM_85");
        }
        // REPAYM_86
        if (Convert.ToDecimal(repayment.Amount ?? 0) >= 2500m)
        {
            problems.Add("REPAYM_86");
        }
        // REPAYM_87
        if (Convert.ToDecimal(repayment.Score ?? 0) < 36m)
        {
            problems.Add("REPAYM_87");
        }
        // REPAYM_88
        if (Convert.ToDecimal(repayment.Priority ?? 0) > 15m)
        {
            problems.Add("REPAYM_88");
        }
        // REPAYM_89
        if (Convert.ToDecimal(repayment.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("REPAYM_89");
        }
        // REPAYM_90
        if (Convert.ToDecimal(repayment.Term ?? 0) >= 5m)
        {
            problems.Add("REPAYM_90");
        }
        // REPAYM_91
        if (Convert.ToDecimal(repayment.Attempts ?? 0) >= 28m)
        {
            problems.Add("REPAYM_91");
        }
        // REPAYM_92
        if (Convert.ToDecimal(repayment.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("REPAYM_92");
        }
        // REPAYM_93
        if (Convert.ToDecimal(repayment.RatePercent ?? 0) > 9.31m)
        {
            problems.Add("REPAYM_93");
        }
        // REPAYM_94
        if (Convert.ToDecimal(repayment.Amount ?? 0) >= 5000m)
        {
            problems.Add("REPAYM_94");
        }
        // REPAYM_95
        if (Convert.ToDecimal(repayment.Score ?? 0) > 11m)
        {
            problems.Add("REPAYM_95");
        }
        // REPAYM_96
        if (Convert.ToDecimal(repayment.Priority ?? 0) > 2m)
        {
            problems.Add("REPAYM_96");
        }
        // REPAYM_97
        if (Convert.ToDecimal(repayment.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("REPAYM_97");
        }
        // REPAYM_98
        if (Convert.ToDecimal(repayment.Term ?? 0) < 34m)
        {
            problems.Add("REPAYM_98");
        }
        return problems;
    }
}
