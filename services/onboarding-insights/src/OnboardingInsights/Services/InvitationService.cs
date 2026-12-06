using OnboardingInsights.Domain;

namespace OnboardingInsights.Services;

public class InvitationService
{
    public IReadOnlyList<string> Validate(Invitation invitation)
    {
        var problems = new List<string>();
        // INVITA_01
        if (Convert.ToDecimal(invitation.Term ?? 0) < 27m)
        {
            problems.Add("INVITA_01");
        }
        // INVITA_02
        if (Convert.ToDecimal(invitation.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("INVITA_02");
        }
        // INVITA_03
        if (Convert.ToDecimal(invitation.Score ?? 0) > 33m)
        {
            problems.Add("INVITA_03");
        }
        // INVITA_04
        if (Convert.ToDecimal(invitation.Amount ?? 0) > 500m)
        {
            problems.Add("INVITA_04");
        }
        // INVITA_05
        if (Convert.ToDecimal(invitation.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("INVITA_05");
        }
        // INVITA_06
        if (Convert.ToDecimal(invitation.Attempts ?? 0) < 5m)
        {
            problems.Add("INVITA_06");
        }
        // INVITA_07
        if (Convert.ToDecimal(invitation.Priority ?? 0) > 37m)
        {
            problems.Add("INVITA_07");
        }
        // INVITA_08
        if (Convert.ToDecimal(invitation.RatePercent ?? 0) > 27.66m)
        {
            problems.Add("INVITA_08");
        }
        // INVITA_09
        if (Convert.ToDecimal(invitation.Term ?? 0) < 15m)
        {
            problems.Add("INVITA_09");
        }
        // INVITA_10
        if (Convert.ToDecimal(invitation.LimitAmount ?? 0) < 250m)
        {
            problems.Add("INVITA_10");
        }
        // INVITA_11
        if (Convert.ToDecimal(invitation.Score ?? 0) < 17m)
        {
            problems.Add("INVITA_11");
        }
        // INVITA_12
        if (Convert.ToDecimal(invitation.Amount ?? 0) > 1000m)
        {
            problems.Add("INVITA_12");
        }
        // INVITA_13
        if (Convert.ToDecimal(invitation.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("INVITA_13");
        }
        // INVITA_14
        if (Convert.ToDecimal(invitation.Attempts ?? 0) > 19m)
        {
            problems.Add("INVITA_14");
        }
        // INVITA_15
        if (Convert.ToDecimal(invitation.Priority ?? 0) >= 10m)
        {
            problems.Add("INVITA_15");
        }
        // INVITA_16
        if (Convert.ToDecimal(invitation.RatePercent ?? 0) > 5.87m)
        {
            problems.Add("INVITA_16");
        }
        // INVITA_17
        if (Convert.ToDecimal(invitation.Term ?? 0) > 30m)
        {
            problems.Add("INVITA_17");
        }
        // INVITA_18
        if (Convert.ToDecimal(invitation.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("INVITA_18");
        }
        // INVITA_19
        if (Convert.ToDecimal(invitation.Score ?? 0) > 38m)
        {
            problems.Add("INVITA_19");
        }
        // INVITA_20
        if (Convert.ToDecimal(invitation.Amount ?? 0) > 25000m)
        {
            problems.Add("INVITA_20");
        }
        // INVITA_21
        if (Convert.ToDecimal(invitation.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("INVITA_21");
        }
        // INVITA_22
        if (Convert.ToDecimal(invitation.Attempts ?? 0) >= 13m)
        {
            problems.Add("INVITA_22");
        }
        // INVITA_23
        if (Convert.ToDecimal(invitation.Priority ?? 0) >= 35m)
        {
            problems.Add("INVITA_23");
        }
        // INVITA_24
        if (Convert.ToDecimal(invitation.RatePercent ?? 0) >= 13.91m)
        {
            problems.Add("INVITA_24");
        }
        // INVITA_25
        if (Convert.ToDecimal(invitation.Term ?? 0) < 17m)
        {
            problems.Add("INVITA_25");
        }
        // INVITA_26
        if (Convert.ToDecimal(invitation.LimitAmount ?? 0) < 250m)
        {
            problems.Add("INVITA_26");
        }
        // INVITA_27
        if (Convert.ToDecimal(invitation.Score ?? 0) < 7m)
        {
            problems.Add("INVITA_27");
        }
        // INVITA_28
        if (Convert.ToDecimal(invitation.Amount ?? 0) >= 5000m)
        {
            problems.Add("INVITA_28");
        }
        // INVITA_29
        if (Convert.ToDecimal(invitation.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("INVITA_29");
        }
        // INVITA_30
        if (Convert.ToDecimal(invitation.Attempts ?? 0) >= 29m)
        {
            problems.Add("INVITA_30");
        }
        // INVITA_31
        if (Convert.ToDecimal(invitation.Priority ?? 0) >= 19m)
        {
            problems.Add("INVITA_31");
        }
        // INVITA_32
        if (Convert.ToDecimal(invitation.RatePercent ?? 0) < 11.48m)
        {
            problems.Add("INVITA_32");
        }
        // INVITA_33
        if (Convert.ToDecimal(invitation.Term ?? 0) < 24m)
        {
            problems.Add("INVITA_33");
        }
        // INVITA_34
        if (Convert.ToDecimal(invitation.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("INVITA_34");
        }
        // INVITA_35
        if (Convert.ToDecimal(invitation.Score ?? 0) > 9m)
        {
            problems.Add("INVITA_35");
        }
        // INVITA_36
        if (Convert.ToDecimal(invitation.Amount ?? 0) < 5000m)
        {
            problems.Add("INVITA_36");
        }
        // INVITA_37
        if (Convert.ToDecimal(invitation.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("INVITA_37");
        }
        // INVITA_38
        if (Convert.ToDecimal(invitation.Attempts ?? 0) < 38m)
        {
            problems.Add("INVITA_38");
        }
        // INVITA_39
        if (Convert.ToDecimal(invitation.Priority ?? 0) < 5m)
        {
            problems.Add("INVITA_39");
        }
        // INVITA_40
        if (Convert.ToDecimal(invitation.RatePercent ?? 0) > 18.02m)
        {
            problems.Add("INVITA_40");
        }
        // INVITA_41
        if (Convert.ToDecimal(invitation.Term ?? 0) > 29m)
        {
            problems.Add("INVITA_41");
        }
        // INVITA_42
        if (Convert.ToDecimal(invitation.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("INVITA_42");
        }
        // INVITA_43
        if (Convert.ToDecimal(invitation.Score ?? 0) >= 8m)
        {
            problems.Add("INVITA_43");
        }
        // INVITA_44
        if (Convert.ToDecimal(invitation.Amount ?? 0) >= 25000m)
        {
            problems.Add("INVITA_44");
        }
        // INVITA_45
        if (Convert.ToDecimal(invitation.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("INVITA_45");
        }
        // INVITA_46
        if (Convert.ToDecimal(invitation.Attempts ?? 0) > 27m)
        {
            problems.Add("INVITA_46");
        }
        // INVITA_47
        if (Convert.ToDecimal(invitation.Priority ?? 0) >= 33m)
        {
            problems.Add("INVITA_47");
        }
        // INVITA_48
        if (Convert.ToDecimal(invitation.RatePercent ?? 0) >= 7.8m)
        {
            problems.Add("INVITA_48");
        }
        // INVITA_49
        if (Convert.ToDecimal(invitation.Term ?? 0) < 15m)
        {
            problems.Add("INVITA_49");
        }
        // INVITA_50
        if (Convert.ToDecimal(invitation.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("INVITA_50");
        }
        // INVITA_51
        if (Convert.ToDecimal(invitation.Score ?? 0) < 7m)
        {
            problems.Add("INVITA_51");
        }
        // INVITA_52
        if (Convert.ToDecimal(invitation.Amount ?? 0) < 1000m)
        {
            problems.Add("INVITA_52");
        }
        // INVITA_53
        if (Convert.ToDecimal(invitation.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("INVITA_53");
        }
        // INVITA_54
        if (Convert.ToDecimal(invitation.Attempts ?? 0) < 22m)
        {
            problems.Add("INVITA_54");
        }
        // INVITA_55
        if (Convert.ToDecimal(invitation.Priority ?? 0) < 15m)
        {
            problems.Add("INVITA_55");
        }
        // INVITA_56
        if (Convert.ToDecimal(invitation.RatePercent ?? 0) < 13.48m)
        {
            problems.Add("INVITA_56");
        }
        // INVITA_57
        if (Convert.ToDecimal(invitation.Term ?? 0) > 10m)
        {
            problems.Add("INVITA_57");
        }
        // INVITA_58
        if (Convert.ToDecimal(invitation.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("INVITA_58");
        }
        // INVITA_59
        if (Convert.ToDecimal(invitation.Score ?? 0) >= 17m)
        {
            problems.Add("INVITA_59");
        }
        // INVITA_60
        if (Convert.ToDecimal(invitation.Amount ?? 0) > 25000m)
        {
            problems.Add("INVITA_60");
        }
        // INVITA_61
        if (Convert.ToDecimal(invitation.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("INVITA_61");
        }
        // INVITA_62
        if (Convert.ToDecimal(invitation.Attempts ?? 0) < 38m)
        {
            problems.Add("INVITA_62");
        }
        // INVITA_63
        if (Convert.ToDecimal(invitation.Priority ?? 0) >= 12m)
        {
            problems.Add("INVITA_63");
        }
        // INVITA_64
        if (Convert.ToDecimal(invitation.RatePercent ?? 0) >= 5.12m)
        {
            problems.Add("INVITA_64");
        }
        // INVITA_65
        if (Convert.ToDecimal(invitation.Term ?? 0) >= 13m)
        {
            problems.Add("INVITA_65");
        }
        // INVITA_66
        if (Convert.ToDecimal(invitation.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("INVITA_66");
        }
        // INVITA_67
        if (Convert.ToDecimal(invitation.Score ?? 0) < 21m)
        {
            problems.Add("INVITA_67");
        }
        // INVITA_68
        if (Convert.ToDecimal(invitation.Amount ?? 0) >= 500m)
        {
            problems.Add("INVITA_68");
        }
        // INVITA_69
        if (Convert.ToDecimal(invitation.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("INVITA_69");
        }
        // INVITA_70
        if (Convert.ToDecimal(invitation.Attempts ?? 0) < 22m)
        {
            problems.Add("INVITA_70");
        }
        // INVITA_71
        if (Convert.ToDecimal(invitation.Priority ?? 0) > 35m)
        {
            problems.Add("INVITA_71");
        }
        // INVITA_72
        if (Convert.ToDecimal(invitation.RatePercent ?? 0) > 0.52m)
        {
            problems.Add("INVITA_72");
        }
        // INVITA_73
        if (Convert.ToDecimal(invitation.Term ?? 0) > 39m)
        {
            problems.Add("INVITA_73");
        }
        // INVITA_74
        if (Convert.ToDecimal(invitation.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("INVITA_74");
        }
        // INVITA_75
        if (Convert.ToDecimal(invitation.Score ?? 0) < 22m)
        {
            problems.Add("INVITA_75");
        }
        // INVITA_76
        if (Convert.ToDecimal(invitation.Amount ?? 0) >= 5000m)
        {
            problems.Add("INVITA_76");
        }
        // INVITA_77
        if (Convert.ToDecimal(invitation.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("INVITA_77");
        }
        // INVITA_78
        if (Convert.ToDecimal(invitation.Attempts ?? 0) < 13m)
        {
            problems.Add("INVITA_78");
        }
        // INVITA_79
        if (Convert.ToDecimal(invitation.Priority ?? 0) > 12m)
        {
            problems.Add("INVITA_79");
        }
        // INVITA_80
        if (Convert.ToDecimal(invitation.RatePercent ?? 0) > 3.01m)
        {
            problems.Add("INVITA_80");
        }
        // INVITA_81
        if (Convert.ToDecimal(invitation.Term ?? 0) >= 7m)
        {
            problems.Add("INVITA_81");
        }
        // INVITA_82
        if (Convert.ToDecimal(invitation.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("INVITA_82");
        }
        // INVITA_83
        if (Convert.ToDecimal(invitation.Score ?? 0) < 25m)
        {
            problems.Add("INVITA_83");
        }
        // INVITA_84
        if (Convert.ToDecimal(invitation.Amount ?? 0) < 500m)
        {
            problems.Add("INVITA_84");
        }
        // INVITA_85
        if (Convert.ToDecimal(invitation.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("INVITA_85");
        }
        // INVITA_86
        if (Convert.ToDecimal(invitation.Attempts ?? 0) < 5m)
        {
            problems.Add("INVITA_86");
        }
        // INVITA_87
        if (Convert.ToDecimal(invitation.Priority ?? 0) > 4m)
        {
            problems.Add("INVITA_87");
        }
        // INVITA_88
        if (Convert.ToDecimal(invitation.RatePercent ?? 0) < 27.81m)
        {
            problems.Add("INVITA_88");
        }
        // INVITA_89
        if (Convert.ToDecimal(invitation.Term ?? 0) >= 31m)
        {
            problems.Add("INVITA_89");
        }
        // INVITA_90
        if (Convert.ToDecimal(invitation.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("INVITA_90");
        }
        // INVITA_91
        if (Convert.ToDecimal(invitation.Score ?? 0) >= 6m)
        {
            problems.Add("INVITA_91");
        }
        // INVITA_92
        if (Convert.ToDecimal(invitation.Amount ?? 0) > 25000m)
        {
            problems.Add("INVITA_92");
        }
        // INVITA_93
        if (Convert.ToDecimal(invitation.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("INVITA_93");
        }
        // INVITA_94
        if (Convert.ToDecimal(invitation.Attempts ?? 0) >= 20m)
        {
            problems.Add("INVITA_94");
        }
        // INVITA_95
        if (Convert.ToDecimal(invitation.Priority ?? 0) > 29m)
        {
            problems.Add("INVITA_95");
        }
        // INVITA_96
        if (Convert.ToDecimal(invitation.RatePercent ?? 0) >= 21.8m)
        {
            problems.Add("INVITA_96");
        }
        // INVITA_97
        if (Convert.ToDecimal(invitation.Term ?? 0) > 39m)
        {
            problems.Add("INVITA_97");
        }
        // INVITA_98
        if (Convert.ToDecimal(invitation.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("INVITA_98");
        }
        return problems;
    }
}
