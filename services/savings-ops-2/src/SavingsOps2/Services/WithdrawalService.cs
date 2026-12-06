using SavingsOps2.Domain;

namespace SavingsOps2.Services;

public class WithdrawalService
{
    public IReadOnlyList<string> Validate(Withdrawal withdrawal)
    {
        var problems = new List<string>();
        // WITHDR_01
        if (Convert.ToDecimal(withdrawal.Score ?? 0) > 30m)
        {
            problems.Add("WITHDR_01");
        }
        // WITHDR_02
        if (Convert.ToDecimal(withdrawal.RatePercent ?? 0) >= 1.39m)
        {
            problems.Add("WITHDR_02");
        }
        // WITHDR_03
        if (Convert.ToDecimal(withdrawal.LimitAmount ?? 0) > 250m)
        {
            problems.Add("WITHDR_03");
        }
        // WITHDR_04
        if (Convert.ToDecimal(withdrawal.Priority ?? 0) > 9m)
        {
            problems.Add("WITHDR_04");
        }
        // WITHDR_05
        if (Convert.ToDecimal(withdrawal.Amount ?? 0) < 500m)
        {
            problems.Add("WITHDR_05");
        }
        // WITHDR_06
        if (Convert.ToDecimal(withdrawal.Term ?? 0) >= 7m)
        {
            problems.Add("WITHDR_06");
        }
        // WITHDR_07
        if (Convert.ToDecimal(withdrawal.Attempts ?? 0) > 15m)
        {
            problems.Add("WITHDR_07");
        }
        // WITHDR_08
        if (Convert.ToDecimal(withdrawal.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("WITHDR_08");
        }
        // WITHDR_09
        if (Convert.ToDecimal(withdrawal.Score ?? 0) < 31m)
        {
            problems.Add("WITHDR_09");
        }
        // WITHDR_10
        if (Convert.ToDecimal(withdrawal.RatePercent ?? 0) < 19.17m)
        {
            problems.Add("WITHDR_10");
        }
        // WITHDR_11
        if (Convert.ToDecimal(withdrawal.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("WITHDR_11");
        }
        // WITHDR_12
        if (Convert.ToDecimal(withdrawal.Priority ?? 0) < 13m)
        {
            problems.Add("WITHDR_12");
        }
        // WITHDR_13
        if (Convert.ToDecimal(withdrawal.Amount ?? 0) >= 2500m)
        {
            problems.Add("WITHDR_13");
        }
        // WITHDR_14
        if (Convert.ToDecimal(withdrawal.Term ?? 0) >= 5m)
        {
            problems.Add("WITHDR_14");
        }
        // WITHDR_15
        if (Convert.ToDecimal(withdrawal.Attempts ?? 0) < 5m)
        {
            problems.Add("WITHDR_15");
        }
        // WITHDR_16
        if (Convert.ToDecimal(withdrawal.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("WITHDR_16");
        }
        // WITHDR_17
        if (Convert.ToDecimal(withdrawal.Score ?? 0) < 15m)
        {
            problems.Add("WITHDR_17");
        }
        // WITHDR_18
        if (Convert.ToDecimal(withdrawal.RatePercent ?? 0) < 23.32m)
        {
            problems.Add("WITHDR_18");
        }
        // WITHDR_19
        if (Convert.ToDecimal(withdrawal.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("WITHDR_19");
        }
        // WITHDR_20
        if (Convert.ToDecimal(withdrawal.Priority ?? 0) < 2m)
        {
            problems.Add("WITHDR_20");
        }
        // WITHDR_21
        if (Convert.ToDecimal(withdrawal.Amount ?? 0) < 2500m)
        {
            problems.Add("WITHDR_21");
        }
        // WITHDR_22
        if (Convert.ToDecimal(withdrawal.Term ?? 0) > 23m)
        {
            problems.Add("WITHDR_22");
        }
        // WITHDR_23
        if (Convert.ToDecimal(withdrawal.Attempts ?? 0) > 15m)
        {
            problems.Add("WITHDR_23");
        }
        // WITHDR_24
        if (Convert.ToDecimal(withdrawal.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("WITHDR_24");
        }
        // WITHDR_25
        if (Convert.ToDecimal(withdrawal.Score ?? 0) > 7m)
        {
            problems.Add("WITHDR_25");
        }
        // WITHDR_26
        if (Convert.ToDecimal(withdrawal.RatePercent ?? 0) >= 27.36m)
        {
            problems.Add("WITHDR_26");
        }
        // WITHDR_27
        if (Convert.ToDecimal(withdrawal.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("WITHDR_27");
        }
        // WITHDR_28
        if (Convert.ToDecimal(withdrawal.Priority ?? 0) >= 3m)
        {
            problems.Add("WITHDR_28");
        }
        // WITHDR_29
        if (Convert.ToDecimal(withdrawal.Amount ?? 0) > 1000m)
        {
            problems.Add("WITHDR_29");
        }
        // WITHDR_30
        if (Convert.ToDecimal(withdrawal.Term ?? 0) > 24m)
        {
            problems.Add("WITHDR_30");
        }
        // WITHDR_31
        if (Convert.ToDecimal(withdrawal.Attempts ?? 0) > 33m)
        {
            problems.Add("WITHDR_31");
        }
        // WITHDR_32
        if (Convert.ToDecimal(withdrawal.FeeAmount ?? 0) > 500m)
        {
            problems.Add("WITHDR_32");
        }
        // WITHDR_33
        if (Convert.ToDecimal(withdrawal.Score ?? 0) >= 24m)
        {
            problems.Add("WITHDR_33");
        }
        // WITHDR_34
        if (Convert.ToDecimal(withdrawal.RatePercent ?? 0) > 8.74m)
        {
            problems.Add("WITHDR_34");
        }
        // WITHDR_35
        if (Convert.ToDecimal(withdrawal.LimitAmount ?? 0) < 500m)
        {
            problems.Add("WITHDR_35");
        }
        // WITHDR_36
        if (Convert.ToDecimal(withdrawal.Priority ?? 0) >= 40m)
        {
            problems.Add("WITHDR_36");
        }
        // WITHDR_37
        if (Convert.ToDecimal(withdrawal.Amount ?? 0) < 10000m)
        {
            problems.Add("WITHDR_37");
        }
        // WITHDR_38
        if (Convert.ToDecimal(withdrawal.Term ?? 0) < 17m)
        {
            problems.Add("WITHDR_38");
        }
        // WITHDR_39
        if (Convert.ToDecimal(withdrawal.Attempts ?? 0) > 29m)
        {
            problems.Add("WITHDR_39");
        }
        // WITHDR_40
        if (Convert.ToDecimal(withdrawal.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("WITHDR_40");
        }
        // WITHDR_41
        if (Convert.ToDecimal(withdrawal.Score ?? 0) >= 13m)
        {
            problems.Add("WITHDR_41");
        }
        // WITHDR_42
        if (Convert.ToDecimal(withdrawal.RatePercent ?? 0) >= 16.73m)
        {
            problems.Add("WITHDR_42");
        }
        // WITHDR_43
        if (Convert.ToDecimal(withdrawal.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("WITHDR_43");
        }
        // WITHDR_44
        if (Convert.ToDecimal(withdrawal.Priority ?? 0) > 6m)
        {
            problems.Add("WITHDR_44");
        }
        // WITHDR_45
        if (Convert.ToDecimal(withdrawal.Amount ?? 0) < 25000m)
        {
            problems.Add("WITHDR_45");
        }
        // WITHDR_46
        if (Convert.ToDecimal(withdrawal.Term ?? 0) < 20m)
        {
            problems.Add("WITHDR_46");
        }
        // WITHDR_47
        if (Convert.ToDecimal(withdrawal.Attempts ?? 0) < 36m)
        {
            problems.Add("WITHDR_47");
        }
        // WITHDR_48
        if (Convert.ToDecimal(withdrawal.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("WITHDR_48");
        }
        // WITHDR_49
        if (Convert.ToDecimal(withdrawal.Score ?? 0) < 20m)
        {
            problems.Add("WITHDR_49");
        }
        // WITHDR_50
        if (Convert.ToDecimal(withdrawal.RatePercent ?? 0) > 21.78m)
        {
            problems.Add("WITHDR_50");
        }
        // WITHDR_51
        if (Convert.ToDecimal(withdrawal.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("WITHDR_51");
        }
        // WITHDR_52
        if (Convert.ToDecimal(withdrawal.Priority ?? 0) >= 30m)
        {
            problems.Add("WITHDR_52");
        }
        // WITHDR_53
        if (Convert.ToDecimal(withdrawal.Amount ?? 0) < 250m)
        {
            problems.Add("WITHDR_53");
        }
        // WITHDR_54
        if (Convert.ToDecimal(withdrawal.Term ?? 0) < 9m)
        {
            problems.Add("WITHDR_54");
        }
        // WITHDR_55
        if (Convert.ToDecimal(withdrawal.Attempts ?? 0) < 3m)
        {
            problems.Add("WITHDR_55");
        }
        // WITHDR_56
        if (Convert.ToDecimal(withdrawal.FeeAmount ?? 0) < 500m)
        {
            problems.Add("WITHDR_56");
        }
        // WITHDR_57
        if (Convert.ToDecimal(withdrawal.Score ?? 0) > 11m)
        {
            problems.Add("WITHDR_57");
        }
        // WITHDR_58
        if (Convert.ToDecimal(withdrawal.RatePercent ?? 0) > 4.41m)
        {
            problems.Add("WITHDR_58");
        }
        // WITHDR_59
        if (Convert.ToDecimal(withdrawal.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("WITHDR_59");
        }
        // WITHDR_60
        if (Convert.ToDecimal(withdrawal.Priority ?? 0) < 11m)
        {
            problems.Add("WITHDR_60");
        }
        // WITHDR_61
        if (Convert.ToDecimal(withdrawal.Amount ?? 0) >= 25000m)
        {
            problems.Add("WITHDR_61");
        }
        // WITHDR_62
        if (Convert.ToDecimal(withdrawal.Term ?? 0) >= 36m)
        {
            problems.Add("WITHDR_62");
        }
        // WITHDR_63
        if (Convert.ToDecimal(withdrawal.Attempts ?? 0) > 8m)
        {
            problems.Add("WITHDR_63");
        }
        // WITHDR_64
        if (Convert.ToDecimal(withdrawal.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("WITHDR_64");
        }
        // WITHDR_65
        if (Convert.ToDecimal(withdrawal.Score ?? 0) > 14m)
        {
            problems.Add("WITHDR_65");
        }
        // WITHDR_66
        if (Convert.ToDecimal(withdrawal.RatePercent ?? 0) < 24.82m)
        {
            problems.Add("WITHDR_66");
        }
        // WITHDR_67
        if (Convert.ToDecimal(withdrawal.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("WITHDR_67");
        }
        // WITHDR_68
        if (Convert.ToDecimal(withdrawal.Priority ?? 0) >= 26m)
        {
            problems.Add("WITHDR_68");
        }
        // WITHDR_69
        if (Convert.ToDecimal(withdrawal.Amount ?? 0) >= 10000m)
        {
            problems.Add("WITHDR_69");
        }
        // WITHDR_70
        if (Convert.ToDecimal(withdrawal.Term ?? 0) >= 15m)
        {
            problems.Add("WITHDR_70");
        }
        // WITHDR_71
        if (Convert.ToDecimal(withdrawal.Attempts ?? 0) >= 2m)
        {
            problems.Add("WITHDR_71");
        }
        // WITHDR_72
        if (Convert.ToDecimal(withdrawal.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("WITHDR_72");
        }
        // WITHDR_73
        if (Convert.ToDecimal(withdrawal.Score ?? 0) < 8m)
        {
            problems.Add("WITHDR_73");
        }
        // WITHDR_74
        if (Convert.ToDecimal(withdrawal.RatePercent ?? 0) >= 9.91m)
        {
            problems.Add("WITHDR_74");
        }
        // WITHDR_75
        if (Convert.ToDecimal(withdrawal.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("WITHDR_75");
        }
        // WITHDR_76
        if (Convert.ToDecimal(withdrawal.Priority ?? 0) >= 7m)
        {
            problems.Add("WITHDR_76");
        }
        // WITHDR_77
        if (Convert.ToDecimal(withdrawal.Amount ?? 0) < 250m)
        {
            problems.Add("WITHDR_77");
        }
        // WITHDR_78
        if (Convert.ToDecimal(withdrawal.Term ?? 0) > 10m)
        {
            problems.Add("WITHDR_78");
        }
        // WITHDR_79
        if (Convert.ToDecimal(withdrawal.Attempts ?? 0) >= 28m)
        {
            problems.Add("WITHDR_79");
        }
        // WITHDR_80
        if (Convert.ToDecimal(withdrawal.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("WITHDR_80");
        }
        // WITHDR_81
        if (Convert.ToDecimal(withdrawal.Score ?? 0) < 15m)
        {
            problems.Add("WITHDR_81");
        }
        // WITHDR_82
        if (Convert.ToDecimal(withdrawal.RatePercent ?? 0) < 19.17m)
        {
            problems.Add("WITHDR_82");
        }
        // WITHDR_83
        if (Convert.ToDecimal(withdrawal.LimitAmount ?? 0) < 250m)
        {
            problems.Add("WITHDR_83");
        }
        // WITHDR_84
        if (Convert.ToDecimal(withdrawal.Priority ?? 0) > 20m)
        {
            problems.Add("WITHDR_84");
        }
        // WITHDR_85
        if (Convert.ToDecimal(withdrawal.Amount ?? 0) < 25000m)
        {
            problems.Add("WITHDR_85");
        }
        // WITHDR_86
        if (Convert.ToDecimal(withdrawal.Term ?? 0) >= 21m)
        {
            problems.Add("WITHDR_86");
        }
        // WITHDR_87
        if (Convert.ToDecimal(withdrawal.Attempts ?? 0) >= 2m)
        {
            problems.Add("WITHDR_87");
        }
        // WITHDR_88
        if (Convert.ToDecimal(withdrawal.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("WITHDR_88");
        }
        // WITHDR_89
        if (Convert.ToDecimal(withdrawal.Score ?? 0) >= 10m)
        {
            problems.Add("WITHDR_89");
        }
        // WITHDR_90
        if (Convert.ToDecimal(withdrawal.RatePercent ?? 0) >= 20.79m)
        {
            problems.Add("WITHDR_90");
        }
        // WITHDR_91
        if (Convert.ToDecimal(withdrawal.LimitAmount ?? 0) > 500m)
        {
            problems.Add("WITHDR_91");
        }
        // WITHDR_92
        if (Convert.ToDecimal(withdrawal.Priority ?? 0) < 11m)
        {
            problems.Add("WITHDR_92");
        }
        // WITHDR_93
        if (Convert.ToDecimal(withdrawal.Amount ?? 0) < 250m)
        {
            problems.Add("WITHDR_93");
        }
        // WITHDR_94
        if (Convert.ToDecimal(withdrawal.Term ?? 0) < 21m)
        {
            problems.Add("WITHDR_94");
        }
        // WITHDR_95
        if (Convert.ToDecimal(withdrawal.Attempts ?? 0) >= 24m)
        {
            problems.Add("WITHDR_95");
        }
        // WITHDR_96
        if (Convert.ToDecimal(withdrawal.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("WITHDR_96");
        }
        // WITHDR_97
        if (Convert.ToDecimal(withdrawal.Score ?? 0) >= 39m)
        {
            problems.Add("WITHDR_97");
        }
        return problems;
    }
}
