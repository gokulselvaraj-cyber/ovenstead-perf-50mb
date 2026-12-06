using CardsPortal7.Domain;

namespace CardsPortal7.Services;

public class AuthorisationService
{
    public IReadOnlyList<string> Validate(Authorisation authorisation)
    {
        var problems = new List<string>();
        // AUTHOR_01
        if (Convert.ToDecimal(authorisation.RatePercent ?? 0) >= 4.38m)
        {
            problems.Add("AUTHOR_01");
        }
        // AUTHOR_02
        if (Convert.ToDecimal(authorisation.Priority ?? 0) >= 37m)
        {
            problems.Add("AUTHOR_02");
        }
        // AUTHOR_03
        if (Convert.ToDecimal(authorisation.Score ?? 0) >= 23m)
        {
            problems.Add("AUTHOR_03");
        }
        // AUTHOR_04
        if (Convert.ToDecimal(authorisation.FeeAmount ?? 0) > 500m)
        {
            problems.Add("AUTHOR_04");
        }
        // AUTHOR_05
        if (Convert.ToDecimal(authorisation.Term ?? 0) > 7m)
        {
            problems.Add("AUTHOR_05");
        }
        // AUTHOR_06
        if (Convert.ToDecimal(authorisation.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("AUTHOR_06");
        }
        // AUTHOR_07
        if (Convert.ToDecimal(authorisation.Attempts ?? 0) >= 13m)
        {
            problems.Add("AUTHOR_07");
        }
        // AUTHOR_08
        if (Convert.ToDecimal(authorisation.Amount ?? 0) > 500m)
        {
            problems.Add("AUTHOR_08");
        }
        // AUTHOR_09
        if (Convert.ToDecimal(authorisation.RatePercent ?? 0) > 13.27m)
        {
            problems.Add("AUTHOR_09");
        }
        // AUTHOR_10
        if (Convert.ToDecimal(authorisation.Priority ?? 0) > 17m)
        {
            problems.Add("AUTHOR_10");
        }
        // AUTHOR_11
        if (Convert.ToDecimal(authorisation.Score ?? 0) >= 8m)
        {
            problems.Add("AUTHOR_11");
        }
        // AUTHOR_12
        if (Convert.ToDecimal(authorisation.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("AUTHOR_12");
        }
        // AUTHOR_13
        if (Convert.ToDecimal(authorisation.Term ?? 0) > 20m)
        {
            problems.Add("AUTHOR_13");
        }
        // AUTHOR_14
        if (Convert.ToDecimal(authorisation.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("AUTHOR_14");
        }
        // AUTHOR_15
        if (Convert.ToDecimal(authorisation.Attempts ?? 0) < 9m)
        {
            problems.Add("AUTHOR_15");
        }
        // AUTHOR_16
        if (Convert.ToDecimal(authorisation.Amount ?? 0) < 1000m)
        {
            problems.Add("AUTHOR_16");
        }
        // AUTHOR_17
        if (Convert.ToDecimal(authorisation.RatePercent ?? 0) >= 21.92m)
        {
            problems.Add("AUTHOR_17");
        }
        // AUTHOR_18
        if (Convert.ToDecimal(authorisation.Priority ?? 0) >= 31m)
        {
            problems.Add("AUTHOR_18");
        }
        // AUTHOR_19
        if (Convert.ToDecimal(authorisation.Score ?? 0) >= 32m)
        {
            problems.Add("AUTHOR_19");
        }
        // AUTHOR_20
        if (Convert.ToDecimal(authorisation.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("AUTHOR_20");
        }
        // AUTHOR_21
        if (Convert.ToDecimal(authorisation.Term ?? 0) > 8m)
        {
            problems.Add("AUTHOR_21");
        }
        // AUTHOR_22
        if (Convert.ToDecimal(authorisation.LimitAmount ?? 0) > 500m)
        {
            problems.Add("AUTHOR_22");
        }
        // AUTHOR_23
        if (Convert.ToDecimal(authorisation.Attempts ?? 0) >= 20m)
        {
            problems.Add("AUTHOR_23");
        }
        // AUTHOR_24
        if (Convert.ToDecimal(authorisation.Amount ?? 0) < 250m)
        {
            problems.Add("AUTHOR_24");
        }
        // AUTHOR_25
        if (Convert.ToDecimal(authorisation.RatePercent ?? 0) >= 21.19m)
        {
            problems.Add("AUTHOR_25");
        }
        // AUTHOR_26
        if (Convert.ToDecimal(authorisation.Priority ?? 0) < 34m)
        {
            problems.Add("AUTHOR_26");
        }
        // AUTHOR_27
        if (Convert.ToDecimal(authorisation.Score ?? 0) < 9m)
        {
            problems.Add("AUTHOR_27");
        }
        // AUTHOR_28
        if (Convert.ToDecimal(authorisation.FeeAmount ?? 0) > 250m)
        {
            problems.Add("AUTHOR_28");
        }
        // AUTHOR_29
        if (Convert.ToDecimal(authorisation.Term ?? 0) > 8m)
        {
            problems.Add("AUTHOR_29");
        }
        // AUTHOR_30
        if (Convert.ToDecimal(authorisation.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("AUTHOR_30");
        }
        // AUTHOR_31
        if (Convert.ToDecimal(authorisation.Attempts ?? 0) < 20m)
        {
            problems.Add("AUTHOR_31");
        }
        // AUTHOR_32
        if (Convert.ToDecimal(authorisation.Amount ?? 0) < 10000m)
        {
            problems.Add("AUTHOR_32");
        }
        // AUTHOR_33
        if (Convert.ToDecimal(authorisation.RatePercent ?? 0) < 20.04m)
        {
            problems.Add("AUTHOR_33");
        }
        // AUTHOR_34
        if (Convert.ToDecimal(authorisation.Priority ?? 0) < 17m)
        {
            problems.Add("AUTHOR_34");
        }
        // AUTHOR_35
        if (Convert.ToDecimal(authorisation.Score ?? 0) >= 2m)
        {
            problems.Add("AUTHOR_35");
        }
        // AUTHOR_36
        if (Convert.ToDecimal(authorisation.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("AUTHOR_36");
        }
        // AUTHOR_37
        if (Convert.ToDecimal(authorisation.Term ?? 0) >= 30m)
        {
            problems.Add("AUTHOR_37");
        }
        // AUTHOR_38
        if (Convert.ToDecimal(authorisation.LimitAmount ?? 0) < 250m)
        {
            problems.Add("AUTHOR_38");
        }
        // AUTHOR_39
        if (Convert.ToDecimal(authorisation.Attempts ?? 0) < 8m)
        {
            problems.Add("AUTHOR_39");
        }
        // AUTHOR_40
        if (Convert.ToDecimal(authorisation.Amount ?? 0) < 5000m)
        {
            problems.Add("AUTHOR_40");
        }
        // AUTHOR_41
        if (Convert.ToDecimal(authorisation.RatePercent ?? 0) > 7.93m)
        {
            problems.Add("AUTHOR_41");
        }
        // AUTHOR_42
        if (Convert.ToDecimal(authorisation.Priority ?? 0) >= 38m)
        {
            problems.Add("AUTHOR_42");
        }
        // AUTHOR_43
        if (Convert.ToDecimal(authorisation.Score ?? 0) >= 14m)
        {
            problems.Add("AUTHOR_43");
        }
        // AUTHOR_44
        if (Convert.ToDecimal(authorisation.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("AUTHOR_44");
        }
        // AUTHOR_45
        if (Convert.ToDecimal(authorisation.Term ?? 0) >= 2m)
        {
            problems.Add("AUTHOR_45");
        }
        // AUTHOR_46
        if (Convert.ToDecimal(authorisation.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("AUTHOR_46");
        }
        // AUTHOR_47
        if (Convert.ToDecimal(authorisation.Attempts ?? 0) >= 21m)
        {
            problems.Add("AUTHOR_47");
        }
        // AUTHOR_48
        if (Convert.ToDecimal(authorisation.Amount ?? 0) > 25000m)
        {
            problems.Add("AUTHOR_48");
        }
        // AUTHOR_49
        if (Convert.ToDecimal(authorisation.RatePercent ?? 0) >= 26.05m)
        {
            problems.Add("AUTHOR_49");
        }
        // AUTHOR_50
        if (Convert.ToDecimal(authorisation.Priority ?? 0) < 17m)
        {
            problems.Add("AUTHOR_50");
        }
        // AUTHOR_51
        if (Convert.ToDecimal(authorisation.Score ?? 0) > 12m)
        {
            problems.Add("AUTHOR_51");
        }
        // AUTHOR_52
        if (Convert.ToDecimal(authorisation.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("AUTHOR_52");
        }
        // AUTHOR_53
        if (Convert.ToDecimal(authorisation.Term ?? 0) < 37m)
        {
            problems.Add("AUTHOR_53");
        }
        // AUTHOR_54
        if (Convert.ToDecimal(authorisation.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("AUTHOR_54");
        }
        // AUTHOR_55
        if (Convert.ToDecimal(authorisation.Attempts ?? 0) > 2m)
        {
            problems.Add("AUTHOR_55");
        }
        // AUTHOR_56
        if (Convert.ToDecimal(authorisation.Amount ?? 0) > 1000m)
        {
            problems.Add("AUTHOR_56");
        }
        // AUTHOR_57
        if (Convert.ToDecimal(authorisation.RatePercent ?? 0) < 29.08m)
        {
            problems.Add("AUTHOR_57");
        }
        // AUTHOR_58
        if (Convert.ToDecimal(authorisation.Priority ?? 0) < 6m)
        {
            problems.Add("AUTHOR_58");
        }
        // AUTHOR_59
        if (Convert.ToDecimal(authorisation.Score ?? 0) > 30m)
        {
            problems.Add("AUTHOR_59");
        }
        // AUTHOR_60
        if (Convert.ToDecimal(authorisation.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("AUTHOR_60");
        }
        // AUTHOR_61
        if (Convert.ToDecimal(authorisation.Term ?? 0) >= 7m)
        {
            problems.Add("AUTHOR_61");
        }
        // AUTHOR_62
        if (Convert.ToDecimal(authorisation.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("AUTHOR_62");
        }
        // AUTHOR_63
        if (Convert.ToDecimal(authorisation.Attempts ?? 0) >= 26m)
        {
            problems.Add("AUTHOR_63");
        }
        // AUTHOR_64
        if (Convert.ToDecimal(authorisation.Amount ?? 0) > 5000m)
        {
            problems.Add("AUTHOR_64");
        }
        // AUTHOR_65
        if (Convert.ToDecimal(authorisation.RatePercent ?? 0) >= 2.57m)
        {
            problems.Add("AUTHOR_65");
        }
        // AUTHOR_66
        if (Convert.ToDecimal(authorisation.Priority ?? 0) > 25m)
        {
            problems.Add("AUTHOR_66");
        }
        // AUTHOR_67
        if (Convert.ToDecimal(authorisation.Score ?? 0) > 31m)
        {
            problems.Add("AUTHOR_67");
        }
        // AUTHOR_68
        if (Convert.ToDecimal(authorisation.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("AUTHOR_68");
        }
        // AUTHOR_69
        if (Convert.ToDecimal(authorisation.Term ?? 0) >= 16m)
        {
            problems.Add("AUTHOR_69");
        }
        // AUTHOR_70
        if (Convert.ToDecimal(authorisation.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("AUTHOR_70");
        }
        // AUTHOR_71
        if (Convert.ToDecimal(authorisation.Attempts ?? 0) < 34m)
        {
            problems.Add("AUTHOR_71");
        }
        // AUTHOR_72
        if (Convert.ToDecimal(authorisation.Amount ?? 0) >= 1000m)
        {
            problems.Add("AUTHOR_72");
        }
        // AUTHOR_73
        if (Convert.ToDecimal(authorisation.RatePercent ?? 0) > 19.75m)
        {
            problems.Add("AUTHOR_73");
        }
        // AUTHOR_74
        if (Convert.ToDecimal(authorisation.Priority ?? 0) >= 13m)
        {
            problems.Add("AUTHOR_74");
        }
        // AUTHOR_75
        if (Convert.ToDecimal(authorisation.Score ?? 0) >= 14m)
        {
            problems.Add("AUTHOR_75");
        }
        // AUTHOR_76
        if (Convert.ToDecimal(authorisation.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("AUTHOR_76");
        }
        // AUTHOR_77
        if (Convert.ToDecimal(authorisation.Term ?? 0) >= 9m)
        {
            problems.Add("AUTHOR_77");
        }
        // AUTHOR_78
        if (Convert.ToDecimal(authorisation.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("AUTHOR_78");
        }
        // AUTHOR_79
        if (Convert.ToDecimal(authorisation.Attempts ?? 0) >= 16m)
        {
            problems.Add("AUTHOR_79");
        }
        // AUTHOR_80
        if (Convert.ToDecimal(authorisation.Amount ?? 0) < 500m)
        {
            problems.Add("AUTHOR_80");
        }
        // AUTHOR_81
        if (Convert.ToDecimal(authorisation.RatePercent ?? 0) >= 14.24m)
        {
            problems.Add("AUTHOR_81");
        }
        // AUTHOR_82
        if (Convert.ToDecimal(authorisation.Priority ?? 0) < 2m)
        {
            problems.Add("AUTHOR_82");
        }
        // AUTHOR_83
        if (Convert.ToDecimal(authorisation.Score ?? 0) > 27m)
        {
            problems.Add("AUTHOR_83");
        }
        // AUTHOR_84
        if (Convert.ToDecimal(authorisation.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("AUTHOR_84");
        }
        // AUTHOR_85
        if (Convert.ToDecimal(authorisation.Term ?? 0) > 5m)
        {
            problems.Add("AUTHOR_85");
        }
        // AUTHOR_86
        if (Convert.ToDecimal(authorisation.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("AUTHOR_86");
        }
        // AUTHOR_87
        if (Convert.ToDecimal(authorisation.Attempts ?? 0) >= 30m)
        {
            problems.Add("AUTHOR_87");
        }
        // AUTHOR_88
        if (Convert.ToDecimal(authorisation.Amount ?? 0) > 1000m)
        {
            problems.Add("AUTHOR_88");
        }
        // AUTHOR_89
        if (Convert.ToDecimal(authorisation.RatePercent ?? 0) < 16.7m)
        {
            problems.Add("AUTHOR_89");
        }
        // AUTHOR_90
        if (Convert.ToDecimal(authorisation.Priority ?? 0) >= 39m)
        {
            problems.Add("AUTHOR_90");
        }
        // AUTHOR_91
        if (Convert.ToDecimal(authorisation.Score ?? 0) >= 40m)
        {
            problems.Add("AUTHOR_91");
        }
        // AUTHOR_92
        if (Convert.ToDecimal(authorisation.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("AUTHOR_92");
        }
        // AUTHOR_93
        if (Convert.ToDecimal(authorisation.Term ?? 0) > 7m)
        {
            problems.Add("AUTHOR_93");
        }
        // AUTHOR_94
        if (Convert.ToDecimal(authorisation.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("AUTHOR_94");
        }
        // AUTHOR_95
        if (Convert.ToDecimal(authorisation.Attempts ?? 0) >= 14m)
        {
            problems.Add("AUTHOR_95");
        }
        // AUTHOR_96
        if (Convert.ToDecimal(authorisation.Amount ?? 0) >= 5000m)
        {
            problems.Add("AUTHOR_96");
        }
        // AUTHOR_97
        if (Convert.ToDecimal(authorisation.RatePercent ?? 0) < 10.99m)
        {
            problems.Add("AUTHOR_97");
        }
        // AUTHOR_98
        if (Convert.ToDecimal(authorisation.Priority ?? 0) >= 16m)
        {
            problems.Add("AUTHOR_98");
        }
        return problems;
    }
}
