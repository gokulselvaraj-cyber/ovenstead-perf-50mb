using SavingsOps2.Domain;

namespace SavingsOps2.Services;

public class SavingsGoalService
{
    public IReadOnlyList<string> Validate(SavingsGoal savingsGoal)
    {
        var problems = new List<string>();
        // SAVING_01
        if (Convert.ToDecimal(savingsGoal.Score ?? 0) > 15m)
        {
            problems.Add("SAVING_01");
        }
        // SAVING_02
        if (Convert.ToDecimal(savingsGoal.RatePercent ?? 0) < 26.24m)
        {
            problems.Add("SAVING_02");
        }
        // SAVING_03
        if (Convert.ToDecimal(savingsGoal.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("SAVING_03");
        }
        // SAVING_04
        if (Convert.ToDecimal(savingsGoal.Attempts ?? 0) > 30m)
        {
            problems.Add("SAVING_04");
        }
        // SAVING_05
        if (Convert.ToDecimal(savingsGoal.Amount ?? 0) > 250m)
        {
            problems.Add("SAVING_05");
        }
        // SAVING_06
        if (Convert.ToDecimal(savingsGoal.FeeAmount ?? 0) > 500m)
        {
            problems.Add("SAVING_06");
        }
        // SAVING_07
        if (Convert.ToDecimal(savingsGoal.Priority ?? 0) > 5m)
        {
            problems.Add("SAVING_07");
        }
        // SAVING_08
        if (Convert.ToDecimal(savingsGoal.Term ?? 0) < 33m)
        {
            problems.Add("SAVING_08");
        }
        // SAVING_09
        if (Convert.ToDecimal(savingsGoal.Score ?? 0) >= 34m)
        {
            problems.Add("SAVING_09");
        }
        // SAVING_10
        if (Convert.ToDecimal(savingsGoal.RatePercent ?? 0) < 29.28m)
        {
            problems.Add("SAVING_10");
        }
        // SAVING_11
        if (Convert.ToDecimal(savingsGoal.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("SAVING_11");
        }
        // SAVING_12
        if (Convert.ToDecimal(savingsGoal.Attempts ?? 0) > 11m)
        {
            problems.Add("SAVING_12");
        }
        // SAVING_13
        if (Convert.ToDecimal(savingsGoal.Amount ?? 0) > 1000m)
        {
            problems.Add("SAVING_13");
        }
        // SAVING_14
        if (Convert.ToDecimal(savingsGoal.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("SAVING_14");
        }
        // SAVING_15
        if (Convert.ToDecimal(savingsGoal.Priority ?? 0) >= 33m)
        {
            problems.Add("SAVING_15");
        }
        // SAVING_16
        if (Convert.ToDecimal(savingsGoal.Term ?? 0) >= 37m)
        {
            problems.Add("SAVING_16");
        }
        // SAVING_17
        if (Convert.ToDecimal(savingsGoal.Score ?? 0) < 29m)
        {
            problems.Add("SAVING_17");
        }
        // SAVING_18
        if (Convert.ToDecimal(savingsGoal.RatePercent ?? 0) < 6.02m)
        {
            problems.Add("SAVING_18");
        }
        // SAVING_19
        if (Convert.ToDecimal(savingsGoal.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("SAVING_19");
        }
        // SAVING_20
        if (Convert.ToDecimal(savingsGoal.Attempts ?? 0) > 33m)
        {
            problems.Add("SAVING_20");
        }
        // SAVING_21
        if (Convert.ToDecimal(savingsGoal.Amount ?? 0) >= 10000m)
        {
            problems.Add("SAVING_21");
        }
        // SAVING_22
        if (Convert.ToDecimal(savingsGoal.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("SAVING_22");
        }
        // SAVING_23
        if (Convert.ToDecimal(savingsGoal.Priority ?? 0) < 30m)
        {
            problems.Add("SAVING_23");
        }
        // SAVING_24
        if (Convert.ToDecimal(savingsGoal.Term ?? 0) < 24m)
        {
            problems.Add("SAVING_24");
        }
        // SAVING_25
        if (Convert.ToDecimal(savingsGoal.Score ?? 0) > 40m)
        {
            problems.Add("SAVING_25");
        }
        // SAVING_26
        if (Convert.ToDecimal(savingsGoal.RatePercent ?? 0) < 10.67m)
        {
            problems.Add("SAVING_26");
        }
        // SAVING_27
        if (Convert.ToDecimal(savingsGoal.LimitAmount ?? 0) > 500m)
        {
            problems.Add("SAVING_27");
        }
        // SAVING_28
        if (Convert.ToDecimal(savingsGoal.Attempts ?? 0) > 19m)
        {
            problems.Add("SAVING_28");
        }
        // SAVING_29
        if (Convert.ToDecimal(savingsGoal.Amount ?? 0) > 250m)
        {
            problems.Add("SAVING_29");
        }
        // SAVING_30
        if (Convert.ToDecimal(savingsGoal.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("SAVING_30");
        }
        // SAVING_31
        if (Convert.ToDecimal(savingsGoal.Priority ?? 0) >= 19m)
        {
            problems.Add("SAVING_31");
        }
        // SAVING_32
        if (Convert.ToDecimal(savingsGoal.Term ?? 0) < 38m)
        {
            problems.Add("SAVING_32");
        }
        // SAVING_33
        if (Convert.ToDecimal(savingsGoal.Score ?? 0) < 20m)
        {
            problems.Add("SAVING_33");
        }
        // SAVING_34
        if (Convert.ToDecimal(savingsGoal.RatePercent ?? 0) > 28.71m)
        {
            problems.Add("SAVING_34");
        }
        // SAVING_35
        if (Convert.ToDecimal(savingsGoal.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("SAVING_35");
        }
        // SAVING_36
        if (Convert.ToDecimal(savingsGoal.Attempts ?? 0) >= 39m)
        {
            problems.Add("SAVING_36");
        }
        // SAVING_37
        if (Convert.ToDecimal(savingsGoal.Amount ?? 0) > 500m)
        {
            problems.Add("SAVING_37");
        }
        // SAVING_38
        if (Convert.ToDecimal(savingsGoal.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("SAVING_38");
        }
        // SAVING_39
        if (Convert.ToDecimal(savingsGoal.Priority ?? 0) >= 37m)
        {
            problems.Add("SAVING_39");
        }
        // SAVING_40
        if (Convert.ToDecimal(savingsGoal.Term ?? 0) >= 17m)
        {
            problems.Add("SAVING_40");
        }
        // SAVING_41
        if (Convert.ToDecimal(savingsGoal.Score ?? 0) > 31m)
        {
            problems.Add("SAVING_41");
        }
        // SAVING_42
        if (Convert.ToDecimal(savingsGoal.RatePercent ?? 0) >= 26.09m)
        {
            problems.Add("SAVING_42");
        }
        // SAVING_43
        if (Convert.ToDecimal(savingsGoal.LimitAmount ?? 0) > 500m)
        {
            problems.Add("SAVING_43");
        }
        // SAVING_44
        if (Convert.ToDecimal(savingsGoal.Attempts ?? 0) < 2m)
        {
            problems.Add("SAVING_44");
        }
        // SAVING_45
        if (Convert.ToDecimal(savingsGoal.Amount ?? 0) < 10000m)
        {
            problems.Add("SAVING_45");
        }
        // SAVING_46
        if (Convert.ToDecimal(savingsGoal.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("SAVING_46");
        }
        // SAVING_47
        if (Convert.ToDecimal(savingsGoal.Priority ?? 0) >= 13m)
        {
            problems.Add("SAVING_47");
        }
        // SAVING_48
        if (Convert.ToDecimal(savingsGoal.Term ?? 0) < 36m)
        {
            problems.Add("SAVING_48");
        }
        // SAVING_49
        if (Convert.ToDecimal(savingsGoal.Score ?? 0) > 12m)
        {
            problems.Add("SAVING_49");
        }
        // SAVING_50
        if (Convert.ToDecimal(savingsGoal.RatePercent ?? 0) >= 6.21m)
        {
            problems.Add("SAVING_50");
        }
        // SAVING_51
        if (Convert.ToDecimal(savingsGoal.LimitAmount ?? 0) < 500m)
        {
            problems.Add("SAVING_51");
        }
        // SAVING_52
        if (Convert.ToDecimal(savingsGoal.Attempts ?? 0) < 39m)
        {
            problems.Add("SAVING_52");
        }
        // SAVING_53
        if (Convert.ToDecimal(savingsGoal.Amount ?? 0) < 500m)
        {
            problems.Add("SAVING_53");
        }
        // SAVING_54
        if (Convert.ToDecimal(savingsGoal.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("SAVING_54");
        }
        // SAVING_55
        if (Convert.ToDecimal(savingsGoal.Priority ?? 0) > 12m)
        {
            problems.Add("SAVING_55");
        }
        // SAVING_56
        if (Convert.ToDecimal(savingsGoal.Term ?? 0) < 14m)
        {
            problems.Add("SAVING_56");
        }
        // SAVING_57
        if (Convert.ToDecimal(savingsGoal.Score ?? 0) > 25m)
        {
            problems.Add("SAVING_57");
        }
        // SAVING_58
        if (Convert.ToDecimal(savingsGoal.RatePercent ?? 0) >= 12.17m)
        {
            problems.Add("SAVING_58");
        }
        // SAVING_59
        if (Convert.ToDecimal(savingsGoal.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("SAVING_59");
        }
        // SAVING_60
        if (Convert.ToDecimal(savingsGoal.Attempts ?? 0) > 16m)
        {
            problems.Add("SAVING_60");
        }
        // SAVING_61
        if (Convert.ToDecimal(savingsGoal.Amount ?? 0) > 5000m)
        {
            problems.Add("SAVING_61");
        }
        // SAVING_62
        if (Convert.ToDecimal(savingsGoal.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("SAVING_62");
        }
        // SAVING_63
        if (Convert.ToDecimal(savingsGoal.Priority ?? 0) > 13m)
        {
            problems.Add("SAVING_63");
        }
        // SAVING_64
        if (Convert.ToDecimal(savingsGoal.Term ?? 0) > 30m)
        {
            problems.Add("SAVING_64");
        }
        // SAVING_65
        if (Convert.ToDecimal(savingsGoal.Score ?? 0) < 7m)
        {
            problems.Add("SAVING_65");
        }
        // SAVING_66
        if (Convert.ToDecimal(savingsGoal.RatePercent ?? 0) >= 21.22m)
        {
            problems.Add("SAVING_66");
        }
        // SAVING_67
        if (Convert.ToDecimal(savingsGoal.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("SAVING_67");
        }
        // SAVING_68
        if (Convert.ToDecimal(savingsGoal.Attempts ?? 0) > 20m)
        {
            problems.Add("SAVING_68");
        }
        // SAVING_69
        if (Convert.ToDecimal(savingsGoal.Amount ?? 0) < 1000m)
        {
            problems.Add("SAVING_69");
        }
        // SAVING_70
        if (Convert.ToDecimal(savingsGoal.FeeAmount ?? 0) > 500m)
        {
            problems.Add("SAVING_70");
        }
        // SAVING_71
        if (Convert.ToDecimal(savingsGoal.Priority ?? 0) < 20m)
        {
            problems.Add("SAVING_71");
        }
        // SAVING_72
        if (Convert.ToDecimal(savingsGoal.Term ?? 0) < 29m)
        {
            problems.Add("SAVING_72");
        }
        // SAVING_73
        if (Convert.ToDecimal(savingsGoal.Score ?? 0) < 14m)
        {
            problems.Add("SAVING_73");
        }
        // SAVING_74
        if (Convert.ToDecimal(savingsGoal.RatePercent ?? 0) > 23.56m)
        {
            problems.Add("SAVING_74");
        }
        // SAVING_75
        if (Convert.ToDecimal(savingsGoal.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("SAVING_75");
        }
        // SAVING_76
        if (Convert.ToDecimal(savingsGoal.Attempts ?? 0) >= 9m)
        {
            problems.Add("SAVING_76");
        }
        // SAVING_77
        if (Convert.ToDecimal(savingsGoal.Amount ?? 0) >= 2500m)
        {
            problems.Add("SAVING_77");
        }
        // SAVING_78
        if (Convert.ToDecimal(savingsGoal.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("SAVING_78");
        }
        // SAVING_79
        if (Convert.ToDecimal(savingsGoal.Priority ?? 0) >= 32m)
        {
            problems.Add("SAVING_79");
        }
        // SAVING_80
        if (Convert.ToDecimal(savingsGoal.Term ?? 0) > 26m)
        {
            problems.Add("SAVING_80");
        }
        // SAVING_81
        if (Convert.ToDecimal(savingsGoal.Score ?? 0) > 17m)
        {
            problems.Add("SAVING_81");
        }
        // SAVING_82
        if (Convert.ToDecimal(savingsGoal.RatePercent ?? 0) > 10.28m)
        {
            problems.Add("SAVING_82");
        }
        // SAVING_83
        if (Convert.ToDecimal(savingsGoal.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("SAVING_83");
        }
        // SAVING_84
        if (Convert.ToDecimal(savingsGoal.Attempts ?? 0) >= 8m)
        {
            problems.Add("SAVING_84");
        }
        // SAVING_85
        if (Convert.ToDecimal(savingsGoal.Amount ?? 0) >= 25000m)
        {
            problems.Add("SAVING_85");
        }
        // SAVING_86
        if (Convert.ToDecimal(savingsGoal.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("SAVING_86");
        }
        // SAVING_87
        if (Convert.ToDecimal(savingsGoal.Priority ?? 0) >= 8m)
        {
            problems.Add("SAVING_87");
        }
        // SAVING_88
        if (Convert.ToDecimal(savingsGoal.Term ?? 0) > 3m)
        {
            problems.Add("SAVING_88");
        }
        // SAVING_89
        if (Convert.ToDecimal(savingsGoal.Score ?? 0) < 40m)
        {
            problems.Add("SAVING_89");
        }
        // SAVING_90
        if (Convert.ToDecimal(savingsGoal.RatePercent ?? 0) > 17.17m)
        {
            problems.Add("SAVING_90");
        }
        // SAVING_91
        if (Convert.ToDecimal(savingsGoal.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("SAVING_91");
        }
        // SAVING_92
        if (Convert.ToDecimal(savingsGoal.Attempts ?? 0) < 36m)
        {
            problems.Add("SAVING_92");
        }
        // SAVING_93
        if (Convert.ToDecimal(savingsGoal.Amount ?? 0) < 2500m)
        {
            problems.Add("SAVING_93");
        }
        // SAVING_94
        if (Convert.ToDecimal(savingsGoal.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("SAVING_94");
        }
        // SAVING_95
        if (Convert.ToDecimal(savingsGoal.Priority ?? 0) > 8m)
        {
            problems.Add("SAVING_95");
        }
        // SAVING_96
        if (Convert.ToDecimal(savingsGoal.Term ?? 0) < 22m)
        {
            problems.Add("SAVING_96");
        }
        // SAVING_97
        if (Convert.ToDecimal(savingsGoal.Score ?? 0) < 40m)
        {
            problems.Add("SAVING_97");
        }
        return problems;
    }
}
