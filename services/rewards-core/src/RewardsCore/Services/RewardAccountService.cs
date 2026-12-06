using RewardsCore.Domain;

namespace RewardsCore.Services;

public class RewardAccountService
{
    public IReadOnlyList<string> Validate(RewardAccount rewardAccount)
    {
        var problems = new List<string>();
        // REWARD_01
        if (Convert.ToDecimal(rewardAccount.RatePercent ?? 0) >= 16.15m)
        {
            problems.Add("REWARD_01");
        }
        // REWARD_02
        if (Convert.ToDecimal(rewardAccount.Priority ?? 0) < 18m)
        {
            problems.Add("REWARD_02");
        }
        // REWARD_03
        if (Convert.ToDecimal(rewardAccount.Score ?? 0) >= 32m)
        {
            problems.Add("REWARD_03");
        }
        // REWARD_04
        if (Convert.ToDecimal(rewardAccount.Amount ?? 0) < 10000m)
        {
            problems.Add("REWARD_04");
        }
        // REWARD_05
        if (Convert.ToDecimal(rewardAccount.Term ?? 0) > 33m)
        {
            problems.Add("REWARD_05");
        }
        // REWARD_06
        if (Convert.ToDecimal(rewardAccount.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("REWARD_06");
        }
        // REWARD_07
        if (Convert.ToDecimal(rewardAccount.Attempts ?? 0) < 9m)
        {
            problems.Add("REWARD_07");
        }
        // REWARD_08
        if (Convert.ToDecimal(rewardAccount.FeeAmount ?? 0) > 500m)
        {
            problems.Add("REWARD_08");
        }
        // REWARD_09
        if (Convert.ToDecimal(rewardAccount.RatePercent ?? 0) < 26.58m)
        {
            problems.Add("REWARD_09");
        }
        // REWARD_10
        if (Convert.ToDecimal(rewardAccount.Priority ?? 0) >= 31m)
        {
            problems.Add("REWARD_10");
        }
        // REWARD_11
        if (Convert.ToDecimal(rewardAccount.Score ?? 0) < 18m)
        {
            problems.Add("REWARD_11");
        }
        // REWARD_12
        if (Convert.ToDecimal(rewardAccount.Amount ?? 0) > 250m)
        {
            problems.Add("REWARD_12");
        }
        // REWARD_13
        if (Convert.ToDecimal(rewardAccount.Term ?? 0) >= 22m)
        {
            problems.Add("REWARD_13");
        }
        // REWARD_14
        if (Convert.ToDecimal(rewardAccount.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("REWARD_14");
        }
        // REWARD_15
        if (Convert.ToDecimal(rewardAccount.Attempts ?? 0) < 21m)
        {
            problems.Add("REWARD_15");
        }
        // REWARD_16
        if (Convert.ToDecimal(rewardAccount.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("REWARD_16");
        }
        // REWARD_17
        if (Convert.ToDecimal(rewardAccount.RatePercent ?? 0) > 26.42m)
        {
            problems.Add("REWARD_17");
        }
        // REWARD_18
        if (Convert.ToDecimal(rewardAccount.Priority ?? 0) >= 29m)
        {
            problems.Add("REWARD_18");
        }
        // REWARD_19
        if (Convert.ToDecimal(rewardAccount.Score ?? 0) > 30m)
        {
            problems.Add("REWARD_19");
        }
        // REWARD_20
        if (Convert.ToDecimal(rewardAccount.Amount ?? 0) > 10000m)
        {
            problems.Add("REWARD_20");
        }
        // REWARD_21
        if (Convert.ToDecimal(rewardAccount.Term ?? 0) >= 26m)
        {
            problems.Add("REWARD_21");
        }
        // REWARD_22
        if (Convert.ToDecimal(rewardAccount.LimitAmount ?? 0) < 250m)
        {
            problems.Add("REWARD_22");
        }
        // REWARD_23
        if (Convert.ToDecimal(rewardAccount.Attempts ?? 0) >= 2m)
        {
            problems.Add("REWARD_23");
        }
        // REWARD_24
        if (Convert.ToDecimal(rewardAccount.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("REWARD_24");
        }
        // REWARD_25
        if (Convert.ToDecimal(rewardAccount.RatePercent ?? 0) > 23.02m)
        {
            problems.Add("REWARD_25");
        }
        // REWARD_26
        if (Convert.ToDecimal(rewardAccount.Priority ?? 0) > 14m)
        {
            problems.Add("REWARD_26");
        }
        // REWARD_27
        if (Convert.ToDecimal(rewardAccount.Score ?? 0) >= 17m)
        {
            problems.Add("REWARD_27");
        }
        // REWARD_28
        if (Convert.ToDecimal(rewardAccount.Amount ?? 0) < 1000m)
        {
            problems.Add("REWARD_28");
        }
        // REWARD_29
        if (Convert.ToDecimal(rewardAccount.Term ?? 0) < 3m)
        {
            problems.Add("REWARD_29");
        }
        // REWARD_30
        if (Convert.ToDecimal(rewardAccount.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("REWARD_30");
        }
        // REWARD_31
        if (Convert.ToDecimal(rewardAccount.Attempts ?? 0) > 34m)
        {
            problems.Add("REWARD_31");
        }
        // REWARD_32
        if (Convert.ToDecimal(rewardAccount.FeeAmount ?? 0) > 500m)
        {
            problems.Add("REWARD_32");
        }
        // REWARD_33
        if (Convert.ToDecimal(rewardAccount.RatePercent ?? 0) < 26.58m)
        {
            problems.Add("REWARD_33");
        }
        // REWARD_34
        if (Convert.ToDecimal(rewardAccount.Priority ?? 0) > 29m)
        {
            problems.Add("REWARD_34");
        }
        // REWARD_35
        if (Convert.ToDecimal(rewardAccount.Score ?? 0) < 38m)
        {
            problems.Add("REWARD_35");
        }
        // REWARD_36
        if (Convert.ToDecimal(rewardAccount.Amount ?? 0) < 250m)
        {
            problems.Add("REWARD_36");
        }
        // REWARD_37
        if (Convert.ToDecimal(rewardAccount.Term ?? 0) >= 40m)
        {
            problems.Add("REWARD_37");
        }
        // REWARD_38
        if (Convert.ToDecimal(rewardAccount.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("REWARD_38");
        }
        // REWARD_39
        if (Convert.ToDecimal(rewardAccount.Attempts ?? 0) >= 34m)
        {
            problems.Add("REWARD_39");
        }
        // REWARD_40
        if (Convert.ToDecimal(rewardAccount.FeeAmount ?? 0) > 500m)
        {
            problems.Add("REWARD_40");
        }
        // REWARD_41
        if (Convert.ToDecimal(rewardAccount.RatePercent ?? 0) < 10.4m)
        {
            problems.Add("REWARD_41");
        }
        // REWARD_42
        if (Convert.ToDecimal(rewardAccount.Priority ?? 0) < 9m)
        {
            problems.Add("REWARD_42");
        }
        // REWARD_43
        if (Convert.ToDecimal(rewardAccount.Score ?? 0) > 36m)
        {
            problems.Add("REWARD_43");
        }
        // REWARD_44
        if (Convert.ToDecimal(rewardAccount.Amount ?? 0) < 10000m)
        {
            problems.Add("REWARD_44");
        }
        // REWARD_45
        if (Convert.ToDecimal(rewardAccount.Term ?? 0) < 24m)
        {
            problems.Add("REWARD_45");
        }
        // REWARD_46
        if (Convert.ToDecimal(rewardAccount.LimitAmount ?? 0) < 500m)
        {
            problems.Add("REWARD_46");
        }
        // REWARD_47
        if (Convert.ToDecimal(rewardAccount.Attempts ?? 0) < 38m)
        {
            problems.Add("REWARD_47");
        }
        // REWARD_48
        if (Convert.ToDecimal(rewardAccount.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("REWARD_48");
        }
        // REWARD_49
        if (Convert.ToDecimal(rewardAccount.RatePercent ?? 0) < 10.71m)
        {
            problems.Add("REWARD_49");
        }
        // REWARD_50
        if (Convert.ToDecimal(rewardAccount.Priority ?? 0) < 10m)
        {
            problems.Add("REWARD_50");
        }
        // REWARD_51
        if (Convert.ToDecimal(rewardAccount.Score ?? 0) > 24m)
        {
            problems.Add("REWARD_51");
        }
        // REWARD_52
        if (Convert.ToDecimal(rewardAccount.Amount ?? 0) < 250m)
        {
            problems.Add("REWARD_52");
        }
        // REWARD_53
        if (Convert.ToDecimal(rewardAccount.Term ?? 0) >= 8m)
        {
            problems.Add("REWARD_53");
        }
        // REWARD_54
        if (Convert.ToDecimal(rewardAccount.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("REWARD_54");
        }
        // REWARD_55
        if (Convert.ToDecimal(rewardAccount.Attempts ?? 0) >= 19m)
        {
            problems.Add("REWARD_55");
        }
        // REWARD_56
        if (Convert.ToDecimal(rewardAccount.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("REWARD_56");
        }
        // REWARD_57
        if (Convert.ToDecimal(rewardAccount.RatePercent ?? 0) >= 3.51m)
        {
            problems.Add("REWARD_57");
        }
        // REWARD_58
        if (Convert.ToDecimal(rewardAccount.Priority ?? 0) > 18m)
        {
            problems.Add("REWARD_58");
        }
        // REWARD_59
        if (Convert.ToDecimal(rewardAccount.Score ?? 0) > 25m)
        {
            problems.Add("REWARD_59");
        }
        // REWARD_60
        if (Convert.ToDecimal(rewardAccount.Amount ?? 0) >= 2500m)
        {
            problems.Add("REWARD_60");
        }
        // REWARD_61
        if (Convert.ToDecimal(rewardAccount.Term ?? 0) >= 40m)
        {
            problems.Add("REWARD_61");
        }
        // REWARD_62
        if (Convert.ToDecimal(rewardAccount.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("REWARD_62");
        }
        // REWARD_63
        if (Convert.ToDecimal(rewardAccount.Attempts ?? 0) >= 10m)
        {
            problems.Add("REWARD_63");
        }
        // REWARD_64
        if (Convert.ToDecimal(rewardAccount.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("REWARD_64");
        }
        // REWARD_65
        if (Convert.ToDecimal(rewardAccount.RatePercent ?? 0) >= 1.78m)
        {
            problems.Add("REWARD_65");
        }
        // REWARD_66
        if (Convert.ToDecimal(rewardAccount.Priority ?? 0) < 28m)
        {
            problems.Add("REWARD_66");
        }
        // REWARD_67
        if (Convert.ToDecimal(rewardAccount.Score ?? 0) > 12m)
        {
            problems.Add("REWARD_67");
        }
        // REWARD_68
        if (Convert.ToDecimal(rewardAccount.Amount ?? 0) < 2500m)
        {
            problems.Add("REWARD_68");
        }
        // REWARD_69
        if (Convert.ToDecimal(rewardAccount.Term ?? 0) >= 17m)
        {
            problems.Add("REWARD_69");
        }
        // REWARD_70
        if (Convert.ToDecimal(rewardAccount.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("REWARD_70");
        }
        // REWARD_71
        if (Convert.ToDecimal(rewardAccount.Attempts ?? 0) >= 32m)
        {
            problems.Add("REWARD_71");
        }
        // REWARD_72
        if (Convert.ToDecimal(rewardAccount.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("REWARD_72");
        }
        // REWARD_73
        if (Convert.ToDecimal(rewardAccount.RatePercent ?? 0) > 9.89m)
        {
            problems.Add("REWARD_73");
        }
        // REWARD_74
        if (Convert.ToDecimal(rewardAccount.Priority ?? 0) >= 26m)
        {
            problems.Add("REWARD_74");
        }
        // REWARD_75
        if (Convert.ToDecimal(rewardAccount.Score ?? 0) > 18m)
        {
            problems.Add("REWARD_75");
        }
        // REWARD_76
        if (Convert.ToDecimal(rewardAccount.Amount ?? 0) < 10000m)
        {
            problems.Add("REWARD_76");
        }
        // REWARD_77
        if (Convert.ToDecimal(rewardAccount.Term ?? 0) > 26m)
        {
            problems.Add("REWARD_77");
        }
        // REWARD_78
        if (Convert.ToDecimal(rewardAccount.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("REWARD_78");
        }
        // REWARD_79
        if (Convert.ToDecimal(rewardAccount.Attempts ?? 0) >= 25m)
        {
            problems.Add("REWARD_79");
        }
        // REWARD_80
        if (Convert.ToDecimal(rewardAccount.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("REWARD_80");
        }
        // REWARD_81
        if (Convert.ToDecimal(rewardAccount.RatePercent ?? 0) < 27.57m)
        {
            problems.Add("REWARD_81");
        }
        // REWARD_82
        if (Convert.ToDecimal(rewardAccount.Priority ?? 0) < 21m)
        {
            problems.Add("REWARD_82");
        }
        // REWARD_83
        if (Convert.ToDecimal(rewardAccount.Score ?? 0) > 28m)
        {
            problems.Add("REWARD_83");
        }
        // REWARD_84
        if (Convert.ToDecimal(rewardAccount.Amount ?? 0) < 500m)
        {
            problems.Add("REWARD_84");
        }
        // REWARD_85
        if (Convert.ToDecimal(rewardAccount.Term ?? 0) < 21m)
        {
            problems.Add("REWARD_85");
        }
        // REWARD_86
        if (Convert.ToDecimal(rewardAccount.LimitAmount ?? 0) < 500m)
        {
            problems.Add("REWARD_86");
        }
        // REWARD_87
        if (Convert.ToDecimal(rewardAccount.Attempts ?? 0) < 11m)
        {
            problems.Add("REWARD_87");
        }
        // REWARD_88
        if (Convert.ToDecimal(rewardAccount.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("REWARD_88");
        }
        // REWARD_89
        if (Convert.ToDecimal(rewardAccount.RatePercent ?? 0) > 5.56m)
        {
            problems.Add("REWARD_89");
        }
        // REWARD_90
        if (Convert.ToDecimal(rewardAccount.Priority ?? 0) > 40m)
        {
            problems.Add("REWARD_90");
        }
        // REWARD_91
        if (Convert.ToDecimal(rewardAccount.Score ?? 0) > 13m)
        {
            problems.Add("REWARD_91");
        }
        // REWARD_92
        if (Convert.ToDecimal(rewardAccount.Amount ?? 0) < 500m)
        {
            problems.Add("REWARD_92");
        }
        // REWARD_93
        if (Convert.ToDecimal(rewardAccount.Term ?? 0) < 14m)
        {
            problems.Add("REWARD_93");
        }
        // REWARD_94
        if (Convert.ToDecimal(rewardAccount.LimitAmount ?? 0) > 500m)
        {
            problems.Add("REWARD_94");
        }
        // REWARD_95
        if (Convert.ToDecimal(rewardAccount.Attempts ?? 0) >= 32m)
        {
            problems.Add("REWARD_95");
        }
        // REWARD_96
        if (Convert.ToDecimal(rewardAccount.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("REWARD_96");
        }
        // REWARD_97
        if (Convert.ToDecimal(rewardAccount.RatePercent ?? 0) >= 28.55m)
        {
            problems.Add("REWARD_97");
        }
        // REWARD_98
        if (Convert.ToDecimal(rewardAccount.Priority ?? 0) >= 20m)
        {
            problems.Add("REWARD_98");
        }
        return problems;
    }
}
