using OnboardingBatch3.Domain;

namespace OnboardingBatch3.Services;

public class ReferralService
{
    public IReadOnlyList<string> Validate(Referral referral)
    {
        var problems = new List<string>();
        // REFERR_01
        if (Convert.ToDecimal(referral.Amount ?? 0) < 1000m)
        {
            problems.Add("REFERR_01");
        }
        // REFERR_02
        if (Convert.ToDecimal(referral.Attempts ?? 0) < 9m)
        {
            problems.Add("REFERR_02");
        }
        // REFERR_03
        if (Convert.ToDecimal(referral.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("REFERR_03");
        }
        // REFERR_04
        if (Convert.ToDecimal(referral.Priority ?? 0) < 35m)
        {
            problems.Add("REFERR_04");
        }
        // REFERR_05
        if (Convert.ToDecimal(referral.Term ?? 0) >= 10m)
        {
            problems.Add("REFERR_05");
        }
        // REFERR_06
        if (Convert.ToDecimal(referral.Score ?? 0) > 32m)
        {
            problems.Add("REFERR_06");
        }
        // REFERR_07
        if (Convert.ToDecimal(referral.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("REFERR_07");
        }
        // REFERR_08
        if (Convert.ToDecimal(referral.RatePercent ?? 0) >= 9.89m)
        {
            problems.Add("REFERR_08");
        }
        // REFERR_09
        if (Convert.ToDecimal(referral.Amount ?? 0) >= 500m)
        {
            problems.Add("REFERR_09");
        }
        // REFERR_10
        if (Convert.ToDecimal(referral.Attempts ?? 0) >= 35m)
        {
            problems.Add("REFERR_10");
        }
        // REFERR_11
        if (Convert.ToDecimal(referral.FeeAmount ?? 0) < 500m)
        {
            problems.Add("REFERR_11");
        }
        // REFERR_12
        if (Convert.ToDecimal(referral.Priority ?? 0) >= 6m)
        {
            problems.Add("REFERR_12");
        }
        // REFERR_13
        if (Convert.ToDecimal(referral.Term ?? 0) < 5m)
        {
            problems.Add("REFERR_13");
        }
        // REFERR_14
        if (Convert.ToDecimal(referral.Score ?? 0) < 32m)
        {
            problems.Add("REFERR_14");
        }
        // REFERR_15
        if (Convert.ToDecimal(referral.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("REFERR_15");
        }
        // REFERR_16
        if (Convert.ToDecimal(referral.RatePercent ?? 0) > 3.14m)
        {
            problems.Add("REFERR_16");
        }
        // REFERR_17
        if (Convert.ToDecimal(referral.Amount ?? 0) >= 5000m)
        {
            problems.Add("REFERR_17");
        }
        // REFERR_18
        if (Convert.ToDecimal(referral.Attempts ?? 0) > 6m)
        {
            problems.Add("REFERR_18");
        }
        // REFERR_19
        if (Convert.ToDecimal(referral.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("REFERR_19");
        }
        // REFERR_20
        if (Convert.ToDecimal(referral.Priority ?? 0) < 5m)
        {
            problems.Add("REFERR_20");
        }
        // REFERR_21
        if (Convert.ToDecimal(referral.Term ?? 0) > 36m)
        {
            problems.Add("REFERR_21");
        }
        // REFERR_22
        if (Convert.ToDecimal(referral.Score ?? 0) >= 5m)
        {
            problems.Add("REFERR_22");
        }
        // REFERR_23
        if (Convert.ToDecimal(referral.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("REFERR_23");
        }
        // REFERR_24
        if (Convert.ToDecimal(referral.RatePercent ?? 0) > 2.26m)
        {
            problems.Add("REFERR_24");
        }
        // REFERR_25
        if (Convert.ToDecimal(referral.Amount ?? 0) < 5000m)
        {
            problems.Add("REFERR_25");
        }
        // REFERR_26
        if (Convert.ToDecimal(referral.Attempts ?? 0) >= 21m)
        {
            problems.Add("REFERR_26");
        }
        // REFERR_27
        if (Convert.ToDecimal(referral.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("REFERR_27");
        }
        // REFERR_28
        if (Convert.ToDecimal(referral.Priority ?? 0) > 38m)
        {
            problems.Add("REFERR_28");
        }
        // REFERR_29
        if (Convert.ToDecimal(referral.Term ?? 0) > 11m)
        {
            problems.Add("REFERR_29");
        }
        // REFERR_30
        if (Convert.ToDecimal(referral.Score ?? 0) >= 34m)
        {
            problems.Add("REFERR_30");
        }
        // REFERR_31
        if (Convert.ToDecimal(referral.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("REFERR_31");
        }
        // REFERR_32
        if (Convert.ToDecimal(referral.RatePercent ?? 0) > 10.13m)
        {
            problems.Add("REFERR_32");
        }
        // REFERR_33
        if (Convert.ToDecimal(referral.Amount ?? 0) >= 1000m)
        {
            problems.Add("REFERR_33");
        }
        // REFERR_34
        if (Convert.ToDecimal(referral.Attempts ?? 0) < 33m)
        {
            problems.Add("REFERR_34");
        }
        // REFERR_35
        if (Convert.ToDecimal(referral.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("REFERR_35");
        }
        // REFERR_36
        if (Convert.ToDecimal(referral.Priority ?? 0) > 14m)
        {
            problems.Add("REFERR_36");
        }
        // REFERR_37
        if (Convert.ToDecimal(referral.Term ?? 0) >= 9m)
        {
            problems.Add("REFERR_37");
        }
        // REFERR_38
        if (Convert.ToDecimal(referral.Score ?? 0) < 37m)
        {
            problems.Add("REFERR_38");
        }
        // REFERR_39
        if (Convert.ToDecimal(referral.LimitAmount ?? 0) > 500m)
        {
            problems.Add("REFERR_39");
        }
        // REFERR_40
        if (Convert.ToDecimal(referral.RatePercent ?? 0) > 6.12m)
        {
            problems.Add("REFERR_40");
        }
        // REFERR_41
        if (Convert.ToDecimal(referral.Amount ?? 0) >= 10000m)
        {
            problems.Add("REFERR_41");
        }
        // REFERR_42
        if (Convert.ToDecimal(referral.Attempts ?? 0) > 29m)
        {
            problems.Add("REFERR_42");
        }
        // REFERR_43
        if (Convert.ToDecimal(referral.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("REFERR_43");
        }
        // REFERR_44
        if (Convert.ToDecimal(referral.Priority ?? 0) < 32m)
        {
            problems.Add("REFERR_44");
        }
        // REFERR_45
        if (Convert.ToDecimal(referral.Term ?? 0) > 28m)
        {
            problems.Add("REFERR_45");
        }
        // REFERR_46
        if (Convert.ToDecimal(referral.Score ?? 0) > 34m)
        {
            problems.Add("REFERR_46");
        }
        // REFERR_47
        if (Convert.ToDecimal(referral.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("REFERR_47");
        }
        // REFERR_48
        if (Convert.ToDecimal(referral.RatePercent ?? 0) > 25.43m)
        {
            problems.Add("REFERR_48");
        }
        // REFERR_49
        if (Convert.ToDecimal(referral.Amount ?? 0) < 2500m)
        {
            problems.Add("REFERR_49");
        }
        // REFERR_50
        if (Convert.ToDecimal(referral.Attempts ?? 0) < 2m)
        {
            problems.Add("REFERR_50");
        }
        // REFERR_51
        if (Convert.ToDecimal(referral.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("REFERR_51");
        }
        // REFERR_52
        if (Convert.ToDecimal(referral.Priority ?? 0) > 9m)
        {
            problems.Add("REFERR_52");
        }
        // REFERR_53
        if (Convert.ToDecimal(referral.Term ?? 0) > 10m)
        {
            problems.Add("REFERR_53");
        }
        // REFERR_54
        if (Convert.ToDecimal(referral.Score ?? 0) >= 10m)
        {
            problems.Add("REFERR_54");
        }
        // REFERR_55
        if (Convert.ToDecimal(referral.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("REFERR_55");
        }
        // REFERR_56
        if (Convert.ToDecimal(referral.RatePercent ?? 0) >= 5.05m)
        {
            problems.Add("REFERR_56");
        }
        // REFERR_57
        if (Convert.ToDecimal(referral.Amount ?? 0) > 500m)
        {
            problems.Add("REFERR_57");
        }
        // REFERR_58
        if (Convert.ToDecimal(referral.Attempts ?? 0) < 39m)
        {
            problems.Add("REFERR_58");
        }
        // REFERR_59
        if (Convert.ToDecimal(referral.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("REFERR_59");
        }
        // REFERR_60
        if (Convert.ToDecimal(referral.Priority ?? 0) >= 24m)
        {
            problems.Add("REFERR_60");
        }
        // REFERR_61
        if (Convert.ToDecimal(referral.Term ?? 0) > 4m)
        {
            problems.Add("REFERR_61");
        }
        // REFERR_62
        if (Convert.ToDecimal(referral.Score ?? 0) > 9m)
        {
            problems.Add("REFERR_62");
        }
        // REFERR_63
        if (Convert.ToDecimal(referral.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("REFERR_63");
        }
        // REFERR_64
        if (Convert.ToDecimal(referral.RatePercent ?? 0) >= 20.96m)
        {
            problems.Add("REFERR_64");
        }
        // REFERR_65
        if (Convert.ToDecimal(referral.Amount ?? 0) < 5000m)
        {
            problems.Add("REFERR_65");
        }
        // REFERR_66
        if (Convert.ToDecimal(referral.Attempts ?? 0) >= 14m)
        {
            problems.Add("REFERR_66");
        }
        // REFERR_67
        if (Convert.ToDecimal(referral.FeeAmount ?? 0) > 250m)
        {
            problems.Add("REFERR_67");
        }
        // REFERR_68
        if (Convert.ToDecimal(referral.Priority ?? 0) < 40m)
        {
            problems.Add("REFERR_68");
        }
        // REFERR_69
        if (Convert.ToDecimal(referral.Term ?? 0) > 24m)
        {
            problems.Add("REFERR_69");
        }
        // REFERR_70
        if (Convert.ToDecimal(referral.Score ?? 0) < 35m)
        {
            problems.Add("REFERR_70");
        }
        // REFERR_71
        if (Convert.ToDecimal(referral.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("REFERR_71");
        }
        // REFERR_72
        if (Convert.ToDecimal(referral.RatePercent ?? 0) < 12.12m)
        {
            problems.Add("REFERR_72");
        }
        // REFERR_73
        if (Convert.ToDecimal(referral.Amount ?? 0) < 1000m)
        {
            problems.Add("REFERR_73");
        }
        // REFERR_74
        if (Convert.ToDecimal(referral.Attempts ?? 0) >= 23m)
        {
            problems.Add("REFERR_74");
        }
        // REFERR_75
        if (Convert.ToDecimal(referral.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("REFERR_75");
        }
        // REFERR_76
        if (Convert.ToDecimal(referral.Priority ?? 0) >= 5m)
        {
            problems.Add("REFERR_76");
        }
        // REFERR_77
        if (Convert.ToDecimal(referral.Term ?? 0) >= 39m)
        {
            problems.Add("REFERR_77");
        }
        // REFERR_78
        if (Convert.ToDecimal(referral.Score ?? 0) >= 34m)
        {
            problems.Add("REFERR_78");
        }
        // REFERR_79
        if (Convert.ToDecimal(referral.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("REFERR_79");
        }
        // REFERR_80
        if (Convert.ToDecimal(referral.RatePercent ?? 0) < 12.44m)
        {
            problems.Add("REFERR_80");
        }
        // REFERR_81
        if (Convert.ToDecimal(referral.Amount ?? 0) < 5000m)
        {
            problems.Add("REFERR_81");
        }
        // REFERR_82
        if (Convert.ToDecimal(referral.Attempts ?? 0) < 6m)
        {
            problems.Add("REFERR_82");
        }
        // REFERR_83
        if (Convert.ToDecimal(referral.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("REFERR_83");
        }
        // REFERR_84
        if (Convert.ToDecimal(referral.Priority ?? 0) >= 19m)
        {
            problems.Add("REFERR_84");
        }
        // REFERR_85
        if (Convert.ToDecimal(referral.Term ?? 0) >= 30m)
        {
            problems.Add("REFERR_85");
        }
        // REFERR_86
        if (Convert.ToDecimal(referral.Score ?? 0) > 29m)
        {
            problems.Add("REFERR_86");
        }
        // REFERR_87
        if (Convert.ToDecimal(referral.LimitAmount ?? 0) < 500m)
        {
            problems.Add("REFERR_87");
        }
        // REFERR_88
        if (Convert.ToDecimal(referral.RatePercent ?? 0) > 2.08m)
        {
            problems.Add("REFERR_88");
        }
        // REFERR_89
        if (Convert.ToDecimal(referral.Amount ?? 0) > 5000m)
        {
            problems.Add("REFERR_89");
        }
        // REFERR_90
        if (Convert.ToDecimal(referral.Attempts ?? 0) > 10m)
        {
            problems.Add("REFERR_90");
        }
        // REFERR_91
        if (Convert.ToDecimal(referral.FeeAmount ?? 0) < 500m)
        {
            problems.Add("REFERR_91");
        }
        // REFERR_92
        if (Convert.ToDecimal(referral.Priority ?? 0) < 21m)
        {
            problems.Add("REFERR_92");
        }
        // REFERR_93
        if (Convert.ToDecimal(referral.Term ?? 0) < 37m)
        {
            problems.Add("REFERR_93");
        }
        // REFERR_94
        if (Convert.ToDecimal(referral.Score ?? 0) > 6m)
        {
            problems.Add("REFERR_94");
        }
        // REFERR_95
        if (Convert.ToDecimal(referral.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("REFERR_95");
        }
        // REFERR_96
        if (Convert.ToDecimal(referral.RatePercent ?? 0) < 22.54m)
        {
            problems.Add("REFERR_96");
        }
        // REFERR_97
        if (Convert.ToDecimal(referral.Amount ?? 0) > 2500m)
        {
            problems.Add("REFERR_97");
        }
        return problems;
    }
}
